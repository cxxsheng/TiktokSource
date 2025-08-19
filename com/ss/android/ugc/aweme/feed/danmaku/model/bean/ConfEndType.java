package com.ss.android.ugc.aweme.feed.danmaku.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ConfEndType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfEndType[] $VALUES;
    public static final ConfEndType Default;
    public static final ConfEndType Landscape;
    public static final ConfEndType PAD;
    public static final ConfEndType PC;
    public static final ConfEndType Portrait;
    public final int value;

    public static EnumEntries<ConfEndType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ConfEndType[] values() {
        return (ConfEndType[]) $VALUES.clone();
    }

    static {
        ConfEndType confEndType = new ConfEndType("Default", 0, 0);
        Default = confEndType;
        ConfEndType confEndType2 = new ConfEndType("Portrait", 1, 1);
        Portrait = confEndType2;
        ConfEndType confEndType3 = new ConfEndType("Landscape", 2, 2);
        Landscape = confEndType3;
        ConfEndType confEndType4 = new ConfEndType("PAD", 3, 3);
        PAD = confEndType4;
        ConfEndType confEndType5 = new ConfEndType("PC", 4, 4);
        PC = confEndType5;
        ConfEndType[] confEndTypeArr = {confEndType, confEndType2, confEndType3, confEndType4, confEndType5};
        $VALUES = confEndTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(confEndTypeArr);
    }

    public static ConfEndType valueOf(String str) {
        return (ConfEndType) Enum.valueOf(ConfEndType.class, str);
    }

    public ConfEndType(String str, int i, int i2) {
        this.value = i2;
    }
}
