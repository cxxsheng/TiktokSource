package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$onRingStart$1", f = "XrOutputOperator.kt", i = {1}, l = {163, 167}, m = "invokeSuspend", n = {"defaultOutputDevice"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class XrOutputOperator$onRingStart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$onRingStart$1(XrOutputOperator xrOutputOperator, Continuation<? super XrOutputOperator$onRingStart$1> continuation) {
        super(2, continuation);
        this.this$0 = xrOutputOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrOutputOperator$onRingStart$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Object obj3 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj3;
                    this.this$0.b.setValue(Boxing.boxBoolean(true));
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRingStart, end: ");
                    sb.append(obj2);
                    xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC1814050xCK abstractC1814050xCK = (AbstractC1814050xCK) CollectionsKt___CollectionsKt.last((List) this.this$0.h.getValue());
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRingStart, begin: ");
        sb2.append(abstractC1814050xCK);
        xrRtcLogger2.LJI("XrOutputOperator", StringBuilderCache.release(sb2));
        this.this$0.LJ(abstractC1814050xCK);
        this.L$0 = abstractC1814050xCK;
        this.label = 2;
        obj2 = abstractC1814050xCK;
        if (DelayKt.delay(1000L, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.b.setValue(Boxing.boxBoolean(true));
        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onRingStart, end: ");
        sb3.append(obj2);
        xrRtcLogger3.LJI("XrOutputOperator", StringBuilderCache.release(sb3));
        return Unit.INSTANCE;
    }
}
