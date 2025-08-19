package com.bytedance.android.xr.business.newlivecore;

import X.C0P0B;
import com.ss.bytertc.engine.data.AudioRoute;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$audioRoute$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$checkAudioRoute$audioRoute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AudioRoute>, Object> {
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$checkAudioRoute$audioRoute$1(XrOutputOperator xrOutputOperator, Continuation<? super XrOutputOperator$checkAudioRoute$audioRoute$1> continuation) {
        super(2, continuation);
        this.this$0 = xrOutputOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrOutputOperator$checkAudioRoute$audioRoute$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AudioRoute> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0P0B c0p0bLJIIIIZZ = this.this$0.LJIIIIZZ();
            if (c0p0bLJIIIIZZ != null) {
                return c0p0bLJIIIIZZ.LIZIZ();
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
