package com.ss.android.ugc.aweme.mix.api;

import X.AbstractC554310Lhq;
import X.C1699630uDm;
import X.C554320Lhr;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS160S1200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseCompilationFlow extends AbstractC554310Lhq<FlowAwemeSet> {
    public String u;
    public final Lazy v;

    public final C1699630uDm Fl1() {
        return (C1699630uDm) this.v.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCompilationFlow(String mixId, MixStruct mixStruct, C1699630uDm c1699630uDm, C554320Lhr config) {
        super(config);
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(config, "config");
        this.u = "";
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS160S1200000_33(c1699630uDm, mixId, mixStruct, 1));
    }
}
