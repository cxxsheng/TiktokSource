package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.AbstractC425740Gfx;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1", f = "AwemeDraftPreviewHolder.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC425740Gfx>, Object> {
    public int label;
    public final /* synthetic */ AwemeDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1(AwemeDraftPreviewHolder awemeDraftPreviewHolder, Continuation<? super AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1> continuation) {
        super(2, continuation);
        this.this$0 = awemeDraftPreviewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeDraftPreviewHolder$bindVideoThumbnail$1$cover$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC425740Gfx> continuation) {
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
            BriefAwemeDraft mData = this.this$0.a;
            Intrinsics.checkNotNullExpressionValue(mData, "mData");
            this.label = 1;
            obj = DraftCoverExtKt.LIZ((AwemeDraft) mData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
