package com.ss.android.ugc.aweme.shortvideo.publish;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1$1$1$1", f = "PublishExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishExtKt$showOrHideDraftWhenError$1$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VisibleSaveRequest $this_visibleSave;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishExtKt$showOrHideDraftWhenError$1$1$1$1(VisibleSaveRequest visibleSaveRequest, Continuation<? super PublishExtKt$showOrHideDraftWhenError$1$1$1$1> continuation) {
        super(2, continuation);
        this.$this_visibleSave = visibleSaveRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishExtKt$showOrHideDraftWhenError$1$1$1$1 publishExtKt$showOrHideDraftWhenError$1$1$1$1 = new PublishExtKt$showOrHideDraftWhenError$1$1$1$1(this.$this_visibleSave, continuation);
        publishExtKt$showOrHideDraftWhenError$1$1$1$1.L$0 = obj;
        return publishExtKt$showOrHideDraftWhenError$1$1$1$1;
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
            awemeDraft.LLLLLLZ(0);
            awemeDraft.LLLII(this.$this_visibleSave.getSaveFrom().getUniqueCode());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
