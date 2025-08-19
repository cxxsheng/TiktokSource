package com.ss.android.ugc.aweme.checkpoint;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1", f = "CheckPointServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1(CreationData creationData, Continuation<? super CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1 checkPointServiceImpl$saveInfiniCheckPoint$2$1$1$1 = new CheckPointServiceImpl$saveInfiniCheckPoint$2$1$1$1(this.$creationData, continuation);
        checkPointServiceImpl$saveInfiniCheckPoint$2$1$1$1.L$0 = obj;
        return checkPointServiceImpl$saveInfiniCheckPoint$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            awemeDraft.LLLLLLZ(50);
            awemeDraft.LJIIIIZZ("check_point");
            awemeDraft.LLLLLL(this.$creationData.getEditorData().getPackData().get(0).getNleString());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
