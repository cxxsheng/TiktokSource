package com.bytedance.android.livesdk.widget;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class CountdownTaskWidget$startCountDown$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public CountdownTaskWidget$startCountDown$2(Object obj) {
        super(1, obj, CountdownTaskWidget.class, "onCountdownError", "onCountdownError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CountdownTaskWidget) this.receiver).clear();
        ALogger.e("CountdownTaskWidget", "error occurred when countdown", p0);
    }
}
