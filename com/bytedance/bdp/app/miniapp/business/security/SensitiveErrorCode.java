package com.bytedance.bdp.app.miniapp.business.security;

/* loaded from: classes4.dex */
public enum SensitiveErrorCode {
    SUCCESS(0),
    RESOURCE_UNREADY(101),
    SALT_UNREADY(102),
    ACTRIE_BUILD_ERROR(103),
    MEMORY_WARNING(104),
    BUILD_SUCCESS_BUT_NOT_USE(105),
    SNAPSHOT_ERROR(106),
    IMG_UPLOAD_ERROR(107),
    CORPUS_TOO_OLD(108),
    IMG_DOWNLOAD_ERROR(201),
    IMG_MODEL_ERROR(202);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    SensitiveErrorCode(int i) {
        this.code = i;
    }
}
