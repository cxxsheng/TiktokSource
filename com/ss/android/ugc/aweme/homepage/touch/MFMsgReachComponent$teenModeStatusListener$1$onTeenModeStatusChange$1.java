package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MFMsgReachComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1(MFMsgReachComponent mFMsgReachComponent, Continuation<? super MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1> continuation) {
        super(2, continuation);
        this.this$0 = mFMsgReachComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFMsgReachComponent$teenModeStatusListener$1$onTeenModeStatusChange$1(this.this$0, continuation);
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
            this.this$0.c.LIZ(AFLambdaS426S0000000_13.get$arr$(22));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
