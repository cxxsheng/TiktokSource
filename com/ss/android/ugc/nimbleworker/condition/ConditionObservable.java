package com.ss.android.ugc.nimbleworker.condition;

import java.util.Set;

/* loaded from: classes21.dex */
public interface ConditionObservable {
    void addObserver(ConditionObserver conditionObserver);

    void notifyObserversCollect(boolean z, Set<Integer> set);

    void notifyObserversUpdate(int i);

    void removeObserver(ConditionObserver conditionObserver);
}
