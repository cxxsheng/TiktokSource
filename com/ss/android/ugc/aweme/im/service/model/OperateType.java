package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OperateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperateType[] $VALUES;
    public static final OperateType DEFAULT;
    public static final OperateType FAIL;
    public static final OperateType PRELOAD;
    public static final OperateType RETRY;
    public static final OperateType SUCCESS;

    public static EnumEntries<OperateType> getEntries() {
        return $ENTRIES;
    }

    public static OperateType[] values() {
        return (OperateType[]) $VALUES.clone();
    }

    static {
        OperateType operateType = new OperateType("DEFAULT", 0);
        DEFAULT = operateType;
        OperateType operateType2 = new OperateType("SUCCESS", 1);
        SUCCESS = operateType2;
        OperateType operateType3 = new OperateType("FAIL", 2);
        FAIL = operateType3;
        OperateType operateType4 = new OperateType("RETRY", 3);
        RETRY = operateType4;
        OperateType operateType5 = new OperateType("PRELOAD", 4);
        PRELOAD = operateType5;
        OperateType[] operateTypeArr = {operateType, operateType2, operateType3, operateType4, operateType5};
        $VALUES = operateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operateTypeArr);
    }

    public static OperateType valueOf(String str) {
        return (OperateType) Enum.valueOf(OperateType.class, str);
    }

    public OperateType(String str, int i) {
    }
}
