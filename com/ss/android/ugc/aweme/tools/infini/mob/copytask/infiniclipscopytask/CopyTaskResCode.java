package com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CopyTaskResCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CopyTaskResCode[] $VALUES;
    public static final CopyTaskResCode AllFileHasInTargetDic;
    public static final CopyTaskResCode CheckFileExistError;
    public static final CopyTaskResCode CopyFileFailed;
    public static final CopyTaskResCode HasNotEnoughSpace;
    public static final CopyTaskResCode Success;
    public static final CopyTaskResCode TaskCanceled;

    public static EnumEntries<CopyTaskResCode> getEntries() {
        return $ENTRIES;
    }

    public static CopyTaskResCode[] values() {
        return (CopyTaskResCode[]) $VALUES.clone();
    }

    static {
        CopyTaskResCode copyTaskResCode = new CopyTaskResCode("CheckFileExistError", 0);
        CheckFileExistError = copyTaskResCode;
        CopyTaskResCode copyTaskResCode2 = new CopyTaskResCode("AllFileHasInTargetDic", 1);
        AllFileHasInTargetDic = copyTaskResCode2;
        CopyTaskResCode copyTaskResCode3 = new CopyTaskResCode("HasNotEnoughSpace", 2);
        HasNotEnoughSpace = copyTaskResCode3;
        CopyTaskResCode copyTaskResCode4 = new CopyTaskResCode("CopyFileFailed", 3);
        CopyFileFailed = copyTaskResCode4;
        CopyTaskResCode copyTaskResCode5 = new CopyTaskResCode("TaskCanceled", 4);
        TaskCanceled = copyTaskResCode5;
        CopyTaskResCode copyTaskResCode6 = new CopyTaskResCode("Success", 5);
        Success = copyTaskResCode6;
        CopyTaskResCode[] copyTaskResCodeArr = {copyTaskResCode, copyTaskResCode2, copyTaskResCode3, copyTaskResCode4, copyTaskResCode5, copyTaskResCode6};
        $VALUES = copyTaskResCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(copyTaskResCodeArr);
    }

    public static CopyTaskResCode valueOf(String str) {
        return (CopyTaskResCode) Enum.valueOf(CopyTaskResCode.class, str);
    }

    public CopyTaskResCode(String str, int i) {
    }
}
