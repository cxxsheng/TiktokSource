package com.ss.android.ugc.aweme.shortvideo.edit.draft;

import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1", f = "DraftBizKt.kt", i = {1, 2}, l = {MotionEventCompat.AXIS_BRAKE, 54, 60}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$1", "L$0"})
/* loaded from: classes2.dex */
public final class DraftBizKtKt$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ boolean $notify;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onBeforeSave;
    public final /* synthetic */ Function1<Throwable, Unit> $onFail;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
    public final /* synthetic */ DraftVisibility $visibility;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBizKtKt$saveDraft$1(VideoPublishEditModel videoPublishEditModel, DraftVisibility draftVisibility, DraftSaveFrom draftSaveFrom, boolean z, Function1<? super AwemeDraft, Unit> function1, Function1<? super AwemeDraft, Unit> function12, Function1<? super Throwable, Unit> function13, Continuation<? super DraftBizKtKt$saveDraft$1> continuation) {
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
        return new DraftBizKtKt$saveDraft$1(this.$model, this.$visibility, this.$draftSaveFrom, this.$notify, this.$onBeforeSave, this.$onSuccess, this.$onFail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r7 = 3
            r8 = 2
            r12 = 1
            r5 = 0
            if (r0 == 0) goto L18
            if (r0 == r12) goto L70
            if (r0 == r8) goto L9d
            if (r0 != r7) goto Lc0
            kotlin.ResultKt.throwOnFailure(r15)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r15)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r13 = r14.$model
            com.ss.android.ugc.aweme.draft.base.DraftVisibility r0 = r14.$visibility
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r11 = r14.$draftSaveFrom
            boolean r10 = r14.$notify
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r9 = r14.$onBeforeSave
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r2 = r14.$onSuccess
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r4 = r14.$onFail
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r3 = X.C0GGK.LIZIZ
            if (r0 == 0) goto L64
            int[] r1 = X.C415960GCp.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r12) goto L58
            if (r0 != r8) goto L64
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 19
            r1.<init>(r10, r9, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.invisibleSave(r11, r1)
        L4b:
            r14.L$0 = r2
            r14.L$1 = r4
            r14.label = r12
            java.lang.Object r3 = r3.mo960saveDraft0E7RQCE(r13, r0, r14)
            if (r3 != r6) goto L81
            return r6
        L58:
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 18
            r1.<init>(r10, r9, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r11, r1)
            goto L4b
        L64:
            kotlin.jvm.internal.ALambdaS80S0110000_9 r1 = new kotlin.jvm.internal.ALambdaS80S0110000_9
            r0 = 20
            r1.<init>(r10, r9, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.save(r11, r1)
            goto L4b
        L70:
            java.lang.Object r4 = r14.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r2 = r14.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.Result r15 = (kotlin.Result) r15
            java.lang.Object r3 = r15.m1875unboximpl()
        L81:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto La6
            if (r3 == 0) goto La6
            com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$invokeSuspend$lambda$2$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$invokeSuspend$lambda$2$$inlined$onComplete$1
            r0.<init>(r3, r5, r2)
            r14.L$0 = r4
            r14.L$1 = r3
            r14.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r14)
            if (r0 != r6) goto La6
            return r6
        L9d:
            java.lang.Object r3 = r14.L$1
            java.lang.Object r4 = r14.L$0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            kotlin.ResultKt.throwOnFailure(r15)
        La6:
            kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDO.LIZ
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$invokeSuspend$lambda$2$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$invokeSuspend$lambda$2$$inlined$onError$1
            r0.<init>(r1, r5, r4)
            r14.L$0 = r3
            r14.L$1 = r5
            r14.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r0, r14)
            if (r0 != r6) goto L15
            return r6
        Lc0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
