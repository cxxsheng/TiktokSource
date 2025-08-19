package com.ss.android.ugc.nimbleworker.condition;

import java.util.Set;

/* loaded from: classes21.dex */
public interface ConditionObserver {
    void collect(ConditionObservable conditionObservable, boolean z, Set<Integer> set);

    void update(ConditionObservable conditionObservable, int i);
}
