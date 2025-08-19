package com.ss.android.ugc.aweme.account.constant;

import X.C0VSP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlatformMno {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlatformMno[] $VALUES;
    public static final C0VSP Companion;
    public static final PlatformMno MOBILE;
    public static final PlatformMno OTHERS;
    public static final PlatformMno TELECOM;
    public static final PlatformMno UNICOM;
    public final int mnoType;
    public final String platform;

    public static EnumEntries<PlatformMno> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final String getPlatform(int i) {
        Companion.getClass();
        return C0VSP.LIZ(i);
    }

    public final int getMnoType() {
        return this.mnoType;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public static PlatformMno[] values() {
        return (PlatformMno[]) $VALUES.clone();
    }

    static {
        PlatformMno platformMno = new PlatformMno("MOBILE", 0, 1, "mobile");
        MOBILE = platformMno;
        PlatformMno platformMno2 = new PlatformMno("UNICOM", 1, 2, "unicom");
        UNICOM = platformMno2;
        PlatformMno platformMno3 = new PlatformMno("TELECOM", 2, 3, "telecom");
        TELECOM = platformMno3;
        PlatformMno platformMno4 = new PlatformMno("OTHERS", 3, -1, "others");
        OTHERS = platformMno4;
        PlatformMno[] platformMnoArr = {platformMno, platformMno2, platformMno3, platformMno4};
        $VALUES = platformMnoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(platformMnoArr);
        Companion = new C0VSP();
    }

    public static PlatformMno valueOf(String str) {
        return (PlatformMno) Enum.valueOf(PlatformMno.class, str);
    }

    public PlatformMno(String str, int i, int i2, String str2) {
        this.mnoType = i2;
        this.platform = str2;
    }
}
