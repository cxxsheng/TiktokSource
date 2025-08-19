package com.bytedance.android.shopping.store.home.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class AnimationStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationStatus[] $VALUES;
    public static final AnimationStatus DEFAULT;
    public static final AnimationStatus FINISHED;
    public static final AnimationStatus RUNNING;

    public static EnumEntries<AnimationStatus> getEntries() {
        return $ENTRIES;
    }

    public static AnimationStatus[] values() {
        return (AnimationStatus[]) $VALUES.clone();
    }

    static {
        AnimationStatus animationStatus = new AnimationStatus("DEFAULT", 0);
        DEFAULT = animationStatus;
        AnimationStatus animationStatus2 = new AnimationStatus("RUNNING", 1);
        RUNNING = animationStatus2;
        AnimationStatus animationStatus3 = new AnimationStatus("FINISHED", 2);
        FINISHED = animationStatus3;
        AnimationStatus[] animationStatusArr = {animationStatus, animationStatus2, animationStatus3};
        $VALUES = animationStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationStatusArr);
    }

    public static AnimationStatus valueOf(String str) {
        return (AnimationStatus) Enum.valueOf(AnimationStatus.class, str);
    }

    public AnimationStatus(String str, int i) {
    }
}
