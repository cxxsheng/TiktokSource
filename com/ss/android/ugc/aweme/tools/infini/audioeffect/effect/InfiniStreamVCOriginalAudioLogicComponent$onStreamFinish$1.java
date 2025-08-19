package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SJ8;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ Function2<Effect, C0SJ8, Unit> $onDownloadSuccess;
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1(Function2<? super Effect, ? super C0SJ8, Unit> function2, Effect effect, InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1> continuation) {
        super(2, continuation);
        this.$onDownloadSuccess = function2;
        this.$effectInList = effect;
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$onStreamFinish$1(this.$onDownloadSuccess, this.$effectInList, this.this$0, continuation);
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
            this.$onDownloadSuccess.invoke(this.$effectInList, this.this$0);
            this.this$0.x0();
            this.this$0.t0(true);
            this.this$0.j.LIZ.LIZ(11, "origin");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
