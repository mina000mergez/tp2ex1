package tp2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Stock {
	
	private Set<Article> stock;

	public Stock() {
		stock = new HashSet<>();
	}

	
	public Set<Article> getStock(){
		return this.stock=stock;
	}
	
	public void setStock( Set<Article> stock) {
		this.stock=stock;
	}
	
    public void ajouter( String r, double p, double t) {
    	Article a= new Article(r,p,t);
    	stock.add(a);
    	
	}
    
    public Article Retouner(String r) {
    	Iterator <Article > iterator= stock.iterator();
    	while(iterator.hasNext()) {
    		Article a = iterator.next();
    		if(a.getRef().equals(r)) {
    			return a;
    		}
    			
    	}
    	return null;
    }
    
    
    public void supprimer(String r) {
    	Iterator <Article> iterator = stock.iterator();
    	while(iterator.hasNext()){
    		Article a= iterator.next();
    		if(a.getRef().equals(r)) {
    			iterator.remove();
    		}
    	}
    }
    
    public void afficher() {
    	for(Article a : stock) {
    		System.out.println(a.toString());
    	}
    }
	

}
