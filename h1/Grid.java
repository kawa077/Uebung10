package h1;

public class Grid {
	private Cell[][] gridArray;
	
	public Cell[][] getGridArray(){
		return gridArray;
	}
	
	public void setGridArray(Cell[][] gridArray){
		this.gridArray=gridArray;
	}
	
	public Grid(Cell[] cells, int gridRows,int gridCols) {
		this.gridArray=new Cell[gridRows][gridCols];
		
		for (int i=0; i<gridRows; i++) {
			for(int j=0; j<gridCols; j++) {
				
				this.gridArray[i][j]=new Cell (i,j,false);

			}
		}
		for (Cell c: cells) {
			int r=c.getIndexRow();
			int col=c.getIndexCol();
			
			if (r >= 0 && r < gridRows && col >= 0 && col < gridCols) {
                this.gridArray[r][col].setAlive(true);
            }
		}
		for (int i=0; i<gridRows; i++) {
            for (int j=0; j<gridCols; j++) {
                this.gridArray[i][j].countLivingNeighbors(this.gridArray);
            }
        }
	}
	public void computeNextGen() {
		int rows = gridArray.length;
        int cols = gridArray[0].length;
        
        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                Cell c = gridArray[i][j];
                c.setAlive(c.isAliveNextGen());
            }
        }


        for (int i=0; i < rows; i++) {
            for (int j=0; j<cols; j++) {
                gridArray[i][j].countLivingNeighbors(gridArray);
            }
        }
	}
	
	public void computeGeneration(int n) {
		if (n<0) {
            return; 
        }
        for (int i=0; i<n; i++) {
            computeNextGen();
        }	
	}
	
}
