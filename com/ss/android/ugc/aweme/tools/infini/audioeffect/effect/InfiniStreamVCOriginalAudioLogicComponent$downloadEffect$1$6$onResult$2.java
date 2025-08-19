package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SF5;
import X.C722320SEx;
import X.InterfaceC741680SwN;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2(InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Effect effect, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
        this.$effectInList = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$downloadEffect$1$6$onResult$2(this.this$0, this.$effectInList, continuation);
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
            InterfaceC741680SwN interfaceC741680SwNLIZIZ = this.this$0.b.LIZIZ();
            if (interfaceC741680SwNLIZIZ != null) {
                Effect effect = this.$effectInList;
                InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = this.this$0;
                C0SF5.LIZIZ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ.getEditor(), effect));
                infiniStreamVCOriginalAudioLogicComponent.x0();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
