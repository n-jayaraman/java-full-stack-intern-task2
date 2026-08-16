package com.task1.contact_form_app.repository;

import com.task1.contact_form_app.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}