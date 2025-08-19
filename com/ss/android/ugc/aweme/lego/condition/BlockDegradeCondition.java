package com.ss.android.ugc.aweme.lego.condition;

import com.ss.android.ugc.nimbleworker.condition.SimpleCondition;

/* loaded from: classes21.dex */
public final class BlockDegradeCondition extends SimpleCondition {
    public static final BlockDegradeCondition INSTANCE = new BlockDegradeCondition();

    @Override // com.ss.android.ugc.nimbleworker.Condition, com.ss.android.ugc.nimbleworker.condition.BaseCondition
    public boolean needReschedule() {
        return true;
    }

    public BlockDegradeCondition() {
        super(103, 1);
    }
}
