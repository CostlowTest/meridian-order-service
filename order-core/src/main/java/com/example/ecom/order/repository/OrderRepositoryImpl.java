package com.example.ecom.order.repository;

import com.example.ecom.order.model.Order;
import com.example.ecom.order.model.QOrder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Repository
public class OrderRepositoryImpl implements OrderRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Order> findOrdersByCustomerId(Long customerId) {
        QOrder qOrder = QOrder.order;
        JPAQueryFactory query = new JPAQueryFactory(entityManager);

        return query.selectFrom(qOrder)
                .where(qOrder.customerId.eq(customerId))
                .fetch();
    }
}
