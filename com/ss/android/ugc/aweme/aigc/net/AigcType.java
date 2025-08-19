package com.ss.android.ugc.aweme.aigc.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AigcType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcType[] $VALUES;
    public static final AigcType AIGC_COMMON;
    public final int value = 5;

    public static EnumEntries<AigcType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcType[] values() {
        return (AigcType[]) $VALUES.clone();
    }

    static {
        AigcType aigcType = new AigcType();
        AIGC_COMMON = aigcType;
        AigcType[] aigcTypeArr = {aigcType};
        $VALUES = aigcTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTypeArr);
    }

    public static AigcType valueOf(String str) {
        return (AigcType) Enum.valueOf(AigcType.class, str);
    }
}
