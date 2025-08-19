package com.bytedance.android.livesdk.revenue.vs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevPlayViewControl$Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPlayViewControl$Type[] $VALUES;
    public static final RevPlayViewControl$Type ALPHA;
    public static final RevPlayViewControl$Type BOTTOM;
    public static final RevPlayViewControl$Type LEFT;
    public static final RevPlayViewControl$Type NONE;
    public static final RevPlayViewControl$Type RIGHT;
    public static final RevPlayViewControl$Type TOP;

    public static EnumEntries<RevPlayViewControl$Type> getEntries() {
        return $ENTRIES;
    }

    public static RevPlayViewControl$Type[] values() {
        return (RevPlayViewControl$Type[]) $VALUES.clone();
    }

    static {
        RevPlayViewControl$Type revPlayViewControl$Type = new RevPlayViewControl$Type("TOP", 0);
        TOP = revPlayViewControl$Type;
        RevPlayViewControl$Type revPlayViewControl$Type2 = new RevPlayViewControl$Type("BOTTOM", 1);
        BOTTOM = revPlayViewControl$Type2;
        RevPlayViewControl$Type revPlayViewControl$Type3 = new RevPlayViewControl$Type("LEFT", 2);
        LEFT = revPlayViewControl$Type3;
        RevPlayViewControl$Type revPlayViewControl$Type4 = new RevPlayViewControl$Type("RIGHT", 3);
        RIGHT = revPlayViewControl$Type4;
        RevPlayViewControl$Type revPlayViewControl$Type5 = new RevPlayViewControl$Type("NONE", 4);
        NONE = revPlayViewControl$Type5;
        RevPlayViewControl$Type revPlayViewControl$Type6 = new RevPlayViewControl$Type("ALPHA", 5);
        ALPHA = revPlayViewControl$Type6;
        RevPlayViewControl$Type[] revPlayViewControl$TypeArr = {revPlayViewControl$Type, revPlayViewControl$Type2, revPlayViewControl$Type3, revPlayViewControl$Type4, revPlayViewControl$Type5, revPlayViewControl$Type6};
        $VALUES = revPlayViewControl$TypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPlayViewControl$TypeArr);
    }

    public static RevPlayViewControl$Type valueOf(String str) {
        return (RevPlayViewControl$Type) Enum.valueOf(RevPlayViewControl$Type.class, str);
    }

    public RevPlayViewControl$Type(String str, int i) {
    }
}
