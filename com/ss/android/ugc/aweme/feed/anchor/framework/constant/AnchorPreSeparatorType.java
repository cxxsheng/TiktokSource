package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class AnchorPreSeparatorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorPreSeparatorType[] $VALUES;
    public static final AnchorPreSeparatorType Custom;
    public static final AnchorPreSeparatorType Default;
    public static final AnchorPreSeparatorType Dots;
    public static final AnchorPreSeparatorType NoPreSeparator;
    public static final AnchorPreSeparatorType Vertical;
    public final int value;

    public static EnumEntries<AnchorPreSeparatorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorPreSeparatorType[] values() {
        return (AnchorPreSeparatorType[]) $VALUES.clone();
    }

    static {
        AnchorPreSeparatorType anchorPreSeparatorType = new AnchorPreSeparatorType("Default", 0, 0);
        Default = anchorPreSeparatorType;
        AnchorPreSeparatorType anchorPreSeparatorType2 = new AnchorPreSeparatorType("Vertical", 1, 1);
        Vertical = anchorPreSeparatorType2;
        AnchorPreSeparatorType anchorPreSeparatorType3 = new AnchorPreSeparatorType("Dots", 2, 2);
        Dots = anchorPreSeparatorType3;
        AnchorPreSeparatorType anchorPreSeparatorType4 = new AnchorPreSeparatorType("Custom", 3, 3);
        Custom = anchorPreSeparatorType4;
        AnchorPreSeparatorType anchorPreSeparatorType5 = new AnchorPreSeparatorType("NoPreSeparator", 4, 4);
        NoPreSeparator = anchorPreSeparatorType5;
        AnchorPreSeparatorType[] anchorPreSeparatorTypeArr = {anchorPreSeparatorType, anchorPreSeparatorType2, anchorPreSeparatorType3, anchorPreSeparatorType4, anchorPreSeparatorType5};
        $VALUES = anchorPreSeparatorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorPreSeparatorTypeArr);
    }

    public static AnchorPreSeparatorType valueOf(String str) {
        return (AnchorPreSeparatorType) Enum.valueOf(AnchorPreSeparatorType.class, str);
    }

    public AnchorPreSeparatorType(String str, int i, int i2) {
        this.value = i2;
    }
}
