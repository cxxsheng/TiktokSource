package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C20292414Ln;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public /* synthetic */ class HangoutRepoComponent$onViewCreated$1$1 extends FunctionReferenceImpl implements Function1<C20292414Ln, Unit> {
    public HangoutRepoComponent$onViewCreated$1$1(Object obj) {
        super(1, obj, HangoutRepoComponent.class, "initFetchAction", "initFetchAction(Lcom/bytedance/ies/ugc/aweme/hangout/feed/c2/flow/HangoutC2Flow;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20292414Ln c20292414Ln) {
        invoke2(c20292414Ln);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20292414Ln p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((HangoutRepoComponent) this.receiver).LJJIIJZLJL(p0);
    }
}
