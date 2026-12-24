package org.msa.hankuksisv1api.global.security.jwt;

import lombok.Builder;

@Builder
public record JwtPayloadDTO(
    Long userId,
    String role
) {}
