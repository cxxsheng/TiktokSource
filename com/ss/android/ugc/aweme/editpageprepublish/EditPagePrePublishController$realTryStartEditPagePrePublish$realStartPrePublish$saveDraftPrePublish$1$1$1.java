package com.ss.android.ugc.aweme.editpageprepublish;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1", f = "EditPagePrePublishController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoPublishEditModel $mModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1(VideoPublishEditModel videoPublishEditModel, Continuation<? super EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1> continuation) {
        super(2, continuation);
        this.$mModel = videoPublishEditModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1 editPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1 = new EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1(this.$mModel, continuation);
        editPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1.L$0 = obj;
        return editPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$1$1;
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
            PublishExtKt.LJIIIZ((AwemeDraft) this.L$0, this.$mModel);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
