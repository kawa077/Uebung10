package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;
	
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow=indexRow;
		this.currentCol=indexCol;
		this.brett=brett;
	}
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow=currentRow;
	}
	
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol=currentCol;
	}
	
	private boolean movesOut() {
		Feld currentFeld = brett.getBrett()[currentRow][currentCol];
        char dir = currentFeld.getDirection();
        if (dir == 'U' && currentRow == 0) {
            return true;
        }
        if (dir == 'D' && currentRow == brett.getDim() - 1) {
            return true;
        }
        if (dir == 'L' && currentCol == 0) {
            return true; 
        }
        if (dir == 'R' && currentCol == brett.getDim() - 1) {
            return true; 
        }
        return false;
	}
	public void go(int n) {
        for (int i = 0; i < n; i++) {
            Feld currentFeld = brett.getBrett()[currentRow][currentCol];
            
            if (currentFeld.isBoese()) {
                continue;
            }
            if (movesOut()) {
                continue;
            }

            char dir = currentFeld.getDirection();
            switch (dir) {
                case 'U':
                    currentRow--;
                    break;
                case 'D':
                    currentRow++; 
                    break;
                case 'L':
                    currentCol--;
                    break;
                case 'R':
                    currentCol++;
                    break;
            }
        }
	}
}
