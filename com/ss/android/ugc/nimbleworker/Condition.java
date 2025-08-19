package com.ss.android.ugc.nimbleworker;

import com.ss.android.ugc.nimbleworker.condition.BaseCondition;
import com.ss.android.ugc.nimbleworker.condition.ConditionObservable;
import com.ss.android.ugc.nimbleworker.condition.ConditionObserver;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public abstract class Condition extends BaseCondition implements ConditionObservable {
    public final ConcurrentLinkedQueue<ConditionObserver> observers;

    @Override // com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return false;
    }

    public abstract boolean onSelfCollect(Set<Integer> set);

    public abstract int onSelfUpdate(int i);

    public void recycle() {
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObservable
    public void addObserver(ConditionObserver conditionObserver) {
        this.observers.add(conditionObserver);
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public Set<Integer> onCollect(Set<Integer> set) {
        notifyObserversCollect(onSelfCollect(set), set);
        return set;
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public void onUpdate(int i) {
        notifyObserversUpdate(onSelfUpdate(i));
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObservable
    public void removeObserver(ConditionObserver conditionObserver) {
        this.observers.remove(conditionObserver);
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObservable
    public void notifyObserversUpdate(int i) {
        Iterator<ConditionObserver> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().update(this, i);
        }
    }

    public Condition(int i, int i2) {
        super(i, i2);
        this.observers = new ConcurrentLinkedQueue<>();
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObservable
    public void notifyObserversCollect(boolean z, Set<Integer> set) {
        Iterator<ConditionObserver> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().collect(this, z, set);
        }
    }
}
