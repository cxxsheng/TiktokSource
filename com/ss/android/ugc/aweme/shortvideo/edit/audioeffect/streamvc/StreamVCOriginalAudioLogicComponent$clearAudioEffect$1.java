package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc;

import X.C0SFB;
import X.C722600SFz;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent$clearAudioEffect$1", f = "StreamVCOriginalAudioLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StreamVCOriginalAudioLogicComponent$clearAudioEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ StreamVCOriginalAudioLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamVCOriginalAudioLogicComponent$clearAudioEffect$1(StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent, Continuation<? super StreamVCOriginalAudioLogicComponent$clearAudioEffect$1> continuation) {
        super(2, continuation);
        this.this$0 = streamVCOriginalAudioLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamVCOriginalAudioLogicComponent$clearAudioEffect$1(this.this$0, continuation);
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
            StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = this.this$0;
            streamVCOriginalAudioLogicComponent.f = null;
            if (streamVCOriginalAudioLogicComponent.Yb(null)) {
                ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(C722600SFz.LIZ, null, 1, null)).cancel();
            }
            this.this$0.u0();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
