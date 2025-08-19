package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LabelType[] $VALUES;
    public static final LabelType CourseTrial;
    public static final LabelType GoodsTags;
    public static final LabelType SelectionTags;
    public static final LabelType SellingPoints;
    public static final LabelType ThirdCategory;
    public final int value;

    public static EnumEntries<LabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LabelType[] values() {
        return (LabelType[]) $VALUES.clone();
    }

    static {
        LabelType labelType = new LabelType("ThirdCategory", 0, 1);
        ThirdCategory = labelType;
        LabelType labelType2 = new LabelType("SellingPoints", 1, 2);
        SellingPoints = labelType2;
        LabelType labelType3 = new LabelType("GoodsTags", 2, 3);
        GoodsTags = labelType3;
        LabelType labelType4 = new LabelType("SelectionTags", 3, 4);
        SelectionTags = labelType4;
        LabelType labelType5 = new LabelType("CourseTrial", 4, 5);
        CourseTrial = labelType5;
        LabelType[] labelTypeArr = {labelType, labelType2, labelType3, labelType4, labelType5};
        $VALUES = labelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(labelTypeArr);
    }

    public static LabelType valueOf(String str) {
        return (LabelType) Enum.valueOf(LabelType.class, str);
    }

    public LabelType(String str, int i, int i2) {
        this.value = i2;
    }
}
