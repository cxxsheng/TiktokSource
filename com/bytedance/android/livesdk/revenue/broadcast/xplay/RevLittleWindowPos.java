package com.bytedance.android.livesdk.revenue.broadcast.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevLittleWindowPos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevLittleWindowPos[] $VALUES;
    public static final RevLittleWindowPos CUSTOM;
    public static final RevLittleWindowPos LEFT;
    public static final RevLittleWindowPos RIGHT;
    public static final RevLittleWindowPos RIGHT_BOTTOM;
    public static final RevLittleWindowPos TOP;
    public final int id;

    public static EnumEntries<RevLittleWindowPos> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static RevLittleWindowPos[] values() {
        return (RevLittleWindowPos[]) $VALUES.clone();
    }

    static {
        RevLittleWindowPos revLittleWindowPos = new RevLittleWindowPos("TOP", 0, 1);
        TOP = revLittleWindowPos;
        RevLittleWindowPos revLittleWindowPos2 = new RevLittleWindowPos("LEFT", 1, 2);
        LEFT = revLittleWindowPos2;
        RevLittleWindowPos revLittleWindowPos3 = new RevLittleWindowPos("RIGHT", 2, 3);
        RIGHT = revLittleWindowPos3;
        RevLittleWindowPos revLittleWindowPos4 = new RevLittleWindowPos("RIGHT_BOTTOM", 3, 4);
        RIGHT_BOTTOM = revLittleWindowPos4;
        RevLittleWindowPos revLittleWindowPos5 = new RevLittleWindowPos("CUSTOM", 4, 5);
        CUSTOM = revLittleWindowPos5;
        RevLittleWindowPos[] revLittleWindowPosArr = {revLittleWindowPos, revLittleWindowPos2, revLittleWindowPos3, revLittleWindowPos4, revLittleWindowPos5};
        $VALUES = revLittleWindowPosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revLittleWindowPosArr);
    }

    public static RevLittleWindowPos valueOf(String str) {
        return (RevLittleWindowPos) Enum.valueOf(RevLittleWindowPos.class, str);
    }

    public RevLittleWindowPos(String str, int i, int i2) {
        this.id = i2;
    }
}
