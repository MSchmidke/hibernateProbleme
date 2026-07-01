package demo;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class ContainerWithMappedBy {

	private Long id;

	private Set<Item> items;

	@Id
	@Column(name = "CTR_ID")
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	// this version uses "mappedBy"
	@OneToMany(mappedBy = "containerId")
	public Set<Item> getTeile() {
		return items;
	}

	public void setTeile(Set<Item> teile) {
		this.items = teile;
	}

}
