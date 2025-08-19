package com.ss.android.ugc.aweme.video.bean;

/* loaded from: classes47.dex */
public final class CacheDeleteReasonKt {
    public static final CacheDeleteReason mapErrorCode2CacheDeleteReason(int i) {
        switch (i) {
            case 1:
                return CacheDeleteReason.INVALID_CACHE_SOURCE_MODEL_NULL;
            case 2:
                return CacheDeleteReason.GET_CACHE_ERROR_URL_MODEL_NULL;
            case 3:
                return CacheDeleteReason.INVALID_CACHE_URL_NOT_MATCH;
            case 4:
                return CacheDeleteReason.GET_CACHE_ERROR_SOURCE_ID_NULL;
            case 5:
                return CacheDeleteReason.LOCAL_CACHE_SWITCH_OFF;
            case 6:
                return CacheDeleteReason.GET_CACHE_ERROR_USER_NOT_MATCH;
            case 7:
                return CacheDeleteReason.INVALID_CACHE_TIME_EXCEED;
            case 8:
                return CacheDeleteReason.INVALID_CACHE_LOCAL_FILE_PATH_EMPTY;
            case 9:
                return CacheDeleteReason.INVALID_CACHE_LOCAL_FILE_NOT_EXIST;
            case 10:
                return CacheDeleteReason.INVALID_CACHE_LOCAL_FILE_LENGTH_ERROR;
            case 11:
                return CacheDeleteReason.GET_CACHE_ERROR_USER_NOT_MATCH;
            default:
                return CacheDeleteReason.UNKNOWN;
        }
    }
}
