package com.github.kigahy.ticketbook.seat.entity;

import com.github.kigahy.ticketbook.performance.entity.Performance;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import com.github.kigahy.ticketbook.seat.entity.Status;

@Getter
@Entity
@NoArgsConstructor

// 인덱싱, 예매가 시작되면 seat좌석번호 조회 엄청 많아짐
@Table(name = "Seat", indexes = {
        @Index(name = "idx_performance_seat", columnList = "seat_number")
})

public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id", nullable = false)
    private Long id;  //PK

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;  //좌석번호

    //Performance 소속공연과 1:N 조인
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performance_id", nullable = false)
    private Performance performance;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status;  // 좌석 선점 상태


}
