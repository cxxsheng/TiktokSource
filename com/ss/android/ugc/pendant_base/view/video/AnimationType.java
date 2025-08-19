package com.ss.android.ugc.pendant_base.view.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationType[] $VALUES;
    public static final AnimationType NONE;
    public static final AnimationType OPEN_RED_PACKET;
    public static final AnimationType PROGRESS_ANIMATION;

    public static EnumEntries<AnimationType> getEntries() {
        return $ENTRIES;
    }

    public static AnimationType[] values() {
        return (AnimationType[]) $VALUES.clone();
    }

    static {
        AnimationType animationType = new AnimationType("NONE", 0);
        NONE = animationType;
        AnimationType animationType2 = new AnimationType("OPEN_RED_PACKET", 1);
        OPEN_RED_PACKET = animationType2;
        AnimationType animationType3 = new AnimationType("PROGRESS_ANIMATION", 2);
        PROGRESS_ANIMATION = animationType3;
        AnimationType[] animationTypeArr = {animationType, animationType2, animationType3};
        $VALUES = animationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
    }

    public static AnimationType valueOf(String str) {
        return (AnimationType) Enum.valueOf(AnimationType.class, str);
    }

    public AnimationType(String str, int i) {
    }
}
