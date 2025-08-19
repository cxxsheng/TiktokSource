package com.ss.android.ugc.aweme.editpageprepublish;

import X.C0S1H;
import X.C2268221DjV;
import X.C428310Gk6;
import X.C545560LLb;
import X.C749690TMe;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1", f = "EditPagePrePublishController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle$inlined;
    public final /* synthetic */ Activity $context$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ VideoPublishEditModel $mModel$inlined;
    public final /* synthetic */ C0S1H $veEditor$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, Bundle bundle, VideoPublishEditModel videoPublishEditModel, Activity activity, C0S1H c0s1h) {
        super(2, continuation);
        this.$it = obj;
        this.$bundle$inlined = bundle;
        this.$mModel$inlined = videoPublishEditModel;
        this.$context$inlined = activity;
        this.$veEditor$inlined = c0s1h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$bundle$inlined, this.$mModel$inlined, this.$context$inlined, this.$veEditor$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.$it;
            C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft success");
            PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(this.$bundle$inlined);
            VideoPublishEditModel videoPublishEditModelLIZLLL = PublishExtKt.LIZLLL(awemeDraft, this.$mModel$inlined, "VideoEditFragment");
            if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.$mModel$inlined, false)) {
                videoPublishEditModelLIZLLL = C428310Gk6.LIZ(videoPublishEditModelLIZLLL);
                C2268221DjV.LIZ().LJIIZILJ().LJJJJI(this.$context$inlined, videoPublishEditModelLIZLLL);
            }
            publishModelLIZIZ.setEditModel(videoPublishEditModelLIZLLL);
            publishModelLIZIZ.setDraft(awemeDraft);
            publishModelLIZIZ.setEditPrePublish(true);
            if (!this.$context$inlined.isFinishing()) {
                EditPagePrePublishController.LJIIJJI(this.$veEditor$inlined, publishModelLIZIZ);
            } else {
                EditPagePrePublishController.LJII("edit_page_finish");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
