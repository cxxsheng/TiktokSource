package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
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

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$doSwitchOutputDevice$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$doSwitchOutputDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1814050xCK $device;
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$doSwitchOutputDevice$1(XrOutputOperator xrOutputOperator, AbstractC1814050xCK abstractC1814050xCK, Continuation<? super XrOutputOperator$doSwitchOutputDevice$1> continuation) {
        super(2, continuation);
        this.this$0 = xrOutputOperator;
        this.$device = abstractC1814050xCK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrOutputOperator$doSwitchOutputDevice$1(this.this$0, this.$device, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioRoute audioRouteLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            XrOutputOperator xrOutputOperator = this.this$0;
            AbstractC1814050xCK abstractC1814050xCK = this.$device;
            xrOutputOperator.getClass();
            AudioRoute audioRouteLJIILJJIL = XrOutputOperator.LJIILJJIL(abstractC1814050xCK);
            C0P0B c0p0bLJIIIIZZ = this.this$0.LJIIIIZZ();
            if (c0p0bLJIIIIZZ != null) {
                audioRouteLIZIZ = c0p0bLJIIIIZZ.LIZIZ();
            } else {
                audioRouteLIZIZ = null;
            }
            if (audioRouteLJIILJJIL == audioRouteLIZIZ) {
                this.this$0.i.setValue(XrOutputOperator.LJIILJJIL(this.$device));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
