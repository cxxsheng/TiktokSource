package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.AbstractC425740Gfx;
import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1", f = "AIGCCoverOverLayManager.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1(AwemeDraft awemeDraft, Continuation<? super AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1(this.$draft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
            AwemeDraft awemeDraft = this.$draft;
            this.label = 1;
            obj = DraftCoverExtKt.LIZ(awemeDraft, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return ((AbstractC425740Gfx) obj).LIZ;
    }
}
