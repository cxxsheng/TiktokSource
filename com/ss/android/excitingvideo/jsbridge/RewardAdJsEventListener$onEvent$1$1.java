package com.ss.android.excitingvideo.jsbridge;

import X.C21432618nR;
import X.C21433118nW;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.excitingvideo.jsbridge.RewardAdJsEventListener$onEvent$1$1", f = "RewardAdJsEventListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class RewardAdJsEventListener$onEvent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C21433118nW $it;
    public int label;
    public final /* synthetic */ RewardAdJsEventListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdJsEventListener$onEvent$1$1(C21433118nW c21433118nW, RewardAdJsEventListener rewardAdJsEventListener, Continuation<? super RewardAdJsEventListener$onEvent$1$1> continuation) {
        super(2, continuation);
        this.$it = c21433118nW;
        this.this$0 = rewardAdJsEventListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardAdJsEventListener$onEvent$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C21432618nR c21432618nR = this.$it.LJIILJJIL;
            if (c21432618nR != null) {
                c21432618nR.LIZ(this.this$0.LIZ);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
