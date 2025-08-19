package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.condition.ConditionObservable;
import com.ss.android.ugc.nimbleworker.condition.ConditionObserver;
import com.ss.android.ugc.nimbleworker.condition.DynamicCondition;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BaseDynamicCondition extends DynamicCondition implements ConditionObserver {
    public final ConcurrentLinkedQueue<Condition> conditions;
    public volatile Condition origin;
    public final AtomicInteger s;

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return true;
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition
    public void recycle() {
        if (this.s.get() < 0) {
            return;
        }
        while (!this.s.compareAndSet(0, -1)) {
            if (this.s.get() < 0) {
                return;
            }
        }
        Iterator<Condition> it = this.conditions.iterator();
        while (it.hasNext()) {
            it.next().removeObserver(this);
        }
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

    @Override // com.ss.android.ugc.nimbleworker.Condition
    public int onSelfUpdate(int i) {
        Condition condition = this.origin;
        if (condition != null) {
            if (condition.getState() == 2) {
                setState(2);
                return 2;
            }
            if (condition.getState() == 0) {
                setState(0);
                return 0;
            }
        }
        setState(1);
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDynamicCondition(List<? extends Condition> c) {
        super(ConditionAuto.INSTANCE.autoId(), 0);
        Intrinsics.checkNotNullParameter(c, "c");
        this.conditions = new ConcurrentLinkedQueue<>();
        this.s = new AtomicInteger(0);
        for (Condition condition : c) {
            condition.addObserver(this);
            this.conditions.add(condition);
        }
        super.onUpdate(0);
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.DynamicCondition
    public void setCondition(Condition condition) {
        if (this.s.get() < 0) {
            return;
        }
        while (!this.s.compareAndSet(0, 1)) {
            if (this.s.get() < 0) {
                return;
            }
        }
        if (!Intrinsics.areEqual(this.origin, condition)) {
            if (condition != null) {
                condition.addObserver(this);
                this.conditions.add(condition);
            }
            this.origin = condition;
            super.onUpdate(0);
        }
        this.s.compareAndSet(1, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDynamicCondition(BaseDynamicCondition condition) {
        super(ConditionAuto.INSTANCE.autoId(), 0);
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.conditions = new ConcurrentLinkedQueue<>();
        this.s = new AtomicInteger(0);
        Iterator<Condition> it = condition.conditions.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Condition next = it.next();
            next.addObserver(this);
            this.conditions.add(next);
        }
        super.onUpdate(0);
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
