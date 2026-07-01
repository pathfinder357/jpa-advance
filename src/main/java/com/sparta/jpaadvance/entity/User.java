package com.sparta.jpaadvance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;

	@OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST,CascadeType.REMOVE
	}) // default Lazy 이유: Many == List 여러개이기 때문에 필요로 한 것을 가져오기 위해 지연로딩
	private List<Food> foodList = new ArrayList<>();

	public void addFoodList(Food food) {
		this.foodList.add(food);
		food.setUser(this); // 외래키 설정
	}
}