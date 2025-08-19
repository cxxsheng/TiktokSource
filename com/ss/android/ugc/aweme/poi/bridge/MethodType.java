package com.ss.android.ugc.aweme.poi.bridge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class MethodType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MethodType[] $VALUES;
    public static final MethodType BULLET_METHOD;
    public static final MethodType CROSSPLATFORM_METHOD;

    public static EnumEntries<MethodType> getEntries() {
        return $ENTRIES;
    }

    public static MethodType[] values() {
        return (MethodType[]) $VALUES.clone();
    }

    static {
        MethodType methodType = new MethodType("CROSSPLATFORM_METHOD", 0);
        CROSSPLATFORM_METHOD = methodType;
        MethodType methodType2 = new MethodType("BULLET_METHOD", 1);
        BULLET_METHOD = methodType2;
        MethodType[] methodTypeArr = {methodType, methodType2};
        $VALUES = methodTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(methodTypeArr);
    }

    public static MethodType valueOf(String str) {
        return (MethodType) Enum.valueOf(MethodType.class, str);
    }

    public MethodType(String str, int i) {
    }
}
