import java.util.ArrayList;
import java.util.HashMap;

public class Grundy {
    Grim grim;
    String graph;
    
    public Grundy(Grim grim){
        this.grim = grim;
        this.graph = grim.getGraph();
    }
    
    public ArrayList<String> jogadas(){
        ArrayList<String> estados = new ArrayList<>();

        for (int i = 0; i < graph.length(); i++) {
            char bit = graph.charAt(i);

            if(bit == '1'){
                boolean dupla = i + 1 < graph.length() && graph.charAt(i + 1) == '1';
                int inicio = Math.max(0, i - 1);
                int fim = Math.min(graph.length(), i + (dupla ? 3 : 2));
                String new_graph = grim.new_graph(inicio, fim);
                estados.add(new_graph);

                if (dupla){i++;}
            }else if(bit == '0'){
                boolean dupla = i + 1 < graph.length() && graph.charAt(i + 1) == '0';
                int inicio = Math.max(0, i - 1);
                int fim = Math.min(graph.length(), i + (dupla ? 3 : 2));
                String new_graph = grim.new_graph(inicio, fim);
                estados.add(new_graph);

                if (dupla){i++;}
            }
        }
        return estados;
        }

    public HashMap<String, Byte> mex(){
        ArrayList<String> estados = jogadas();
        HashMap<String, Byte> mexmap = new HashMap<>();

        for (int i = 0; i < estados.size(); i++){
            String chave = estados.get(i);
            if(!chave.contains("0")){
                mexmap.put(chave, (byte) 0);
            }else if(!chave.contains("1")){
                mexmap.put(chave, (byte) 1);
            }else{
                mexmap.put(chave, (byte) 2);
            }
        }
        return mexmap;
    }

    public int xor(){
        HashMap<String, Byte> valormex = mex();
        byte valorxor = 0;
        
        for (Byte valor : valormex.values()){
            valorxor ^= valor;
        }
        return valorxor;
    }
}