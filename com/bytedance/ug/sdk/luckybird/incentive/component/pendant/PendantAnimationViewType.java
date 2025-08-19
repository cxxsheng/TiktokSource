package com.bytedance.ug.sdk.luckybird.incentive.component.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class PendantAnimationViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantAnimationViewType[] $VALUES;
    public static final PendantAnimationViewType ANIM_LAYER;
    public static final PendantAnimationViewType BOTTOM_TEXT_NUMBER_INCREASE;
    public static final PendantAnimationViewType CENTER_CUSTOM_VIEW;
    public static final PendantAnimationViewType CENTER_IMAGE;
    public static final PendantAnimationViewType CENTER_LOTTIE;
    public static final PendantAnimationViewType CENTER_STROKE_TEXT;
    public static final PendantAnimationViewType CENTER_STROKE_TEXT_BG;
    public static final PendantAnimationViewType CENTER_SUN_TEXT_NUMBER_INCREASE;
    public static final PendantAnimationViewType CENTER_TEXT;
    public static final PendantAnimationViewType EXTEND_CONTAINER;
    public static final PendantAnimationViewType EXTEND_TEXT;
    public static final PendantAnimationViewType EXTEND_TEXT_NUMBER_INCREASE;
    public static final PendantAnimationViewType PROGRESS_ANIMATION;
    public final int viewType;

    public static EnumEntries<PendantAnimationViewType> getEntries() {
        return $ENTRIES;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public static PendantAnimationViewType[] values() {
        return (PendantAnimationViewType[]) $VALUES.clone();
    }

    static {
        PendantAnimationViewType pendantAnimationViewType = new PendantAnimationViewType("CENTER_TEXT", 0, 1);
        CENTER_TEXT = pendantAnimationViewType;
        PendantAnimationViewType pendantAnimationViewType2 = new PendantAnimationViewType("CENTER_IMAGE", 1, 2);
        CENTER_IMAGE = pendantAnimationViewType2;
        PendantAnimationViewType pendantAnimationViewType3 = new PendantAnimationViewType("CENTER_LOTTIE", 2, 3);
        CENTER_LOTTIE = pendantAnimationViewType3;
        PendantAnimationViewType pendantAnimationViewType4 = new PendantAnimationViewType("CENTER_CUSTOM_VIEW", 3, 4);
        CENTER_CUSTOM_VIEW = pendantAnimationViewType4;
        PendantAnimationViewType pendantAnimationViewType5 = new PendantAnimationViewType("EXTEND_TEXT", 4, 5);
        EXTEND_TEXT = pendantAnimationViewType5;
        PendantAnimationViewType pendantAnimationViewType6 = new PendantAnimationViewType("EXTEND_CONTAINER", 5, 6);
        EXTEND_CONTAINER = pendantAnimationViewType6;
        PendantAnimationViewType pendantAnimationViewType7 = new PendantAnimationViewType("EXTEND_TEXT_NUMBER_INCREASE", 6, 7);
        EXTEND_TEXT_NUMBER_INCREASE = pendantAnimationViewType7;
        PendantAnimationViewType pendantAnimationViewType8 = new PendantAnimationViewType("PROGRESS_ANIMATION", 7, 8);
        PROGRESS_ANIMATION = pendantAnimationViewType8;
        PendantAnimationViewType pendantAnimationViewType9 = new PendantAnimationViewType("CENTER_SUN_TEXT_NUMBER_INCREASE", 8, 9);
        CENTER_SUN_TEXT_NUMBER_INCREASE = pendantAnimationViewType9;
        PendantAnimationViewType pendantAnimationViewType10 = new PendantAnimationViewType("BOTTOM_TEXT_NUMBER_INCREASE", 9, 10);
        BOTTOM_TEXT_NUMBER_INCREASE = pendantAnimationViewType10;
        PendantAnimationViewType pendantAnimationViewType11 = new PendantAnimationViewType("ANIM_LAYER", 10, 11);
        ANIM_LAYER = pendantAnimationViewType11;
        PendantAnimationViewType pendantAnimationViewType12 = new PendantAnimationViewType("CENTER_STROKE_TEXT", 11, 12);
        CENTER_STROKE_TEXT = pendantAnimationViewType12;
        PendantAnimationViewType pendantAnimationViewType13 = new PendantAnimationViewType("CENTER_STROKE_TEXT_BG", 12, 13);
        CENTER_STROKE_TEXT_BG = pendantAnimationViewType13;
        PendantAnimationViewType[] pendantAnimationViewTypeArr = {pendantAnimationViewType, pendantAnimationViewType2, pendantAnimationViewType3, pendantAnimationViewType4, pendantAnimationViewType5, pendantAnimationViewType6, pendantAnimationViewType7, pendantAnimationViewType8, pendantAnimationViewType9, pendantAnimationViewType10, pendantAnimationViewType11, pendantAnimationViewType12, pendantAnimationViewType13};
        $VALUES = pendantAnimationViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantAnimationViewTypeArr);
    }

    public static PendantAnimationViewType valueOf(String str) {
        return (PendantAnimationViewType) Enum.valueOf(PendantAnimationViewType.class, str);
    }

    public PendantAnimationViewType(String str, int i, int i2) {
        this.viewType = i2;
    }
}
