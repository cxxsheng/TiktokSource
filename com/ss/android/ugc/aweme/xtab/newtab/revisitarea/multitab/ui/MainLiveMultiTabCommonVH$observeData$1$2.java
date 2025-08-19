package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.multitab.ui;

import X.C0APH;
import X.C932030aFi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.revisitarea.multitab.ui.MainLiveMultiTabCommonVH$observeData$1$2", f = "MainLiveMultiTabCommonVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class MainLiveMultiTabCommonVH$observeData$1$2 extends SuspendLambda implements Function2<C0APH, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C932030aFi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainLiveMultiTabCommonVH$observeData$1$2(C932030aFi c932030aFi, Continuation<? super MainLiveMultiTabCommonVH$observeData$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c932030aFi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainLiveMultiTabCommonVH$observeData$1$2 mainLiveMultiTabCommonVH$observeData$1$2 = new MainLiveMultiTabCommonVH$observeData$1$2(this.this$0, continuation);
        mainLiveMultiTabCommonVH$observeData$1$2.L$0 = obj;
        return mainLiveMultiTabCommonVH$observeData$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0APH c0aph, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0aph, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0APH c0aph = (C0APH) this.L$0;
            if (c0aph == null) {
                return Unit.INSTANCE;
            }
            this.this$0.h2(c0aph);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
