package com.bytedance.gamecp.cloudgame_impl.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ActivityLifecycleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityLifecycleState[] $VALUES;
    public static final ActivityLifecycleState ON_CREATE;
    public static final ActivityLifecycleState ON_DESTROY;
    public static final ActivityLifecycleState ON_PAUSE;
    public static final ActivityLifecycleState ON_RESUME;
    public static final ActivityLifecycleState ON_START;
    public static final ActivityLifecycleState ON_STOP;

    public static EnumEntries<ActivityLifecycleState> getEntries() {
        return $ENTRIES;
    }

    public static ActivityLifecycleState[] values() {
        return (ActivityLifecycleState[]) $VALUES.clone();
    }

    static {
        ActivityLifecycleState activityLifecycleState = new ActivityLifecycleState("ON_CREATE", 0);
        ON_CREATE = activityLifecycleState;
        ActivityLifecycleState activityLifecycleState2 = new ActivityLifecycleState("ON_START", 1);
        ON_START = activityLifecycleState2;
        ActivityLifecycleState activityLifecycleState3 = new ActivityLifecycleState("ON_RESUME", 2);
        ON_RESUME = activityLifecycleState3;
        ActivityLifecycleState activityLifecycleState4 = new ActivityLifecycleState("ON_PAUSE", 3);
        ON_PAUSE = activityLifecycleState4;
        ActivityLifecycleState activityLifecycleState5 = new ActivityLifecycleState("ON_STOP", 4);
        ON_STOP = activityLifecycleState5;
        ActivityLifecycleState activityLifecycleState6 = new ActivityLifecycleState("ON_DESTROY", 5);
        ON_DESTROY = activityLifecycleState6;
        ActivityLifecycleState[] activityLifecycleStateArr = {activityLifecycleState, activityLifecycleState2, activityLifecycleState3, activityLifecycleState4, activityLifecycleState5, activityLifecycleState6};
        $VALUES = activityLifecycleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityLifecycleStateArr);
    }

    public static ActivityLifecycleState valueOf(String str) {
        return (ActivityLifecycleState) Enum.valueOf(ActivityLifecycleState.class, str);
    }

    public ActivityLifecycleState(String str, int i) {
    }
}
