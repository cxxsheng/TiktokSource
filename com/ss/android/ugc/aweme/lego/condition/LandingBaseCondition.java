package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public class LandingBaseCondition extends SimpleCondition {
    public final boolean isFlushable;

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return true;
    }

    public final boolean isFlushable() {
        return this.isFlushable;
    }

    public LandingBaseCondition(int i, int i2, boolean z) {
        super(i, i2);
        this.isFlushable = z;
    }
}
