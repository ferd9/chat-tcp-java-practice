package com.practice.chat.repository;

import com.practice.chat.model.Message;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    // 1. Todos los mensajes ordenados por fecha descendente
    List<Message> findAllByOrderBySentAtDesc();

    // 2. Mensajes de un sender específico
    List<Message> findBySenderOrderBySentAtDesc(String sender);

    // 3. Mensajes entre dos fechas
    List<Message> findBySentAtBetweenOrderBySentAtDesc(Instant from, Instant to);

    // 4. Mensajes de un sender en un rango de fechas
    List<Message> findBySenderAndSentAtBetweenOrderBySentAtDesc(String sender, Instant from, Instant to);

    // 5. Buscar mensajes que contengan un texto
    List<Message> findByContentContainingIgnoreCaseOrderBySentAtDesc(String keyword);

    // 6. Últimos N mensajes (para cargar historial al conectarse)
    List<Message> findTopNByOrderBySentAtDesc(Pageable pageable);

    // 7. Contar mensajes por sender
    long countBySender(String sender);

    // 8. Mensajes más recientes que una fecha (para paginación tipo "cargar más")
    List<Message> findBySentAtAfterOrderBySentAtAsc(Instant after);
}
