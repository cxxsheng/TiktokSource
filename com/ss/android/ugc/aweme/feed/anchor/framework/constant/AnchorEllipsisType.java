package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class AnchorEllipsisType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorEllipsisType[] $VALUES;
    public static final AnchorEllipsisType End;
    public static final AnchorEllipsisType Middle;
    public static final AnchorEllipsisType NoEllipsis;
    public static final AnchorEllipsisType Start;
    public final int value;

    public static EnumEntries<AnchorEllipsisType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorEllipsisType[] values() {
        return (AnchorEllipsisType[]) $VALUES.clone();
    }

    static {
        AnchorEllipsisType anchorEllipsisType = new AnchorEllipsisType("End", 0, 0);
        End = anchorEllipsisType;
        AnchorEllipsisType anchorEllipsisType2 = new AnchorEllipsisType("Middle", 1, 1);
        Middle = anchorEllipsisType2;
        AnchorEllipsisType anchorEllipsisType3 = new AnchorEllipsisType("Start", 2, 2);
        Start = anchorEllipsisType3;
        AnchorEllipsisType anchorEllipsisType4 = new AnchorEllipsisType("NoEllipsis", 3, 100);
        NoEllipsis = anchorEllipsisType4;
        AnchorEllipsisType[] anchorEllipsisTypeArr = {anchorEllipsisType, anchorEllipsisType2, anchorEllipsisType3, anchorEllipsisType4};
        $VALUES = anchorEllipsisTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorEllipsisTypeArr);
    }

    public static AnchorEllipsisType valueOf(String str) {
        return (AnchorEllipsisType) Enum.valueOf(AnchorEllipsisType.class, str);
    }

    public AnchorEllipsisType(String str, int i, int i2) {
        this.value = i2;
    }
}
