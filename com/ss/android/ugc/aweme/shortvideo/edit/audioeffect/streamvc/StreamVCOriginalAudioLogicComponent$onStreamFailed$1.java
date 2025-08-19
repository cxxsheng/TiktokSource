package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc;

import X.C0SF5;
import X.C0SF6;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$onStreamFailed$1", f = "StreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StreamVCOriginalAudioLogicComponent$onStreamFailed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effectInList;
    public final /* synthetic */ String $msg;
    public final /* synthetic */ Function1<Effect, Unit> $onDownLoadFailed;
    public final /* synthetic */ int $statusCode;
    public int label;
    public final /* synthetic */ StreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StreamVCOriginalAudioLogicComponent$onStreamFailed$1(StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent, Effect effect, Function1<? super Effect, Unit> function1, int i, String str, Continuation<? super StreamVCOriginalAudioLogicComponent$onStreamFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = streamVCOriginalAudioLogicComponent;
        this.$effectInList = effect;
        this.$onDownLoadFailed = function1;
        this.$statusCode = i;
        this.$msg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamVCOriginalAudioLogicComponent$onStreamFailed$1(this.this$0, this.$effectInList, this.$onDownLoadFailed, this.$statusCode, this.$msg, continuation);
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
            C0SF5.LIZIZ(this.this$0.z0(this.$effectInList));
            this.$onDownLoadFailed.invoke(this.$effectInList);
            this.this$0.x0();
            this.this$0.t0(true);
            StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = this.this$0;
            if (streamVCOriginalAudioLogicComponent.g == null) {
                streamVCOriginalAudioLogicComponent.u0();
            }
            C0SF6 c0sf6 = this.this$0.k;
            String strValueOf = String.valueOf(this.$statusCode);
            c0sf6.getClass();
            C0SF6.LIZ("error_code", strValueOf);
            C0SF6 c0sf62 = this.this$0.k;
            String str = this.$msg;
            c0sf62.getClass();
            C0SF6.LIZ("error_msg", str);
            this.this$0.k.LIZ.LIZ(21, "origin");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
