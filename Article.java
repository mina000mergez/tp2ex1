package tp2;

public class Article {

	protected String Ref;
	protected double prix;
	protected double TVA;
	
	
	public Article(String Ref, double prix,double TVA) {
		this.prix=prix;
		this.Ref=Ref;
		this.TVA=TVA;
	}
	
	public String getRef() {
		return Ref;
	}
	
	public void setRef(String Ref) {
		this.Ref=Ref;
	}
	
	public double getPrix() {
		return prix;
	}
	
	public void prixPrix(double prix) {
		this.prix=prix;
	}
	
	public double getTVA() {
		return TVA;
	}
	
	public void setTVA(double TVA) {
		this.TVA=TVA;
	}
	
	@Override
	public String toString() {
		return("[ ref :" + Ref +
							", prixHT : "+ prix +
							",TVA:"+ TVA + "]"
				          );
	}
	
	
	
	

	
}
