package org.example.blogapplication.Repository;

import org.example.blogapplication.Entity.Posts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepositiory extends JpaRepository<Posts,Integer> {
    public List<Posts> findByTitleContainingIgnoreCase(String title);
}
