package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SJ8;
import X.C1901000zSZ;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ Function1<Effect, Unit> $onDownLoadFailed;
    public final /* synthetic */ Function2<Effect, C0SJ8, Unit> $onDownloadSuccess;
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3(InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Effect effect, Function2<? super Effect, ? super C0SJ8, Unit> function2, Function1<? super Effect, Unit> function1, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3> continuation) {
        super(2, continuation);
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
        this.$effectInList = effect;
        this.$onDownloadSuccess = function2;
        this.$onDownLoadFailed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$3(this.this$0, this.$effectInList, this.$onDownloadSuccess, this.$onDownLoadFailed, continuation);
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
            this.this$0.j.getClass();
            C1901000zSZ.LIZ("retry_time", 1);
            this.this$0.p++;
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.z0(this.$effectInList, this.$onDownLoadFailed, this.$onDownloadSuccess);
        return Unit.INSTANCE;
    }
}
