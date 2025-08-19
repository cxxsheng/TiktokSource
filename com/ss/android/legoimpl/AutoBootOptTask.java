package com.ss.android.legoimpl;

import com.ss.android.ugc.aweme.lego.condition.NoUICondition;
import com.ss.android.ugc.nimbleworker.Condition;

/* loaded from: classes.dex */
public final class AutoBootOptTask extends AutoBootOptBaseTask {
    @Override // com.ss.android.legoimpl.AutoBootOptBaseTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        return NoUICondition.INSTANCE;
    }
}
