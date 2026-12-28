package org.example.blogapplication.Controller;
import org.example.blogapplication.Entity.Posts;
import org.example.blogapplication.Service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostContoller {

    private final PostService ps;

    public PostContoller(PostService ps) {
        this.ps = ps;
    }
    @GetMapping
    public List<Posts> getall(){
        return ps.getall();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Posts> getbyid(@PathVariable int id){
        return ps.getbyid(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/sort")
    public List<Posts> sortby(){
        return ps.sort();
    }
    @GetMapping("/search/{title}")
    public List<Posts> serach(@PathVariable String title){
        return ps.search(title);
    }
    @GetMapping("/page/{page}/{size}")
    public Page<Posts> paging(@PathVariable int page,@PathVariable int size){
        return ps.paging(page,size);
    }
    @PostMapping
    public Posts createpost(@RequestBody Posts p){
        return ps.create(p);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Posts> update(@PathVariable int id,@RequestBody Posts p){
        try {
            Posts p1 = ps.upadte(id, p);
            return ResponseEntity.ok(p1);
        }
        catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        ps.delete(id);
        return ResponseEntity.noContent().build();
    }
}
