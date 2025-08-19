package com.ss.android.ugc.aweme.partshow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationType[] $VALUES;
    public static final AnimationType ANIMATION_AUTO_TO_FIX_FULL;
    public static final AnimationType ANIMATION_DRAG_FINISH;
    public static final AnimationType ANIMATION_PAGE_ENTER;
    public static final AnimationType ANIMATION_PAGE_EXIT;
    public static final AnimationType ANIMATION_TO_BACK_TO_7PAGE;
    public static final AnimationType ANIMATION_TO_FIX_FULL;

    public static EnumEntries<AnimationType> getEntries() {
        return $ENTRIES;
    }

    public static AnimationType[] values() {
        return (AnimationType[]) $VALUES.clone();
    }

    static {
        AnimationType animationType = new AnimationType("ANIMATION_PAGE_ENTER", 0);
        ANIMATION_PAGE_ENTER = animationType;
        AnimationType animationType2 = new AnimationType("ANIMATION_PAGE_EXIT", 1);
        ANIMATION_PAGE_EXIT = animationType2;
        AnimationType animationType3 = new AnimationType("ANIMATION_TO_FIX_FULL", 2);
        ANIMATION_TO_FIX_FULL = animationType3;
        AnimationType animationType4 = new AnimationType("ANIMATION_AUTO_TO_FIX_FULL", 3);
        ANIMATION_AUTO_TO_FIX_FULL = animationType4;
        AnimationType animationType5 = new AnimationType("ANIMATION_TO_BACK_TO_7PAGE", 4);
        ANIMATION_TO_BACK_TO_7PAGE = animationType5;
        AnimationType animationType6 = new AnimationType("ANIMATION_DRAG_FINISH", 5);
        ANIMATION_DRAG_FINISH = animationType6;
        AnimationType[] animationTypeArr = {animationType, animationType2, animationType3, animationType4, animationType5, animationType6};
        $VALUES = animationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
    }

    public static AnimationType valueOf(String str) {
        return (AnimationType) Enum.valueOf(AnimationType.class, str);
    }

    public AnimationType(String str, int i) {
    }
}
