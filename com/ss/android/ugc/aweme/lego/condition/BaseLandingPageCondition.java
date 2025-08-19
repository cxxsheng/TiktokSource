package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.condition.ConditionObservable;
import com.ss.android.ugc.nimbleworker.condition.ConditionObserver;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BaseLandingPageCondition extends Condition implements ConditionObserver {
    public final ConcurrentLinkedQueue<Condition> conditions;
    public volatile boolean needReschedule;

    public final int getPriority() {
        return -1000;
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return this.needReschedule;
    }

    public final void addCondition(Condition... c) {
        Intrinsics.checkNotNullParameter(c, "c");
        for (Condition condition : c) {
            condition.addObserver(this);
            this.conditions.add(condition);
        }
        super.onUpdate(0);
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition
    public boolean onSelfCollect(Set<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (needReschedule()) {
            ids.add(Integer.valueOf(getId()));
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLandingPageCondition(Condition... c) {
        super(ConditionAuto.INSTANCE.autoId(), 0);
        Intrinsics.checkNotNullParameter(c, "c");
        this.conditions = new ConcurrentLinkedQueue<>();
        for (Condition condition : c) {
            if (condition instanceof LandingPageFlushCondition) {
                this.needReschedule = true;
            } else {
                condition.addObserver(this);
                this.conditions.add(condition);
            }
        }
        super.onUpdate(0);
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition
    public int onSelfUpdate(int i) {
        Iterator<Condition> it = this.conditions.iterator();
        while (it.hasNext()) {
            if (it.next().getState() == 2) {
                setState(2);
                return 2;
            }
        }
        Iterator<Condition> it2 = this.conditions.iterator();
        while (it2.hasNext()) {
            if (it2.next().getState() == 0) {
                setState(0);
                return 0;
            }
        }
        setState(1);
        return 1;
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObserver
    public void update(ConditionObservable observable, int i) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        super.onUpdate(i);
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObserver
    public void collect(ConditionObservable observable, boolean z, Set<Integer> ids) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (z) {
            super.onCollect(ids);
        }
    }
}
