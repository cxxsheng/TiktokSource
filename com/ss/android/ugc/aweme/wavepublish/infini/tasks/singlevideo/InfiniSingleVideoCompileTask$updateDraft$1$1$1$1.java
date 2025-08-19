package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask$updateDraft$1$1$1$1", f = "InfiniSingleVideoCompileTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniSingleVideoCompileTask$updateDraft$1$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $publishPhaseIsAfterSynthesis;
    public final /* synthetic */ String $synthesisProductHash;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSingleVideoCompileTask$updateDraft$1$1$1$1(boolean z, String str, Continuation<? super InfiniSingleVideoCompileTask$updateDraft$1$1$1$1> continuation) {
        super(2, continuation);
        this.$publishPhaseIsAfterSynthesis = z;
        this.$synthesisProductHash = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniSingleVideoCompileTask$updateDraft$1$1$1$1 infiniSingleVideoCompileTask$updateDraft$1$1$1$1 = new InfiniSingleVideoCompileTask$updateDraft$1$1$1$1(this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, continuation);
        infiniSingleVideoCompileTask$updateDraft$1$1$1$1.L$0 = obj;
        return infiniSingleVideoCompileTask$updateDraft$1$1$1$1;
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
            awemeDraft.LJLJLJ().setPublishPhaseIsAfterSynthesis(this.$publishPhaseIsAfterSynthesis);
            awemeDraft.LJLJLJ().setSynthesisProductHash(this.$synthesisProductHash);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
