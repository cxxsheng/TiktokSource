package com.ss.android.ugc.aweme.tools.infini.livephoto;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$onCreate$4$1$1", f = "InfiniAILivePhotoComponent.kt", i = {}, l = {413}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent$onCreate$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniAILivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAILivePhotoComponent$onCreate$4$1$1(InfiniAILivePhotoComponent infiniAILivePhotoComponent, Continuation<? super InfiniAILivePhotoComponent$onCreate$4$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAILivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAILivePhotoComponent$onCreate$4$1$1(this.this$0, continuation);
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
            CreationReviewerExtKt.e0(this.this$0.getCreationData(), AFLambdaS362S0000000_9.get$arr$(548));
            AigcInfoModel aigcInfoModelLJJIII = CreationReviewerExtKt.LJJIII(this.this$0.getCreationData());
            if (aigcInfoModelLJJIII != null) {
                aigcInfoModelLJJIII.setAigcAsyncTemplateInfo(this.this$0.E);
            }
            InfiniAILivePhotoComponent infiniAILivePhotoComponent = this.this$0;
            this.label = 1;
            if (infiniAILivePhotoComponent.s0(true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
