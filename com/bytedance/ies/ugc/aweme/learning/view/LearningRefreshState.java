package com.bytedance.ies.ugc.aweme.learning.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class LearningRefreshState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LearningRefreshState[] $VALUES;
    public static final LearningRefreshState None;
    public static final LearningRefreshState PullDownCanceled;
    public static final LearningRefreshState PullDownToRefresh;
    public static final LearningRefreshState RefreshFinish;
    public static final LearningRefreshState RefreshReleased;
    public static final LearningRefreshState RefreshWithOutPull;
    public static final LearningRefreshState Refreshing;
    public static final LearningRefreshState ReleaseToRefresh;
    public static final LearningRefreshState ReleaseToTwoLevel;
    public static final LearningRefreshState TwoLevel;
    public static final LearningRefreshState TwoLevelFinish;
    public static final LearningRefreshState TwoLevelReleased;
    public final boolean isDragging;
    public final boolean isFinishing;
    public final boolean isOpening;
    public final boolean isReleaseToOpening;
    public final boolean twoLevel;

    public static EnumEntries<LearningRefreshState> getEntries() {
        return $ENTRIES;
    }

    public final boolean getTwoLevel() {
        return this.twoLevel;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public final boolean isFinishing() {
        return this.isFinishing;
    }

    public final boolean isOpening() {
        return this.isOpening;
    }

    public final boolean isReleaseToOpening() {
        return this.isReleaseToOpening;
    }

    public static LearningRefreshState[] values() {
        return (LearningRefreshState[]) $VALUES.clone();
    }

    static {
        LearningRefreshState learningRefreshState = new LearningRefreshState(0, "None", false, false, false, false, false);
        None = learningRefreshState;
        LearningRefreshState learningRefreshState2 = new LearningRefreshState(1, "PullDownToRefresh", true, false, false, false, false);
        PullDownToRefresh = learningRefreshState2;
        LearningRefreshState learningRefreshState3 = new LearningRefreshState(2, "PullDownCanceled", false, false, false, false, false);
        PullDownCanceled = learningRefreshState3;
        LearningRefreshState learningRefreshState4 = new LearningRefreshState(3, "ReleaseToRefresh", true, false, false, false, true);
        ReleaseToRefresh = learningRefreshState4;
        LearningRefreshState learningRefreshState5 = new LearningRefreshState(4, "ReleaseToTwoLevel", true, false, false, true, true);
        ReleaseToTwoLevel = learningRefreshState5;
        LearningRefreshState learningRefreshState6 = new LearningRefreshState(5, "RefreshReleased", false, false, false, false, false);
        RefreshReleased = learningRefreshState6;
        LearningRefreshState learningRefreshState7 = new LearningRefreshState(6, "TwoLevelReleased", false, false, false, true, false);
        TwoLevelReleased = learningRefreshState7;
        LearningRefreshState learningRefreshState8 = new LearningRefreshState(7, "Refreshing", false, true, false, false, false);
        Refreshing = learningRefreshState8;
        LearningRefreshState learningRefreshState9 = new LearningRefreshState(8, "TwoLevel", false, true, false, true, false);
        TwoLevel = learningRefreshState9;
        LearningRefreshState learningRefreshState10 = new LearningRefreshState(9, "TwoLevelFinish", false, false, false, true, false);
        TwoLevelFinish = learningRefreshState10;
        LearningRefreshState learningRefreshState11 = new LearningRefreshState(10, "RefreshFinish", false, false, true, false, false);
        RefreshFinish = learningRefreshState11;
        LearningRefreshState learningRefreshState12 = new LearningRefreshState(11, "RefreshWithOutPull", false, false, false, false, false);
        RefreshWithOutPull = learningRefreshState12;
        LearningRefreshState[] learningRefreshStateArr = {learningRefreshState, learningRefreshState2, learningRefreshState3, learningRefreshState4, learningRefreshState5, learningRefreshState6, learningRefreshState7, learningRefreshState8, learningRefreshState9, learningRefreshState10, learningRefreshState11, learningRefreshState12};
        $VALUES = learningRefreshStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(learningRefreshStateArr);
    }

    public static LearningRefreshState valueOf(String str) {
        return (LearningRefreshState) Enum.valueOf(LearningRefreshState.class, str);
    }

    public LearningRefreshState(int i, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.isDragging = z;
        this.isOpening = z2;
        this.isFinishing = z3;
        this.twoLevel = z4;
        this.isReleaseToOpening = z5;
    }
}
