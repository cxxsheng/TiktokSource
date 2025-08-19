package com.ss.android.ugc.luckybird.pendant.feature.photoflow;

import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class PhotoFlowPlayerComponent$onStartPlayInsInner$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public static final PhotoFlowPlayerComponent$onStartPlayInsInner$2 INSTANCE = new PhotoFlowPlayerComponent$onStartPlayInsInner$2();

    public PhotoFlowPlayerComponent$onStartPlayInsInner$2() {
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
