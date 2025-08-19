package com.ss.android.ugc.gamora.editor.cutvideo;

import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$updateAllVideoSceneTime$2$1$dispatchEvent$1", f = "AdvancedEditApiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedEditComponent$updateAllVideoSceneTime$2$1$dispatchEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AdvancedEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedEditComponent$updateAllVideoSceneTime$2$1$dispatchEvent$1(AdvancedEditComponent advancedEditComponent, Continuation<? super AdvancedEditComponent$updateAllVideoSceneTime$2$1$dispatchEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedEditComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedEditComponent$updateAllVideoSceneTime$2$1$dispatchEvent$1(this.this$0, continuation);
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
            this.this$0.o.LJFF(Boxing.boxBoolean(true));
            this.this$0.T0().voiceVolume = 0.0f;
            this.this$0.N0(false);
            AdvancedEditComponent advancedEditComponent = this.this$0;
            if (advancedEditComponent.T0().hasAudioEffect()) {
                VEApiComponentProxy.a.LLZLLLL();
                advancedEditComponent.T0().veAudioEffectParam = null;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
