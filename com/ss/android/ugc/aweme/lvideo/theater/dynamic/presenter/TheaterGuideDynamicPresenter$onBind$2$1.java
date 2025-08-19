package com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter;

import X.C09HY;
import X.C09LC;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterGuideDynamicPresenter$onBind$2$1", f = "TheaterGuideDynamicPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterGuideDynamicPresenter$onBind$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C09HY<? extends Object, ? extends Object> $theaterDataViewModel;
    public int label;
    public final /* synthetic */ TheaterGuideDynamicPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterGuideDynamicPresenter$onBind$2$1(C09HY<? extends Object, ? extends Object> c09hy, TheaterGuideDynamicPresenter theaterGuideDynamicPresenter, Continuation<? super TheaterGuideDynamicPresenter$onBind$2$1> continuation) {
        super(2, continuation);
        this.$theaterDataViewModel = c09hy;
        this.this$0 = theaterGuideDynamicPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TheaterGuideDynamicPresenter$onBind$2$1(this.$theaterDataViewModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$theaterDataViewModel.h.observe(this.this$0.getQContext().lifecycleOwner(), new C09LC(new ALambdaS888S0100000_4(this.this$0, 553)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
