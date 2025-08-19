package com.bytedance.android.livesdk.livecommerce.room.smallwindow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LabelType[] $VALUES;
    public static final LabelType EXPLAIN;
    public static final LabelType LOTTERY;
    public static final LabelType RED_PACK;
    public final int type;

    public static EnumEntries<LabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LabelType[] values() {
        return (LabelType[]) $VALUES.clone();
    }

    static {
        LabelType labelType = new LabelType("LOTTERY", 0, 1);
        LOTTERY = labelType;
        LabelType labelType2 = new LabelType("RED_PACK", 1, 2);
        RED_PACK = labelType2;
        LabelType labelType3 = new LabelType("EXPLAIN", 2, 3);
        EXPLAIN = labelType3;
        LabelType[] labelTypeArr = {labelType, labelType2, labelType3};
        $VALUES = labelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(labelTypeArr);
    }

    public static LabelType valueOf(String str) {
        return (LabelType) Enum.valueOf(LabelType.class, str);
    }

    public LabelType(String str, int i, int i2) {
        this.type = i2;
    }
}
