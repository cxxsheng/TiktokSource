package com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1", f = "InfiniBasePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniBasePublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1(InfiniBasePublishEntrance infiniBasePublishEntrance, Continuation<? super InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniBasePublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1 infiniBasePublishEntrance$saveDraftBeforePublish$1$1$1 = new InfiniBasePublishEntrance$saveDraftBeforePublish$1$1$1(this.this$0, continuation);
        infiniBasePublishEntrance$saveDraftBeforePublish$1$1$1.L$0 = obj;
        return infiniBasePublishEntrance$saveDraftBeforePublish$1$1$1;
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
            InfiniBasePublishEntrance infiniBasePublishEntrance = this.this$0;
            infiniBasePublishEntrance.getClass();
            Intrinsics.checkNotNullParameter(awemeDraft, "<set-?>");
            infiniBasePublishEntrance.LIZJ = awemeDraft;
            awemeDraft.LLLLLLZ(1);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
