package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.C127C;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CgLynxLayoutGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CgLynxLayoutGravity[] $VALUES;
    public static final CgLynxLayoutGravity CENTER;
    public static final C127C Companion;
    public static final CgLynxLayoutGravity END;
    public static final CgLynxLayoutGravity START;
    public final String value;

    public static EnumEntries<CgLynxLayoutGravity> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CgLynxLayoutGravity[] values() {
        return (CgLynxLayoutGravity[]) $VALUES.clone();
    }

    static {
        CgLynxLayoutGravity cgLynxLayoutGravity = new CgLynxLayoutGravity("START", 0, "start");
        START = cgLynxLayoutGravity;
        CgLynxLayoutGravity cgLynxLayoutGravity2 = new CgLynxLayoutGravity("CENTER", 1, "center");
        CENTER = cgLynxLayoutGravity2;
        CgLynxLayoutGravity cgLynxLayoutGravity3 = new CgLynxLayoutGravity("END", 2, "end");
        END = cgLynxLayoutGravity3;
        CgLynxLayoutGravity[] cgLynxLayoutGravityArr = {cgLynxLayoutGravity, cgLynxLayoutGravity2, cgLynxLayoutGravity3};
        $VALUES = cgLynxLayoutGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cgLynxLayoutGravityArr);
        Companion = new C127C();
    }

    public static CgLynxLayoutGravity valueOf(String str) {
        return (CgLynxLayoutGravity) Enum.valueOf(CgLynxLayoutGravity.class, str);
    }

    public CgLynxLayoutGravity(String str, int i, String str2) {
        this.value = str2;
    }
}
