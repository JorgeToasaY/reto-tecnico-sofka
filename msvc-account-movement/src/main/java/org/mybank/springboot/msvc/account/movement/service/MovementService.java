package org.mybank.springboot.msvc.account.movement.service;

import org.mybank.springboot.msvc.account.movement.dto.MovementRequestDTO;
import org.mybank.springboot.msvc.account.movement.dto.MovementResponseDTO;
import org.mybank.springboot.msvc.account.movement.dto.MovementUpdateRequestDTO;

public interface MovementService {
    MovementResponseDTO processCreateMovement(MovementRequestDTO request);

    MovementResponseDTO processUpdateMovement(Long id, MovementUpdateRequestDTO request);
}
