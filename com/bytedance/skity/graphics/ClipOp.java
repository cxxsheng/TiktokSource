package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ClipOp {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClipOp[] $VALUES;
    public static final ClipOp Difference;
    public static final ClipOp Intersect;

    public static EnumEntries<ClipOp> getEntries() {
        return $ENTRIES;
    }

    public static ClipOp[] values() {
        return (ClipOp[]) $VALUES.clone();
    }

    static {
        ClipOp clipOp = new ClipOp("Intersect", 0);
        Intersect = clipOp;
        ClipOp clipOp2 = new ClipOp("Difference", 1);
        Difference = clipOp2;
        ClipOp[] clipOpArr = {clipOp, clipOp2};
        $VALUES = clipOpArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clipOpArr);
    }

    public static ClipOp valueOf(String str) {
        return (ClipOp) Enum.valueOf(ClipOp.class, str);
    }

    public ClipOp(String str, int i) {
    }
}
