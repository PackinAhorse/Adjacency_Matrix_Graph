
/**
 * Jake Sheahan
 * 11/20/25
 * 
 * Adjacency matrix graph implementation with DFS and BFS traversals.
 */
import java.util.*;
public class AdjMatrixGraph
{
    private double[][] adjMatrix;               // adjacency matrix
    public static final int DEF_VERT_COUNT = 10; // default size
    private LinkedList<Integer> markedList;     // visited vertices
    private Queue<Integer> vQ;                  // queue for BFS
    public AdjMatrixGraph(){
        init(DEF_VERT_COUNT);
    }
    public AdjMatrixGraph(int size){
        init(size);
    }
    // Initialize matrix with given size (or default if invalid)
    public void init(int size){
        if(size <= 0){
            adjMatrix= new double[DEF_VERT_COUNT][DEF_VERT_COUNT];
            return;
        }else{
            adjMatrix = new double[size][size];
        }
        
        for(int i = 0; i <adjMatrix.length;i++){
            for(int j = 0; j < adjMatrix[i].length; j++){
                adjMatrix[i][j] = 0.0;
            }
        }
        markedList = new LinkedList<Integer>();
    }
    // Add edge if both vertices are valid
    public void addEdge(int fromVert, int toVert, double weight){
        if(!isValid(fromVert) || !isValid(toVert)){
            return;
        }
        adjMatrix[fromVert][toVert] = weight;
        vQ = new LinkedList<Integer>();
    }
    private boolean isValid(int index){
        return index>= 0 && index < adjMatrix.length;
    }
    // Print adjacency matrix
    public void printAdjMatrix(){
        for(int i = 0; i <adjMatrix.length;i++){
            for(int j = 0; j < adjMatrix[i].length; j++){
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    // DFS from vertex 0    
    public void printDFS(){
        markedList.clear();//empty the list
        printDFS(0);
    }
    // Recursive DFS helper
    private void printDFS(int index){
        System.out.println(index);
        markedList.add(index);
        for(int i = 0;i<adjMatrix.length;i++){
            if(adjMatrix[index][i] != 0.0 && !markedList.contains(i)){
                printDFS(i);
            }
        }
    }
    // DFS from a given vertex
    public void printDFSFrom(int start){
        if(!isValid(start)){
            System.out.println("Invaild start");
            return;
        }
        markedList.clear();
        printDFS(start);
    }
    // BFS from vertex 0
    public void printBFS(){
        markedList.clear();
        vQ.clear();
        markedList.add(0);
        vQ.add(0);
        System.out.println(0);
        while(!vQ.isEmpty()){
            int currI=vQ.remove();
            markedList.add(currI);
            for(int i=0; i<adjMatrix.length;i++){
                if(!markedList.contains(i) && 
                        !vQ.contains(i) &&
                        adjMatrix[currI][i] != 0.0){
                            System.out.println(i);
                            vQ.add(i);
                        }
            }
        }
    }
    // BFS from a given vertex
    public void printBFSFrom(int start){
        if(!isValid(start)){
            System.out.println("Invaild start");
            return;
        }
        markedList.clear();
        vQ.clear();
        markedList.add(start);
        vQ.add(start);
        System.out.println(start);
        while(!vQ.isEmpty()){
            int currI=vQ.remove();
            markedList.add(currI);
            for(int i=0; i<adjMatrix.length;i++){
                if(!markedList.contains(i) && 
                        !vQ.contains(i) &&
                        adjMatrix[currI][i] != 0.0){
                            System.out.println(i);
                            vQ.add(i);
                        }
            }
        }
    }
}