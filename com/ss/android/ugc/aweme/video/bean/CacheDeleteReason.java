package com.ss.android.ugc.aweme.video.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class CacheDeleteReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheDeleteReason[] $VALUES;
    public static final CacheDeleteReason GET_CACHE_ERROR_SOURCE_ID_NULL;
    public static final CacheDeleteReason GET_CACHE_ERROR_URL_MODEL_NULL;
    public static final CacheDeleteReason GET_CACHE_ERROR_USER_NOT_MATCH;
    public static final CacheDeleteReason INNER_FILE_TOO_BIG;
    public static final CacheDeleteReason INNER_SLIM_CACHE;
    public static final CacheDeleteReason INVALID_CACHE_LOCAL_FILE_LENGTH_ERROR;
    public static final CacheDeleteReason INVALID_CACHE_LOCAL_FILE_NOT_EXIST;
    public static final CacheDeleteReason INVALID_CACHE_LOCAL_FILE_PATH_EMPTY;
    public static final CacheDeleteReason INVALID_CACHE_SOURCE_MODEL_NULL;
    public static final CacheDeleteReason INVALID_CACHE_TIME_EXCEED;
    public static final CacheDeleteReason INVALID_CACHE_URL_NOT_MATCH;
    public static final CacheDeleteReason LOCAL_CACHE_SWITCH_OFF;
    public static final CacheDeleteReason OUTER_DELETE_AWEME;
    public static final CacheDeleteReason OUTER_DELETE_CACHE;
    public static final CacheDeleteReason UNKNOWN;
    public final String uniqueName;

    public static EnumEntries<CacheDeleteReason> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static CacheDeleteReason[] values() {
        return (CacheDeleteReason[]) $VALUES.clone();
    }

    static {
        CacheDeleteReason cacheDeleteReason = new CacheDeleteReason("UNKNOWN", 0, "UNKNOWN");
        UNKNOWN = cacheDeleteReason;
        CacheDeleteReason cacheDeleteReason2 = new CacheDeleteReason("LOCAL_CACHE_SWITCH_OFF", 1, "LOCAL_CACHE_SWITCH_OFF");
        LOCAL_CACHE_SWITCH_OFF = cacheDeleteReason2;
        CacheDeleteReason cacheDeleteReason3 = new CacheDeleteReason("GET_CACHE_ERROR_URL_MODEL_NULL", 2, "GET_CACHE_ERROR_URL_MODEL_NULL");
        GET_CACHE_ERROR_URL_MODEL_NULL = cacheDeleteReason3;
        CacheDeleteReason cacheDeleteReason4 = new CacheDeleteReason("GET_CACHE_ERROR_SOURCE_ID_NULL", 3, "GET_CACHE_ERROR_SOURCE_ID_NULL");
        GET_CACHE_ERROR_SOURCE_ID_NULL = cacheDeleteReason4;
        CacheDeleteReason cacheDeleteReason5 = new CacheDeleteReason("GET_CACHE_ERROR_USER_NOT_MATCH", 4, "GET_CACHE_ERROR_USER_NOT_MATCH");
        GET_CACHE_ERROR_USER_NOT_MATCH = cacheDeleteReason5;
        CacheDeleteReason cacheDeleteReason6 = new CacheDeleteReason("INVALID_CACHE_SOURCE_MODEL_NULL", 5, "INVALID_CACHE_SOURCE_MODEL_NULL");
        INVALID_CACHE_SOURCE_MODEL_NULL = cacheDeleteReason6;
        CacheDeleteReason cacheDeleteReason7 = new CacheDeleteReason("INVALID_CACHE_URL_NOT_MATCH", 6, "INVALID_CACHE_URL_NOT_MATCH");
        INVALID_CACHE_URL_NOT_MATCH = cacheDeleteReason7;
        CacheDeleteReason cacheDeleteReason8 = new CacheDeleteReason("INVALID_CACHE_TIME_EXCEED", 7, "INVALID_CACHE_TIME_EXCEED");
        INVALID_CACHE_TIME_EXCEED = cacheDeleteReason8;
        CacheDeleteReason cacheDeleteReason9 = new CacheDeleteReason("INVALID_CACHE_LOCAL_FILE_PATH_EMPTY", 8, "INVALID_CACHE_LOCAL_PATH_EMPTY");
        INVALID_CACHE_LOCAL_FILE_PATH_EMPTY = cacheDeleteReason9;
        CacheDeleteReason cacheDeleteReason10 = new CacheDeleteReason("INVALID_CACHE_LOCAL_FILE_NOT_EXIST", 9, "INVALID_CACHE_LOCAL_FILE_NOT_EXIST");
        INVALID_CACHE_LOCAL_FILE_NOT_EXIST = cacheDeleteReason10;
        CacheDeleteReason cacheDeleteReason11 = new CacheDeleteReason("INVALID_CACHE_LOCAL_FILE_LENGTH_ERROR", 10, "INVALID_CACHE_LOCAL_FILE_LENGTH_ERROR");
        INVALID_CACHE_LOCAL_FILE_LENGTH_ERROR = cacheDeleteReason11;
        CacheDeleteReason cacheDeleteReason12 = new CacheDeleteReason("INNER_SLIM_CACHE", 11, "INNER_SLIM_CACHE");
        INNER_SLIM_CACHE = cacheDeleteReason12;
        CacheDeleteReason cacheDeleteReason13 = new CacheDeleteReason("INNER_FILE_TOO_BIG", 12, "INNER_FILE_TOO_BIG");
        INNER_FILE_TOO_BIG = cacheDeleteReason13;
        CacheDeleteReason cacheDeleteReason14 = new CacheDeleteReason("OUTER_DELETE_AWEME", 13, "OUTER_DELETE_AWEME");
        OUTER_DELETE_AWEME = cacheDeleteReason14;
        CacheDeleteReason cacheDeleteReason15 = new CacheDeleteReason("OUTER_DELETE_CACHE", 14, "OUTER_DELETE_CACHE");
        OUTER_DELETE_CACHE = cacheDeleteReason15;
        CacheDeleteReason[] cacheDeleteReasonArr = {cacheDeleteReason, cacheDeleteReason2, cacheDeleteReason3, cacheDeleteReason4, cacheDeleteReason5, cacheDeleteReason6, cacheDeleteReason7, cacheDeleteReason8, cacheDeleteReason9, cacheDeleteReason10, cacheDeleteReason11, cacheDeleteReason12, cacheDeleteReason13, cacheDeleteReason14, cacheDeleteReason15};
        $VALUES = cacheDeleteReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheDeleteReasonArr);
    }

    public static CacheDeleteReason valueOf(String str) {
        return (CacheDeleteReason) Enum.valueOf(CacheDeleteReason.class, str);
    }

    public CacheDeleteReason(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
