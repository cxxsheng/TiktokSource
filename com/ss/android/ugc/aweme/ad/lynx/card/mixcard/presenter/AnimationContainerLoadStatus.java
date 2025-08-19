package com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnimationContainerLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationContainerLoadStatus[] $VALUES;
    public static final AnimationContainerLoadStatus FAILED;
    public static final AnimationContainerLoadStatus INIT;
    public static final AnimationContainerLoadStatus LOADING;
    public static final AnimationContainerLoadStatus SUCCESS;

    public static EnumEntries<AnimationContainerLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static AnimationContainerLoadStatus[] values() {
        return (AnimationContainerLoadStatus[]) $VALUES.clone();
    }

    static {
        AnimationContainerLoadStatus animationContainerLoadStatus = new AnimationContainerLoadStatus("INIT", 0);
        INIT = animationContainerLoadStatus;
        AnimationContainerLoadStatus animationContainerLoadStatus2 = new AnimationContainerLoadStatus("LOADING", 1);
        LOADING = animationContainerLoadStatus2;
        AnimationContainerLoadStatus animationContainerLoadStatus3 = new AnimationContainerLoadStatus("SUCCESS", 2);
        SUCCESS = animationContainerLoadStatus3;
        AnimationContainerLoadStatus animationContainerLoadStatus4 = new AnimationContainerLoadStatus("FAILED", 3);
        FAILED = animationContainerLoadStatus4;
        AnimationContainerLoadStatus[] animationContainerLoadStatusArr = {animationContainerLoadStatus, animationContainerLoadStatus2, animationContainerLoadStatus3, animationContainerLoadStatus4};
        $VALUES = animationContainerLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationContainerLoadStatusArr);
    }

    public static AnimationContainerLoadStatus valueOf(String str) {
        return (AnimationContainerLoadStatus) Enum.valueOf(AnimationContainerLoadStatus.class, str);
    }

    public AnimationContainerLoadStatus(String str, int i) {
    }
}
