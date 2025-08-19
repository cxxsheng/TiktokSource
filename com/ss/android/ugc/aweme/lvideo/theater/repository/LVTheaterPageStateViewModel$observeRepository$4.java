package com.ss.android.ugc.aweme.lvideo.theater.repository;

import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$observeRepository$4", f = "LVTheaterPageStateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageStateViewModel$observeRepository$4 extends SuspendLambda implements Function2<GuideConfig, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageStateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageStateViewModel$observeRepository$4(LVTheaterPageStateViewModel lVTheaterPageStateViewModel, Continuation<? super LVTheaterPageStateViewModel$observeRepository$4> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageStateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageStateViewModel$observeRepository$4 lVTheaterPageStateViewModel$observeRepository$4 = new LVTheaterPageStateViewModel$observeRepository$4(this.this$0, continuation);
        lVTheaterPageStateViewModel$observeRepository$4.L$0 = obj;
        return lVTheaterPageStateViewModel$observeRepository$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(GuideConfig guideConfig, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(guideConfig, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.g.postValue(this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
