package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1(InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$closeLoadingDialog$1(this.this$0, continuation);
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
            InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog = this.this$0.g;
            if (infiniStreamVCDismissLoadingDialog != null) {
                infiniStreamVCDismissLoadingDialog.dismiss();
            }
            this.this$0.g = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
