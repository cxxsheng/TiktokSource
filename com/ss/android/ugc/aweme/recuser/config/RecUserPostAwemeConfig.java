package com.ss.android.ugc.aweme.recuser.config;

import X.C19323010bx;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS1023S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserPostAwemeConfig {
    public final RelationItemViewMobParams LIZ;
    public final RelationPostAwemeConfig LIZIZ;

    public RecUserPostAwemeConfig(boolean z, RelationItemViewMobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = mobParams;
        this.LIZIZ = new RelationPostAwemeConfig(z, "rec_user_list", new C19323010bx(0, 0, 63), new ALambdaS1023S0100000_38(this, 7), AFLambdaS396S0000000_38.get$arr$(444), 32);
    }
}
