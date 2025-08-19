package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C05WE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1", f = "DebugComponent.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C05WE $debugTagView$inlined;
    public final /* synthetic */ long $durationInMills;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1(long j, Continuation continuation, C05WE c05we) {
        super(2, continuation);
        this.$durationInMills = j;
        this.$debugTagView$inlined = c05we;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DebugComponent$onViewCreated$2$invoke$$inlined$delayOnLifecycle$default$1(this.$durationInMills, continuation, this.$debugTagView$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            long j = this.$durationInMills;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CallScope callScope = new CallScope();
        C05WE c05we = this.$debugTagView$inlined;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("缓存替换策略：");
        sb.append(PageMonitor.LJ());
        c05we.LIZ(StringBuilderCache.release(sb));
        C05WE c05we2 = this.$debugTagView$inlined;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("是否使用缓存：");
        sb2.append(PageMonitor.LJJII);
        c05we2.LIZ(StringBuilderCache.release(sb2));
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C05WE c05we3 = this.$debugTagView$inlined;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("频道首刷耗时：");
            sb3.append(PageMonitor.LJIILL - PageMonitor.LIZIZ);
            c05we3.LIZ(StringBuilderCache.release(sb3));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return Unit.INSTANCE;
    }
}
