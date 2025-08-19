package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C1105560elb;
import X.C1105700elp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FollowTask extends AbsFollowTask {
    public final Function2<? super C1105560elb, ? super String, Unit> e;

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask
    public final Function2<C1105560elb, String, Unit> LJIIIIZZ() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowTask(C1105700elp params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = AFLambdaS438S0000000_25.get$arr$(16);
    }
}
