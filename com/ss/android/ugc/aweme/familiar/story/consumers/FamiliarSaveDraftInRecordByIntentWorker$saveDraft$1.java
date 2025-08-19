package com.ss.android.ugc.aweme.familiar.story.consumers;

import X.C720630S8k;
import android.app.Activity;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1", f = "FamiliarSaveDraftInRecordByIntentWorker.kt", i = {1, 2}, l = {74, 161, 167}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ ShareContext $openSdkShareContext;
    public Object L$0;
    public int label;
    public final /* synthetic */ C720630S8k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, VideoPublishEditModel videoPublishEditModel, ShareContext shareContext, Activity activity, C720630S8k c720630S8k, Continuation<? super FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$draftSaveFrom = draftSaveFrom;
        this.$model = videoPublishEditModel;
        this.$openSdkShareContext = shareContext;
        this.$activity = activity;
        this.this$0 = c720630S8k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1(this.$draft, this.$draftSaveFrom, this.$model, this.$openSdkShareContext, this.$activity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r8 = 0
            r4 = 3
            r2 = 2
            r7 = 1
            if (r0 == 0) goto L18
            if (r0 == r7) goto L3d
            if (r0 == r2) goto L6a
            if (r0 != r4) goto L89
            kotlin.ResultKt.throwOnFailure(r15)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r15)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r6 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = r14.$draft
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r14.$draftSaveFrom
            r0 = 127(0x7f, float:1.78E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
            r14.label = r7
            java.lang.Object r7 = r6.mo961updateDraft0E7RQCE(r5, r0, r14)
            if (r7 != r3) goto L46
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.Result r15 = (kotlin.Result) r15
            java.lang.Object r7 = r15.m1875unboximpl()
        L46:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r9 = r14.$model
            com.ss.android.ugc.aweme.common.ShareContext r10 = r14.$openSdkShareContext
            android.app.Activity r11 = r14.$activity
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r12 = r14.$draft
            X.0S8k r13 = r14.this$0
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 != 0) goto L6f
            if (r7 == 0) goto L6f
            com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1 r6 = new com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r14.L$0 = r7
            r14.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r6, r14)
            if (r0 != r3) goto L6f
            return r3
        L6a:
            java.lang.Object r7 = r14.L$0
            kotlin.ResultKt.throwOnFailure(r15)
        L6f:
            kotlinx.coroutines.android.HandlerDispatcher r5 = X.C0MDU.LIZ
            android.app.Activity r2 = r14.$activity
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r7)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r8, r2)
            r14.L$0 = r7
            r14.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r5, r0, r14)
            if (r0 != r3) goto L15
            return r3
        L89:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
