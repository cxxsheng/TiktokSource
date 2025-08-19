package com.ss.android.ugc.aweme.editpageprepublish;

import X.C0S1H;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1", f = "EditPagePrePublishController.kt", i = {1}, l = {244, 853}, m = "invokeSuspend", n = {"$this$onComplete$iv"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ Activity $context;
    public final /* synthetic */ VideoPublishEditModel $mModel;
    public final /* synthetic */ C0S1H $veEditor;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1(VideoPublishEditModel videoPublishEditModel, Bundle bundle, Activity activity, C0S1H c0s1h, Continuation<? super EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1> continuation) {
        super(2, continuation);
        this.$mModel = videoPublishEditModel;
        this.$bundle = bundle;
        this.$context = activity;
        this.$veEditor = c0s1h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1(this.$mModel, this.$bundle, this.$context, this.$veEditor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r3 = 2
            r7 = 1
            if (r0 == 0) goto L28
            if (r0 == r7) goto L4c
            if (r0 != r3) goto L78
            java.lang.Object r5 = r11.L$0
            kotlin.ResultKt.throwOnFailure(r12)
        L13:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r5)
            if (r0 == 0) goto L25
            X.0LLb r1 = X.C545560LLb.LIZJ
            java.lang.String r0 = "tryStartPrePublish save draft failed"
            r1.LJIIJ(r0)
            java.lang.String r0 = "can_save_draft_to_publish"
            com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController.LJII(r0)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r6 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r5 = r11.$mModel
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r4 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PRE_PUBLISH
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 155(0x9b, float:2.17E-43)
            r1.<init>(r5, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.save(r4, r1)
            r11.label = r7
            java.lang.Object r5 = r6.mo960saveDraft0E7RQCE(r5, r0, r11)
            if (r5 != r2) goto L55
            return r2
        L4c:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r5 = r12.m1875unboximpl()
        L55:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
            android.os.Bundle r7 = r11.$bundle
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8 = r11.$mModel
            android.app.Activity r9 = r11.$context
            X.0S1H r10 = r11.$veEditor
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 != 0) goto L13
            if (r5 == 0) goto L13
            com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1 r4 = new com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1$invokeSuspend$$inlined$onComplete$1
            r6 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.L$0 = r5
            r11.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r11)
            if (r0 != r2) goto L13
            return r2
        L78:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController$realTryStartEditPagePrePublish$realStartPrePublish$saveDraftPrePublish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
