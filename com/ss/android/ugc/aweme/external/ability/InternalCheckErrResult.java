package com.ss.android.ugc.aweme.external.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class InternalCheckErrResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InternalCheckErrResult[] $VALUES;
    public static final InternalCheckErrResult FILE_NOT_EXIST;
    public static final InternalCheckErrResult IMAGE_IMPORT_ILLEGAL;
    public static final InternalCheckErrResult MEDIA_AMOUNT_ILLEGAL;
    public static final InternalCheckErrResult MEDIA_TYPE_MISMATCH;
    public static final InternalCheckErrResult NOT_LOGIN;
    public static final InternalCheckErrResult NO_STORAGE_PERMISSION;
    public static final InternalCheckErrResult TEENAGER_MODE;
    public static final InternalCheckErrResult VIDEO_IMPORT_ILLEGAL;

    public static EnumEntries<InternalCheckErrResult> getEntries() {
        return $ENTRIES;
    }

    public static InternalCheckErrResult[] values() {
        return (InternalCheckErrResult[]) $VALUES.clone();
    }

    static {
        InternalCheckErrResult internalCheckErrResult = new InternalCheckErrResult("NOT_LOGIN", 0);
        NOT_LOGIN = internalCheckErrResult;
        InternalCheckErrResult internalCheckErrResult2 = new InternalCheckErrResult("TEENAGER_MODE", 1);
        TEENAGER_MODE = internalCheckErrResult2;
        InternalCheckErrResult internalCheckErrResult3 = new InternalCheckErrResult("NO_STORAGE_PERMISSION", 2);
        NO_STORAGE_PERMISSION = internalCheckErrResult3;
        InternalCheckErrResult internalCheckErrResult4 = new InternalCheckErrResult("MEDIA_TYPE_MISMATCH", 3);
        MEDIA_TYPE_MISMATCH = internalCheckErrResult4;
        InternalCheckErrResult internalCheckErrResult5 = new InternalCheckErrResult("IMAGE_IMPORT_ILLEGAL", 4);
        IMAGE_IMPORT_ILLEGAL = internalCheckErrResult5;
        InternalCheckErrResult internalCheckErrResult6 = new InternalCheckErrResult("VIDEO_IMPORT_ILLEGAL", 5);
        VIDEO_IMPORT_ILLEGAL = internalCheckErrResult6;
        InternalCheckErrResult internalCheckErrResult7 = new InternalCheckErrResult("FILE_NOT_EXIST", 6);
        FILE_NOT_EXIST = internalCheckErrResult7;
        InternalCheckErrResult internalCheckErrResult8 = new InternalCheckErrResult("MEDIA_AMOUNT_ILLEGAL", 7);
        MEDIA_AMOUNT_ILLEGAL = internalCheckErrResult8;
        InternalCheckErrResult[] internalCheckErrResultArr = {internalCheckErrResult, internalCheckErrResult2, internalCheckErrResult3, internalCheckErrResult4, internalCheckErrResult5, internalCheckErrResult6, internalCheckErrResult7, internalCheckErrResult8};
        $VALUES = internalCheckErrResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(internalCheckErrResultArr);
    }

    public static InternalCheckErrResult valueOf(String str) {
        return (InternalCheckErrResult) Enum.valueOf(InternalCheckErrResult.class, str);
    }

    public InternalCheckErrResult(String str, int i) {
    }
}
