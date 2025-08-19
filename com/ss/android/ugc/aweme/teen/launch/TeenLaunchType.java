package com.ss.android.ugc.aweme.teen.launch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TeenLaunchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TeenLaunchType[] $VALUES;
    public static final TeenLaunchType COLD;
    public static final TeenLaunchType HOT;
    public static final TeenLaunchType UNKNOWN;
    public static final TeenLaunchType WARM;
    public final String desc;

    public static EnumEntries<TeenLaunchType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TeenLaunchType[] values() {
        return (TeenLaunchType[]) $VALUES.clone();
    }

    static {
        TeenLaunchType teenLaunchType = new TeenLaunchType("COLD", 0, "cold");
        COLD = teenLaunchType;
        TeenLaunchType teenLaunchType2 = new TeenLaunchType("WARM", 1, "warm");
        WARM = teenLaunchType2;
        TeenLaunchType teenLaunchType3 = new TeenLaunchType("HOT", 2, "hot");
        HOT = teenLaunchType3;
        TeenLaunchType teenLaunchType4 = new TeenLaunchType("UNKNOWN", 3, "unknown");
        UNKNOWN = teenLaunchType4;
        TeenLaunchType[] teenLaunchTypeArr = {teenLaunchType, teenLaunchType2, teenLaunchType3, teenLaunchType4};
        $VALUES = teenLaunchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(teenLaunchTypeArr);
    }

    public static TeenLaunchType valueOf(String str) {
        return (TeenLaunchType) Enum.valueOf(TeenLaunchType.class, str);
    }

    public TeenLaunchType(String str, int i, String str2) {
        this.desc = str2;
    }
}
