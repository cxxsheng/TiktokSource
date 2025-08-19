package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0TIW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$saveDraftPrePublish$1$1$1", f = "ImagesPublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImagesPublishFragment$saveDraftPrePublish$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImagesPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishFragment$saveDraftPrePublish$1$1$1(ImagesPublishFragment imagesPublishFragment, Continuation<? super ImagesPublishFragment$saveDraftPrePublish$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesPublishFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImagesPublishFragment$saveDraftPrePublish$1$1$1 imagesPublishFragment$saveDraftPrePublish$1$1$1 = new ImagesPublishFragment$saveDraftPrePublish$1$1$1(this.this$0, continuation);
        imagesPublishFragment$saveDraftPrePublish$1$1$1.L$0 = obj;
        return imagesPublishFragment$saveDraftPrePublish$1$1$1;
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
            C0TIW c0tiw = C0TIW.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveDraftPrePublish create draft success for prePublish, creationId:");
            sb.append(awemeDraft.LJJIII());
            sb.append(", stage:");
            sb.append(awemeDraft.LJLJLLL());
            c0tiw.LJIIJ(StringBuilderCache.release(sb));
            PublishExtKt.LJIIIZ(awemeDraft, this.this$0.BV());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveDraftPrePublish updateDraftPublishStageIfNeeded, creationId:");
            sb2.append(awemeDraft.LJJIII());
            sb2.append(", stage:");
            sb2.append(awemeDraft.LJLJLLL());
            c0tiw.LJIIJ(StringBuilderCache.release(sb2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
