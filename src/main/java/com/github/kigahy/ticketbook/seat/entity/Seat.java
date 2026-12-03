package com.github.kigahy.ticketbook.seat.entity;

import jakarta.persistence.*;

public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id", nullable = false)
    private Long id;  //PK

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;  //좌석번호

    //Performance 소속공연과 1:N 조인
    @ManyToOne
    @JoinColumn(name = "performance_id", nullable = false)
    private String performance;

    @Enumerated
    @Column(name = "status", nullable = false, length = 20)
    private Enumerated status;  // 좌석 선점 상태


}
