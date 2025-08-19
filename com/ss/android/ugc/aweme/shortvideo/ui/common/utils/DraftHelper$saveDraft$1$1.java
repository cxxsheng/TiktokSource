package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1", f = "DraftHelper.kt", i = {1, 2}, l = {BuildConfig.VERSION_CODE, 578, 584}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class DraftHelper$saveDraft$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftAndPublishApi.SaveDraftFrom $from;
    public final /* synthetic */ CreationData $it;
    public final /* synthetic */ Function2<AwemeDraft, String, Unit> $onFailed;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $preSaveProcessor;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftHelper$saveDraft$1$1(CreationData creationData, DraftAndPublishApi.SaveDraftFrom saveDraftFrom, Function1<? super AwemeDraft, Unit> function1, Function1<? super AwemeDraft, Unit> function12, Function2<? super AwemeDraft, ? super String, Unit> function2, Continuation<? super DraftHelper$saveDraft$1$1> continuation) {
        super(2, continuation);
        this.$it = creationData;
        this.$from = saveDraftFrom;
        this.$preSaveProcessor = function1;
        this.$onSuccess = function12;
        this.$onFailed = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftHelper$saveDraft$1$1(this.$it, this.$from, this.$preSaveProcessor, this.$onSuccess, this.$onFailed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r7 = 3
            r8 = 2
            r10 = 1
            r5 = 0
            if (r0 == 0) goto L18
            if (r0 == r10) goto L42
            if (r0 == r8) goto L67
            if (r0 != r7) goto L86
            kotlin.ResultKt.throwOnFailure(r12)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r9 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4 = r11.$it
            com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi$SaveDraftFrom r0 = r11.$from
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r3 = r0.toDraftSaveFrom()
            kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r1 = r11.$preSaveProcessor
            r0 = 572(0x23c, float:8.02E-43)
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r3, r2)
            r11.label = r10
            java.lang.Object r4 = r9.mo960saveDraft0E7RQCE(r4, r0, r11)
            if (r4 != r6) goto L4b
            return r6
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r4 = r12.m1875unboximpl()
        L4b:
            kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDO.LIZ
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r1 = r11.$onSuccess
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 != 0) goto L6c
            if (r4 == 0) goto L6c
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1$invokeSuspend$$inlined$onComplete$1
            r0.<init>(r4, r5, r1)
            r11.L$0 = r4
            r11.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r0, r11)
            if (r0 != r6) goto L6c
            return r6
        L67:
            java.lang.Object r4 = r11.L$0
            kotlin.ResultKt.throwOnFailure(r12)
        L6c:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String, kotlin.Unit> r2 = r11.$onFailed
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r1 == 0) goto L15
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r5, r2)
            r11.L$0 = r4
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r11)
            if (r0 != r6) goto L15
            return r6
        L86:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.DraftHelper$saveDraft$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
