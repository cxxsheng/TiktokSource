package com.ss.android.ugc.aweme.hamlet.impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class InternalErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InternalErrorCode[] $VALUES;
    public static final InternalErrorCode APK_URL_EMPTY;
    public static final InternalErrorCode DOWNLOAD_FAIL;
    public static final InternalErrorCode ILLEGAL_PARAM;
    public static final InternalErrorCode INIT_ENGINE_FAIL;
    public static final InternalErrorCode MD5_CHECK_FAIL;
    public static final InternalErrorCode NO_META_DATA;
    public static final InternalErrorCode SUCCESS;

    public static EnumEntries<InternalErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static InternalErrorCode[] values() {
        return (InternalErrorCode[]) $VALUES.clone();
    }

    static {
        InternalErrorCode internalErrorCode = new InternalErrorCode("SUCCESS", 0);
        SUCCESS = internalErrorCode;
        InternalErrorCode internalErrorCode2 = new InternalErrorCode("APK_URL_EMPTY", 1);
        APK_URL_EMPTY = internalErrorCode2;
        InternalErrorCode internalErrorCode3 = new InternalErrorCode("ILLEGAL_PARAM", 2);
        ILLEGAL_PARAM = internalErrorCode3;
        InternalErrorCode internalErrorCode4 = new InternalErrorCode("DOWNLOAD_FAIL", 3);
        DOWNLOAD_FAIL = internalErrorCode4;
        InternalErrorCode internalErrorCode5 = new InternalErrorCode("MD5_CHECK_FAIL", 4);
        MD5_CHECK_FAIL = internalErrorCode5;
        InternalErrorCode internalErrorCode6 = new InternalErrorCode("NO_META_DATA", 5);
        NO_META_DATA = internalErrorCode6;
        InternalErrorCode internalErrorCode7 = new InternalErrorCode("INIT_ENGINE_FAIL", 6);
        INIT_ENGINE_FAIL = internalErrorCode7;
        InternalErrorCode[] internalErrorCodeArr = {internalErrorCode, internalErrorCode2, internalErrorCode3, internalErrorCode4, internalErrorCode5, internalErrorCode6, internalErrorCode7};
        $VALUES = internalErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(internalErrorCodeArr);
    }

    public static InternalErrorCode valueOf(String str) {
        return (InternalErrorCode) Enum.valueOf(InternalErrorCode.class, str);
    }

    public InternalErrorCode(String str, int i) {
    }
}
