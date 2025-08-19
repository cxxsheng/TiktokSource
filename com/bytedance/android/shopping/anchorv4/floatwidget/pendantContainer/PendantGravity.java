package com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PendantGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantGravity[] $VALUES;
    public static final PendantGravity BOTTOM_END;
    public static final PendantGravity BOTTOM_START;
    public static final PendantGravity TOP_LEFT;
    public static final PendantGravity TOP_RIGHT;

    public static EnumEntries<PendantGravity> getEntries() {
        return $ENTRIES;
    }

    public static PendantGravity[] values() {
        return (PendantGravity[]) $VALUES.clone();
    }

    static {
        PendantGravity pendantGravity = new PendantGravity("BOTTOM_START", 0);
        BOTTOM_START = pendantGravity;
        PendantGravity pendantGravity2 = new PendantGravity("TOP_RIGHT", 1);
        TOP_RIGHT = pendantGravity2;
        PendantGravity pendantGravity3 = new PendantGravity("BOTTOM_END", 2);
        BOTTOM_END = pendantGravity3;
        PendantGravity pendantGravity4 = new PendantGravity("TOP_LEFT", 3);
        TOP_LEFT = pendantGravity4;
        PendantGravity[] pendantGravityArr = {pendantGravity, pendantGravity2, pendantGravity3, pendantGravity4};
        $VALUES = pendantGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantGravityArr);
    }

    public static PendantGravity valueOf(String str) {
        return (PendantGravity) Enum.valueOf(PendantGravity.class, str);
    }

    public PendantGravity(String str, int i) {
    }
}
