package org.msa.hankuksisv1api.global.error.custom;

import org.msa.hankuksisv1api.global.error.constant.CustomErrorCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final CustomErrorCode customErrorCode;

    public BusinessException(CustomErrorCode customErrorCode, String message) {
        super(message);
        this.customErrorCode = customErrorCode;
    }
}
