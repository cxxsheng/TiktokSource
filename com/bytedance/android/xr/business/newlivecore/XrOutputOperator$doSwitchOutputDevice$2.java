package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import X.C0P0B;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.AudioRoute;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$doSwitchOutputDevice$2", f = "XrOutputOperator.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$doSwitchOutputDevice$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1814050xCK $device;
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$doSwitchOutputDevice$2(XrOutputOperator xrOutputOperator, AbstractC1814050xCK abstractC1814050xCK, Continuation<? super XrOutputOperator$doSwitchOutputDevice$2> continuation) {
        super(2, continuation);
        this.this$0 = xrOutputOperator;
        this.$device = abstractC1814050xCK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrOutputOperator$doSwitchOutputDevice$2(this.this$0, this.$device, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioRoute audioRouteLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0P0B c0p0bLJIIIIZZ = this.this$0.LJIIIIZZ();
        if (c0p0bLJIIIIZZ != null) {
            audioRouteLIZIZ = c0p0bLJIIIIZZ.LIZIZ();
        } else {
            audioRouteLIZIZ = null;
        }
        XrOutputOperator xrOutputOperator = this.this$0;
        AbstractC1814050xCK abstractC1814050xCK = this.$device;
        xrOutputOperator.getClass();
        if (audioRouteLIZIZ != XrOutputOperator.LJIILJJIL(abstractC1814050xCK)) {
            C0P0B c0p0bLJIIIIZZ2 = this.this$0.LJIIIIZZ();
            if (c0p0bLJIIIIZZ2 != null) {
                XrOutputOperator xrOutputOperator2 = this.this$0;
                AbstractC1814050xCK abstractC1814050xCK2 = this.$device;
                xrOutputOperator2.getClass();
                Boxing.boxInt(c0p0bLJIIIIZZ2.LIZLLL(XrOutputOperator.LJIILJJIL(abstractC1814050xCK2), false));
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchOutputDevice: check switch failed try again ");
            sb.append(this.$device);
            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        } else {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchOutputDevice: check switch success ");
            sb2.append(this.$device);
            xrRtcLogger2.LJI("XrOutputOperator", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
