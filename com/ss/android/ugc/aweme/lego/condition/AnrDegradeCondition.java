package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public final class AnrDegradeCondition extends SimpleCondition {
    public static final AnrDegradeCondition INSTANCE = new AnrDegradeCondition();

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return true;
    }

    public AnrDegradeCondition() {
        super(101, 1);
    }
}
