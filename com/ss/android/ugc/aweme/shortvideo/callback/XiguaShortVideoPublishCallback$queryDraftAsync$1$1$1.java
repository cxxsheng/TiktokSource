package com.ss.android.ugc.aweme.shortvideo.callback;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1", f = "XiguaShortVideoPublishCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $awemeDraft;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1(Ref.ObjectRef<AwemeDraft> objectRef, Continuation<? super XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1> continuation) {
        super(2, continuation);
        this.$awemeDraft = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1 xiguaShortVideoPublishCallback$queryDraftAsync$1$1$1 = new XiguaShortVideoPublishCallback$queryDraftAsync$1$1$1(this.$awemeDraft, continuation);
        xiguaShortVideoPublishCallback$queryDraftAsync$1$1$1.L$0 = obj;
        return xiguaShortVideoPublishCallback$queryDraftAsync$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r1 = (AwemeDraft) this.L$0;
            r1.LLLLLLZ(41);
            this.$awemeDraft.element = r1;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
