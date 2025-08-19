package com.ss.android.ugc.pendant_base.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class GoldCountDownPendant$loadLottieRes$1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GoldCountDownPendant$loadLottieRes$1(Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$callback = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        this.$callback.invoke(Boolean.valueOf(bool.booleanValue()));
        return Unit.INSTANCE;
    }
}
