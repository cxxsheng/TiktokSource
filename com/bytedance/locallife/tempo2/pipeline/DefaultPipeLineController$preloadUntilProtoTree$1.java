package com.bytedance.locallife.tempo2.pipeline;

import X.AbstractC1869420ydd;
import X.C1869320ydT;
import X.InterfaceC1869760yeB;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$preloadUntilProtoTree$1", f = "DefaultPipeLineController.kt", i = {}, l = {606}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$preloadUntilProtoTree$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TempoEngine $engine;
    public final /* synthetic */ InterfaceC1869760yeB $finalRuntime;
    public final /* synthetic */ C1869320ydT $loadConfig;
    public final /* synthetic */ AbstractC1869420ydd $loadResource;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$preloadUntilProtoTree$1(AbstractC1869420ydd abstractC1869420ydd, InterfaceC1869760yeB interfaceC1869760yeB, C1869320ydT c1869320ydT, TempoEngine tempoEngine, Continuation<? super DefaultPipeLineController$preloadUntilProtoTree$1> continuation) {
        super(2, continuation);
        this.$loadResource = abstractC1869420ydd;
        this.$finalRuntime = interfaceC1869760yeB;
        this.$loadConfig = c1869320ydT;
        this.$engine = tempoEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultPipeLineController$preloadUntilProtoTree$1(this.$loadResource, this.$finalRuntime, this.$loadConfig, this.$engine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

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
            DefaultPipeLineController defaultPipeLineController = DefaultPipeLineController.LIZ;
            AbstractC1869420ydd abstractC1869420ydd = this.$loadResource;
            InterfaceC1869760yeB interfaceC1869760yeB = this.$finalRuntime;
            C1869320ydT c1869320ydT = this.$loadConfig;
            TempoEngine tempoEngine = this.$engine;
            this.label = 1;
            if (defaultPipeLineController.LIZ(abstractC1869420ydd, interfaceC1869760yeB, c1869320ydT, tempoEngine, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
