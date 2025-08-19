package com.ss.android.ugc.nimbleworker.condition;

import com.ss.android.ugc.nimbleworker.NimbleWorker;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes21.dex */
public abstract class BaseCondition {
    public final int id;
    public volatile int state;

    public abstract boolean needReschedule();

    public abstract Set<Integer> onCollect(Set<Integer> set);

    public abstract void onUpdate(int i);

    public final int getId() {
        return this.id;
    }

    public final int getState() {
        return this.state;
    }

    public final Set<Integer> collect() {
        HashSet hashSet = new HashSet();
        onCollect(hashSet);
        return hashSet;
    }

    public final void reschedule() {
        Set<Integer> setCollect = collect();
        if (!setCollect.isEmpty()) {
            NimbleWorker.reschedule(setCollect);
        }
    }

    public final void update(int i) {
        onUpdate(i);
    }

    public final boolean setState(int i) {
        int i2 = this.state;
        if (this.state != i) {
            this.state = i;
            if (i2 == 0) {
                NimbleWorker.notifyStateChanged();
                return true;
            }
            return true;
        }
        return false;
    }

    public final void updateAndReschedule(int i) {
        Set<Integer> setCollect = collect();
        update(i);
        if (!setCollect.isEmpty()) {
            NimbleWorker.reschedule(setCollect);
        }
    }

    public BaseCondition(int i, int i2) {
        this.id = i;
        this.state = i2;
    }
}
