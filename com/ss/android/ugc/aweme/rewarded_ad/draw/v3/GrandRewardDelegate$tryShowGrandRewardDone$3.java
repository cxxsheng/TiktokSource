package com.ss.android.ugc.aweme.rewarded_ad.draw.v3;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class GrandRewardDelegate$tryShowGrandRewardDone$3 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public static final GrandRewardDelegate$tryShowGrandRewardDone$3 INSTANCE = new GrandRewardDelegate$tryShowGrandRewardDone$3();

    public GrandRewardDelegate$tryShowGrandRewardDone$3() {
        super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
    }
}
