package com.ixigua.xgmediachooser.other;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes30.dex */
public final class ActivityLifeCycleUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActivityState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActivityState[] $VALUES;
        public static final ActivityState CREATED;
        public static final ActivityState DESTORYED;
        public static final ActivityState PAUSED;
        public static final ActivityState RESUMED;
        public static final ActivityState STARTED;
        public static final ActivityState STOPED;

        public static EnumEntries<ActivityState> getEntries() {
            return $ENTRIES;
        }

        public static ActivityState[] values() {
            return (ActivityState[]) $VALUES.clone();
        }

        static {
            ActivityState activityState = new ActivityState("CREATED", 0);
            CREATED = activityState;
            ActivityState activityState2 = new ActivityState("STARTED", 1);
            STARTED = activityState2;
            ActivityState activityState3 = new ActivityState("RESUMED", 2);
            RESUMED = activityState3;
            ActivityState activityState4 = new ActivityState("PAUSED", 3);
            PAUSED = activityState4;
            ActivityState activityState5 = new ActivityState("STOPED", 4);
            STOPED = activityState5;
            ActivityState activityState6 = new ActivityState("DESTORYED", 5);
            DESTORYED = activityState6;
            ActivityState[] activityStateArr = {activityState, activityState2, activityState3, activityState4, activityState5, activityState6};
            $VALUES = activityStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(activityStateArr);
        }

        public static ActivityState valueOf(String str) {
            return (ActivityState) Enum.valueOf(ActivityState.class, str);
        }

        public ActivityState(String str, int i) {
        }
    }
}
