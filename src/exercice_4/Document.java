package exercice_4;

public class Document {
	
	
	protected int numEnreg;
	protected String titre;
	public static int compteur;
	public Document(String titre) {
		this.numEnreg =++compteur;
		this.titre = titre;
	}
	public int getNumEnreg() {
		return numEnreg;
	}
	public void setNumEnreg(int numEnreg) {
		this.numEnreg = numEnreg;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	@Override
	public String toString() {
		return "Document [numEnreg=" + numEnreg + ", titre=" + titre + "]";
	} 
	
	

}
