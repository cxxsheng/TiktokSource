package com.bytedance.android.lotus.service.ad.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PangleSdkInitStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PangleSdkInitStatusEnum[] $VALUES;
    public static final PangleSdkInitStatusEnum FAILDED;
    public static final PangleSdkInitStatusEnum IDLE;
    public static final PangleSdkInitStatusEnum INITIALIZING;
    public static final PangleSdkInitStatusEnum SUCCESS;

    public static EnumEntries<PangleSdkInitStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public static PangleSdkInitStatusEnum[] values() {
        return (PangleSdkInitStatusEnum[]) $VALUES.clone();
    }

    static {
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum = new PangleSdkInitStatusEnum("IDLE", 0);
        IDLE = pangleSdkInitStatusEnum;
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum2 = new PangleSdkInitStatusEnum("INITIALIZING", 1);
        INITIALIZING = pangleSdkInitStatusEnum2;
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum3 = new PangleSdkInitStatusEnum("SUCCESS", 2);
        SUCCESS = pangleSdkInitStatusEnum3;
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum4 = new PangleSdkInitStatusEnum("FAILDED", 3);
        FAILDED = pangleSdkInitStatusEnum4;
        PangleSdkInitStatusEnum[] pangleSdkInitStatusEnumArr = {pangleSdkInitStatusEnum, pangleSdkInitStatusEnum2, pangleSdkInitStatusEnum3, pangleSdkInitStatusEnum4};
        $VALUES = pangleSdkInitStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pangleSdkInitStatusEnumArr);
    }

    public static PangleSdkInitStatusEnum valueOf(String str) {
        return (PangleSdkInitStatusEnum) Enum.valueOf(PangleSdkInitStatusEnum.class, str);
    }

    public PangleSdkInitStatusEnum(String str, int i) {
    }
}
