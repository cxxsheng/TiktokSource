package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc;

import X.C2274291DtI;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$onStreamProgress$1", f = "StreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class StreamVCOriginalAudioLogicComponent$onStreamProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public int label;
    public final /* synthetic */ StreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamVCOriginalAudioLogicComponent$onStreamProgress$1(StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent, Effect effect, Continuation<? super StreamVCOriginalAudioLogicComponent$onStreamProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = streamVCOriginalAudioLogicComponent;
        this.$effect = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamVCOriginalAudioLogicComponent$onStreamProgress$1(this.this$0, this.$effect, continuation);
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
            if ((C2274291DtI.LJ(this.this$0) instanceof FragmentActivity) && !C2274291DtI.LJ(this.this$0).isDestroyed()) {
                StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = this.this$0;
                Activity activityLJ = C2274291DtI.LJ(streamVCOriginalAudioLogicComponent);
                Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                streamVCOriginalAudioLogicComponent.s0((FragmentActivity) activityLJ, this.$effect);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
