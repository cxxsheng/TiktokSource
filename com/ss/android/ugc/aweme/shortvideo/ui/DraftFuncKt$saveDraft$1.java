package com.ss.android.ugc.aweme.shortvideo.ui;

import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1", f = "DraftFunc.kt", i = {0}, l = {21}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class DraftFuncKt$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ boolean $notify;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onBeforeSave;
    public final /* synthetic */ Function1<Throwable, Unit> $onFail;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
    public final /* synthetic */ DraftVisibility $visibility;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftFuncKt$saveDraft$1(VideoPublishEditModel videoPublishEditModel, DraftVisibility draftVisibility, DraftSaveFrom draftSaveFrom, boolean z, Function1<? super AwemeDraft, Unit> function1, Function1<? super AwemeDraft, Unit> function12, Function1<? super Throwable, Unit> function13, Continuation<? super DraftFuncKt$saveDraft$1> continuation) {
        super(2, continuation);
        this.$model = videoPublishEditModel;
        this.$visibility = draftVisibility;
        this.$draftSaveFrom = draftSaveFrom;
        this.$notify = z;
        this.$onBeforeSave = function1;
        this.$onSuccess = function12;
        this.$onFail = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftFuncKt$saveDraft$1 draftFuncKt$saveDraft$1 = new DraftFuncKt$saveDraft$1(this.$model, this.$visibility, this.$draftSaveFrom, this.$notify, this.$onBeforeSave, this.$onSuccess, this.$onFail, continuation);
        draftFuncKt$saveDraft$1.L$0 = obj;
        return draftFuncKt$saveDraft$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r19
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r11 = r18
            int r0 = r11.label
            r9 = 1
            if (r0 == 0) goto L53
            if (r0 != r9) goto Lb2
            java.lang.Object r5 = r11.L$2
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r8 = r11.L$1
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r1 = r1.m1875unboximpl()
        L24:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            r14 = 0
            if (r0 == 0) goto L3c
            r0 = r1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            kotlinx.coroutines.android.HandlerDispatcher r13 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$4$1 r15 = new com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$4$1
            r15.<init>(r8, r0, r14)
            r16 = 2
            r17 = r14
            kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
        L3c:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L50
            kotlinx.coroutines.android.HandlerDispatcher r13 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$5$1 r15 = new com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$5$1
            r15.<init>(r5, r0, r14)
            r16 = 2
            r17 = r14
            kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
        L50:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r7 = r11.$model
            com.ss.android.ugc.aweme.draft.base.DraftVisibility r0 = r11.$visibility
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r6 = r11.$draftSaveFrom
            boolean r4 = r11.$notify
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r3 = r11.$onBeforeSave
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r8 = r11.$onSuccess
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r5 = r11.$onFail
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r2 = X.C0GGK.LIZIZ
            if (r0 == 0) goto La6
            int[] r1 = X.C415970GCq.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r9) goto L9a
            r0 = 2
            if (r1 != r0) goto La6
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 23
            r1.<init>(r4, r3, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.invisibleSave(r6, r1)
        L8b:
            r11.L$0 = r12
            r11.L$1 = r8
            r11.L$2 = r5
            r11.label = r9
            java.lang.Object r1 = r2.mo960saveDraft0E7RQCE(r7, r0, r11)
            if (r1 != r10) goto L24
            return r10
        L9a:
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 22
            r1.<init>(r4, r3, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r6, r1)
            goto L8b
        La6:
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 24
            r1.<init>(r4, r3, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.save(r6, r1)
            goto L8b
        Lb2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
