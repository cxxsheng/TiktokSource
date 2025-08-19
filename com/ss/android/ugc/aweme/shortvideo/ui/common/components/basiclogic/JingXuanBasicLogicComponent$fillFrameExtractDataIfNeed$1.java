package com.ss.android.ugc.aweme.shortvideo.ui.common.components.basiclogic;

import X.C620802Nn;
import X.C729850SdI;
import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.xray.frame.FrameExtractJob;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.basiclogic.JingXuanBasicLogicComponent$fillFrameExtractDataIfNeed$1", f = "JingXuanBasicLogicComponent.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class JingXuanBasicLogicComponent$fillFrameExtractDataIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FrameExtractParams $params;
    public int label;
    public final /* synthetic */ C729850SdI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JingXuanBasicLogicComponent$fillFrameExtractDataIfNeed$1(FrameExtractParams frameExtractParams, C729850SdI c729850SdI, Continuation<? super JingXuanBasicLogicComponent$fillFrameExtractDataIfNeed$1> continuation) {
        super(2, continuation);
        this.$params = frameExtractParams;
        this.this$0 = c729850SdI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JingXuanBasicLogicComponent$fillFrameExtractDataIfNeed$1(this.$params, this.this$0, continuation);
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
            FrameExtractJob frameExtractJob = FrameExtractJob.LIZ;
            FrameExtractParams frameExtractParams = this.$params;
            this.label = 1;
            obj = frameExtractJob.LIZJ(frameExtractParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C620802Nn.LIZ(new ALambdaS542S0200000_17((MediaExtractResult) obj, this.this$0, 35));
        return Unit.INSTANCE;
    }
}
