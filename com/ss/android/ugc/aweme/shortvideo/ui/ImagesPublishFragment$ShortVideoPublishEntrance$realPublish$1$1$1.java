package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0TTS;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1", f = "ImagesPublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0TTS $prePublishRecord;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImagesPublishFragment.ShortVideoPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1(C0TTS c0tts, ImagesPublishFragment.ShortVideoPublishEntrance shortVideoPublishEntrance, Continuation<? super ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1> continuation) {
        super(2, continuation);
        this.$prePublishRecord = c0tts;
        this.this$0 = shortVideoPublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1 imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1 = new ImagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1(this.$prePublishRecord, this.this$0, continuation);
        imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1.L$0 = obj;
        return imagesPublishFragment$ShortVideoPublishEntrance$realPublish$1$1$1;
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
            awemeDraft.LLLLLLZ(1);
            this.$prePublishRecord.LIZIZ.setDraft(awemeDraft);
            this.this$0.setDraft(awemeDraft);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
