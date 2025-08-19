package com.ss.android.ugc.aweme.shortvideo.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PlanCLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlanCLifeCycle[] $VALUES;
    public static final PlanCLifeCycle None;
    public static final PlanCLifeCycle PostActivityCreated;
    public static final PlanCLifeCycle PostResumed;
    public static final PlanCLifeCycle PostStarted;

    public static EnumEntries<PlanCLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public static PlanCLifeCycle[] values() {
        return (PlanCLifeCycle[]) $VALUES.clone();
    }

    static {
        PlanCLifeCycle planCLifeCycle = new PlanCLifeCycle("None", 0);
        None = planCLifeCycle;
        PlanCLifeCycle planCLifeCycle2 = new PlanCLifeCycle("PostActivityCreated", 1);
        PostActivityCreated = planCLifeCycle2;
        PlanCLifeCycle planCLifeCycle3 = new PlanCLifeCycle("PostStarted", 2);
        PostStarted = planCLifeCycle3;
        PlanCLifeCycle planCLifeCycle4 = new PlanCLifeCycle("PostResumed", 3);
        PostResumed = planCLifeCycle4;
        PlanCLifeCycle[] planCLifeCycleArr = {planCLifeCycle, planCLifeCycle2, planCLifeCycle3, planCLifeCycle4};
        $VALUES = planCLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(planCLifeCycleArr);
    }

    public static PlanCLifeCycle valueOf(String str) {
        return (PlanCLifeCycle) Enum.valueOf(PlanCLifeCycle.class, str);
    }

    public PlanCLifeCycle(String str, int i) {
    }
}
