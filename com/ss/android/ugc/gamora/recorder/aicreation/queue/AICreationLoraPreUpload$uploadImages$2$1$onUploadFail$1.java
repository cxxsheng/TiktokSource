package com.ss.android.ugc.gamora.recorder.aicreation.queue;

import X.C1776250wDM;
import X.C1G59;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload$uploadImages$2$1$onUploadFail$1", f = "AICreationLoraPreUpload.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraPreUpload$uploadImages$2$1$onUploadFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;

    public AICreationLoraPreUpload$uploadImages$2$1$onUploadFail$1(Continuation<? super AICreationLoraPreUpload$uploadImages$2$1$onUploadFail$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraPreUpload$uploadImages$2$1$onUploadFail$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = AICreationLoraPreUpload.LIZ;
            this.L$0 = obj2;
            this.label = 1;
            obj = AICreationLoraPreUploadKt.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        obj2.getClass();
        AICreationLoraPreUpload.LJ = (UploadAIGCConfig) obj;
        C1G59.LJII(C1776250wDM.LIZIZ, "ai_creation_async", "lora queue preupload failed auth retry");
        return Unit.INSTANCE;
    }
}
