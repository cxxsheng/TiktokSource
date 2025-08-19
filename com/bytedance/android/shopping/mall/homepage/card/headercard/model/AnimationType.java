package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationType[] $VALUES;
    public static final AnimationType LOTTIE_CAROUSEL;
    public static final AnimationType LOTTIE_WITH_INFO;
    public static final AnimationType NONE;
    public static final AnimationType PRODUCT_CAROUSEL;
    public static final AnimationType TAG_FLIP;
    public static final AnimationType TAG_FLIP_AND_PRODUCT_CAROUSEL;
    public static final AnimationType TAG_PRODUCT_CAROUSEL;
    public static final AnimationType TAG_SUB_PRODUCT_CAROUSEL;
    public static final AnimationType TASK_CAROUSEL;
    public static final AnimationType WEBP_CAROUSEL;
    public final int value;

    public static EnumEntries<AnimationType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnimationType[] values() {
        return (AnimationType[]) $VALUES.clone();
    }

    static {
        AnimationType animationType = new AnimationType("NONE", 0, 0);
        NONE = animationType;
        AnimationType animationType2 = new AnimationType("PRODUCT_CAROUSEL", 1, 1);
        PRODUCT_CAROUSEL = animationType2;
        AnimationType animationType3 = new AnimationType("TAG_FLIP", 2, 2);
        TAG_FLIP = animationType3;
        AnimationType animationType4 = new AnimationType("TAG_FLIP_AND_PRODUCT_CAROUSEL", 3, 3);
        TAG_FLIP_AND_PRODUCT_CAROUSEL = animationType4;
        AnimationType animationType5 = new AnimationType("TAG_PRODUCT_CAROUSEL", 4, 4);
        TAG_PRODUCT_CAROUSEL = animationType5;
        AnimationType animationType6 = new AnimationType("TASK_CAROUSEL", 5, 5);
        TASK_CAROUSEL = animationType6;
        AnimationType animationType7 = new AnimationType("LOTTIE_WITH_INFO", 6, 6);
        LOTTIE_WITH_INFO = animationType7;
        AnimationType animationType8 = new AnimationType("TAG_SUB_PRODUCT_CAROUSEL", 7, 7);
        TAG_SUB_PRODUCT_CAROUSEL = animationType8;
        AnimationType animationType9 = new AnimationType("LOTTIE_CAROUSEL", 8, 8);
        LOTTIE_CAROUSEL = animationType9;
        AnimationType animationType10 = new AnimationType("WEBP_CAROUSEL", 9, 9);
        WEBP_CAROUSEL = animationType10;
        AnimationType[] animationTypeArr = {animationType, animationType2, animationType3, animationType4, animationType5, animationType6, animationType7, animationType8, animationType9, animationType10};
        $VALUES = animationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
    }

    public static AnimationType valueOf(String str) {
        return (AnimationType) Enum.valueOf(AnimationType.class, str);
    }

    public AnimationType(String str, int i, int i2) {
        this.value = i2;
    }
}
