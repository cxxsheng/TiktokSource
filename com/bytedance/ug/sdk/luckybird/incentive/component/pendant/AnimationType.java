package com.bytedance.ug.sdk.luckybird.incentive.component.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationType[] $VALUES;
    public static final AnimationType ALPHA;
    public static final AnimationType SCALE_X;
    public static final AnimationType SCALE_Y;
    public static final AnimationType TRANSLATION;
    public static final AnimationType VALUE_ANIMATION;
    public final String type;

    public static EnumEntries<AnimationType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static AnimationType[] values() {
        return (AnimationType[]) $VALUES.clone();
    }

    static {
        AnimationType animationType = new AnimationType("SCALE_X", 0, "scaleX");
        SCALE_X = animationType;
        AnimationType animationType2 = new AnimationType("SCALE_Y", 1, "scaleY");
        SCALE_Y = animationType2;
        AnimationType animationType3 = new AnimationType("TRANSLATION", 2, "translation");
        TRANSLATION = animationType3;
        AnimationType animationType4 = new AnimationType("ALPHA", 3, "alpha");
        ALPHA = animationType4;
        AnimationType animationType5 = new AnimationType("VALUE_ANIMATION", 4, "value_animation");
        VALUE_ANIMATION = animationType5;
        AnimationType[] animationTypeArr = {animationType, animationType2, animationType3, animationType4, animationType5};
        $VALUES = animationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
    }

    public static AnimationType valueOf(String str) {
        return (AnimationType) Enum.valueOf(AnimationType.class, str);
    }

    public AnimationType(String str, int i, String str2) {
        this.type = str2;
    }
}
