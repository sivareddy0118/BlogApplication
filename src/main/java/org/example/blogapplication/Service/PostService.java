package org.example.blogapplication.Service;

import org.example.blogapplication.Entity.Posts;
import org.example.blogapplication.Repository.PostRepositiory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class PostService {

    private PostRepositiory pr;

    public PostService(PostRepositiory pr) {
        this.pr = pr;
    }
    public List<Posts> getall(){
        return pr.findAll();
    }
    public List<Posts> sort(){
        return pr.findAll(Sort.by("title").descending());
    }
    public List<Posts>search(String title){
        return pr.findByTitleContainingIgnoreCase(title);
    }
    public Page<Posts> paging(int page,int size){
        Pageable pagable= PageRequest.of(page,size);
        return pr.findAll(pagable);
    }
    public Optional<Posts> getbyid(int id){
        return pr.findById(id);
    }
    public Posts create(Posts p){
        p.setCreatedAt(LocalDateTime.now());
        return pr.save(p);
    }
    public Posts upadte(int id,Posts p){
        Posts p1=pr.findById(id).get();
        p1.setAuthor(p.getAuthor());
        p1.setContent(p.getContent());
        p1.setTitle(p.getTitle());
        return pr.save(p1);
    }
    public void delete(int id){
        pr.deleteById(id);
    }
}
