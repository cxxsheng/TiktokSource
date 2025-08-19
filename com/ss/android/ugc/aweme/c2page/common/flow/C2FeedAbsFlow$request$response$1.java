package com.ss.android.ugc.aweme.c2page.common.flow;

import X.InterfaceC551120Lch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [RESP] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$response$1", f = "C2FeedAbsFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class C2FeedAbsFlow$request$response$1<RESP> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RESP>, Object> {

    /* JADX INFO: Incorrect field signature: TPARAM; */
    public final /* synthetic */ InterfaceC551120Lch $requestParams;
    public int label;
    public final /* synthetic */ C2FeedAbsFlow<PARAM, RESP, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ugc/aweme/c2page/common/flow/C2FeedAbsFlow<TPARAM;TRESP;TK;>;TPARAM;Lkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/c2page/common/flow/C2FeedAbsFlow$request$response$1;>;)V */
    public C2FeedAbsFlow$request$response$1(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c2FeedAbsFlow;
        this.$requestParams = interfaceC551120Lch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2FeedAbsFlow$request$response$1(this.this$0, this.$requestParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RESP> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.Pl1(this.$requestParams);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
