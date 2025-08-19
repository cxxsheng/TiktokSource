package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control.BottomRightSeriesInfoPresenter$onBindInner$1", f = "BottomRightSeriesInfoModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomRightSeriesInfoPresenter$onBindInner$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ BottomRightSeriesInfoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomRightSeriesInfoPresenter$onBindInner$1(BottomRightSeriesInfoPresenter bottomRightSeriesInfoPresenter, Continuation<? super BottomRightSeriesInfoPresenter$onBindInner$1> continuation) {
        super(2, continuation);
        this.this$0 = bottomRightSeriesInfoPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BottomRightSeriesInfoPresenter$onBindInner$1 bottomRightSeriesInfoPresenter$onBindInner$1 = new BottomRightSeriesInfoPresenter$onBindInner$1(this.this$0, continuation);
        bottomRightSeriesInfoPresenter$onBindInner$1.Z$0 = ((Boolean) obj).booleanValue();
        return bottomRightSeriesInfoPresenter$onBindInner$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            BottomRightSeriesInfoPresenter bottomRightSeriesInfoPresenter = this.this$0;
            bottomRightSeriesInfoPresenter.d = z;
            bottomRightSeriesInfoPresenter.b0();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
