package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.ConditionObservable;
import com.ss.android.ugc.nimbleworker.condition.ConditionObserver;
import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedLandingPageCondition extends LandingBaseCondition implements ConditionObserver {
    public final SimpleCondition out;
    public final SimpleCondition self;

    public final SimpleCondition getOut() {
        return this.out;
    }

    public final SimpleCondition getSelf() {
        return this.self;
    }

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public void onUpdate(int i) {
        this.self.onUpdate(i);
        this.out.onUpdate(i);
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.SimpleCondition, com.ss.android.ugc.nimbleworker.Condition
    public boolean onSelfCollect(Set<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (needReschedule()) {
            ids.add(Integer.valueOf(getId()));
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.SimpleCondition, com.ss.android.ugc.nimbleworker.Condition
    public int onSelfUpdate(int i) {
        int i2 = 2;
        if (this.self.getState() != 2 && this.out.getState() != 2) {
            i2 = (this.self.getState() == 0 || this.out.getState() == 0) ? 0 : 1;
        }
        setState(i2);
        return i2;
    }

    @Override // com.ss.android.ugc.nimbleworker.condition.ConditionObserver
    public void update(ConditionObservable observable, int i) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        super.onUpdate(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedLandingPageCondition(SimpleCondition self, SimpleCondition out) {
        super(ConditionAuto.INSTANCE.autoId(), 0, true);
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(out, "out");
        this.self = self;
        this.out = out;
        self.addObserver(this);
        out.addObserver(this);
        super.onUpdate(0);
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
