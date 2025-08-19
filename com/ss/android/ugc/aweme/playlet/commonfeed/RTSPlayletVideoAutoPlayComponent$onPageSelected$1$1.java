package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1693640u47;
import X.C1693940u4b;
import X.C1700230uEk;
import X.InterfaceC1700240uEl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1", f = "RTSPlayletVideoAutoPlayComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1 extends SuspendLambda implements Function2<C1693640u47, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RTSPlayletVideoAutoPlayComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1(RTSPlayletVideoAutoPlayComponent rTSPlayletVideoAutoPlayComponent, Continuation<? super RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1> continuation) {
        super(2, continuation);
        this.this$0 = rTSPlayletVideoAutoPlayComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1 rTSPlayletVideoAutoPlayComponent$onPageSelected$1$1 = new RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1(this.this$0, continuation);
        rTSPlayletVideoAutoPlayComponent$onPageSelected$1$1.L$0 = obj;
        return rTSPlayletVideoAutoPlayComponent$onPageSelected$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1693640u47 c1693640u47, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1693640u47, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1693640u47 c1693640u47 = (C1693640u47) this.L$0;
            C1700230uEk c1700230uEk = (C1700230uEk) this.this$0.A.getValue();
            c1700230uEk.getClass();
            if (c1693640u47 != null) {
                C1693940u4b c1693940u4b = (C1693940u4b) c1693640u47;
                InterfaceC1700240uEl interfaceC1700240uEl = c1700230uEk.c;
                if (interfaceC1700240uEl != null) {
                    interfaceC1700240uEl.LJIIIZ(c1693940u4b.LJIIZILJ);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
