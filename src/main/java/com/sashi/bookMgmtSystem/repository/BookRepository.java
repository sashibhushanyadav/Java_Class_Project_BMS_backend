package com.sashi.bookMgmtSystem.repository;

import com.sashi.bookMgmtSystem.entity.BookModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<BookModel, String> {
}
