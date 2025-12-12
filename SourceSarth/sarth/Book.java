package sarth;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "SarthBook")
public class Book {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	int id;
	String Bname;
	String Aname;
	String genre;
    String Price;
    
	public Book() {
	}
	public Book(String bname, String aname, String genre, String price) {
		super();
		Bname = bname;
		Aname = aname;
		this.genre = genre;
		Price = price;
	}
	

	public Book(int id, String bname, String aname, String genre, String price) {
		super();
		this.id = id;
		Bname = bname;
		Aname = aname;
		this.genre = genre;
		Price = price;
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBname() {
		return Bname;
	}

	public void setBname(String bname) {
		Bname = bname;
	}

	public String getAname() {
		return Aname;
	}

	public void setAname(String aname) {
		Aname = aname;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getPrice() {
		return Price;
	}

	public void setPrice(String price) {
		Price = price;
	}


	

}
