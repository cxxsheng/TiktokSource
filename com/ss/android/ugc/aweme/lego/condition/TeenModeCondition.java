package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public final class TeenModeCondition extends SimpleCondition {
    public static final TeenModeCondition INSTANCE = new TeenModeCondition();

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return true;
    }

    public TeenModeCondition() {
        super(102, 1);
    }
}
