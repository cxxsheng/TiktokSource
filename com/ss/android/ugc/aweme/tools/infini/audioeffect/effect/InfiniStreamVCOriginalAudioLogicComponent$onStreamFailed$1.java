package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C0SF5;
import X.C0SFC;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1", f = "InfiniStreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ String $msg;
    public final /* synthetic */ Function1<Effect, Unit> $onDownLoadFailed;
    public final /* synthetic */ int $statusCode;
    public int label;
    public final /* synthetic */ InfiniStreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1(InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent, Function1<? super Effect, Unit> function1, Effect effect, int i, String str, Continuation<? super InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniStreamVCOriginalAudioLogicComponent;
        this.$onDownLoadFailed = function1;
        this.$effectInList = effect;
        this.$statusCode = i;
        this.$msg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniStreamVCOriginalAudioLogicComponent$onStreamFailed$1(this.this$0, this.$onDownLoadFailed, this.$effectInList, this.$statusCode, this.$msg, continuation);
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
                C0SF5.LIZIZ(C722320SEx.LIZ(interfaceC741680SwNLIZIZ.getEditor(), this.$effectInList));
            }
            this.$onDownLoadFailed.invoke(this.$effectInList);
            this.this$0.x0();
            this.this$0.t0(true);
            InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = this.this$0;
            if (infiniStreamVCOriginalAudioLogicComponent.f == null) {
                infiniStreamVCOriginalAudioLogicComponent.u0();
            }
            C0SFC c0sfc = this.this$0.j;
            String strValueOf = String.valueOf(this.$statusCode);
            c0sfc.getClass();
            C0SFC.LIZ("error_code", strValueOf);
            C0SFC c0sfc2 = this.this$0.j;
            String str = this.$msg;
            c0sfc2.getClass();
            C0SFC.LIZ("error_msg", str);
            this.this$0.j.LIZ.LIZ(21, "origin");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
