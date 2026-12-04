public class Grim {

    String graph;
    
    public void setGraph(String graph){
        this.graph = graph;
    }
    public String getGraph(){
        return graph;
    }

    public String new_graph(Integer substring0, Integer substringn){
        String new_graph = graph.substring(0, substring0) + graph.substring(substringn);
        return new_graph;
    }

}
