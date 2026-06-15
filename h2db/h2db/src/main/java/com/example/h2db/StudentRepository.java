package com.example.h2db;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student,Long> {}

//explanation
//*JpaRepository<Student,Long>
//JpaRepository is a spring Data JPA interface that already has all the comman CRUD methods builti
//*By extending it, your StudentRepository atumatically gets methods like:
//save( Student s)----> insert/update a student
//findAll()---->get all students
//findById(Long id) ---->get one student
//deleteById(Long id)-----> delete a student
//you no need to write sql or implement these methods yourself -spring generate them at run time
//2) <Student, Long>
// the first type parameter (Student)tells JPA which entity this repository manages.
// ----> It's tied to your student table. the second type parameter(Long) tells JPA the type of primary key(id).
//----->Since your Student entity has private Long id;,you specify Long
// 3) public interface StudentRepository
// It's an interface, not a class.
//you dont write any code inside - Spring Boot automatically creates a working implementation at runtime.