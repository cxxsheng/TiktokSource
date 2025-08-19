package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService;

/* loaded from: classes2.dex */
public final class DraftSaveService implements IDraftSaveService {
    public static final DraftSaveService LIZ = new DraftSaveService();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService
    /* renamed from: saveDraft-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext> java.lang.Object mo960saveDraft0E7RQCE(T r6, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$1
            if (r0 == 0) goto L39
            r4 = r8
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$1 r4 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L39
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L3f
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = X.C0SA3.LIZ(r6)
            r4.label = r1
            java.lang.Object r0 = r5.LIZ(r7, r6, r0, r4)
            if (r0 != r2) goto L28
            return r2
        L39:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$1 r4 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$1
            r4.<init>(r5, r8)
            goto L12
        L3f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService.mo960saveDraft0E7RQCE(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService
    /* renamed from: updateDraft-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo961updateDraft0E7RQCE(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r8, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$1
            if (r0 == 0) goto L61
            r5 = r9
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$1 r5 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L61
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L67
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.LLJILLL()
            r2 = 0
            if (r0 == 0) goto L4a
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt.LIZJ(r7, r0, r2, r2)
            if (r0 != 0) goto L58
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "convert model exception"
            r1.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L4a:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0T2c r1 = r0.LJIIZILJ()
            java.lang.String r0 = "TAG"
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r1.LJJJI(r7, r2, r0)
        L58:
            r5.label = r3
            java.lang.Object r0 = r6.LIZ(r8, r0, r7, r5)
            if (r0 != r4) goto L28
            return r4
        L61:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$1 r5 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$1
            r5.<init>(r6, r9)
            goto L12
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService.mo961updateDraft0E7RQCE(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.ss.android.ugc.aweme.services.external.draft.model.BaseRequest] */
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService
    /* renamed from: saveCreationDraft-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext> java.lang.Object mo959saveCreationDraft0E7RQCE(T r12, com.ss.android.ugc.aweme.services.external.draft.model.CreationSaveRequest r13, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft>> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveCreationDraft$1
            if (r0 == 0) goto L94
            r4 = r14
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveCreationDraft$1 r4 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveCreationDraft$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L94
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L76
            if (r0 != r1) goto L9b
            java.lang.Object r5 = r4.L$2
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r5
            java.lang.Object r13 = r4.L$1
            com.ss.android.ugc.aweme.services.external.draft.model.BaseRequest r13 = (com.ss.android.ugc.aweme.services.external.draft.model.BaseRequest) r13
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L2c:
            r0.getClass()
            com.ss.android.ugc.aweme.tools.draft.database.core.DraftSaveComponent r1 = com.ss.android.ugc.aweme.tools.draft.database.core.DraftSaveComponent.LJFF
            com.ss.android.ugc.aweme.draft.base.DraftVisibility r0 = com.ss.android.ugc.aweme.draft.base.DraftVisibility.INVISIBLE
            boolean r0 = r1.saveDraft(r5, r0)
            if (r0 == 0) goto L67
            kotlin.Result.m1866constructorimpl(r5)
            r1 = r5
        L3d:
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode r6 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode.SAVE
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = r13.getSaveFrom()
            int r0 = r0.getUniqueCode()
            java.lang.String r7 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent$NodeStatus r8 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent.NodeStatus.SUCCESS
        L53:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L62
            java.lang.String r9 = r0.getMessage()
        L5d:
            r10 = 0
            X.C426860Ghl.LIZIZ(r5, r6, r7, r8, r9, r10)
            return r1
        L62:
            r9 = 0
            goto L5d
        L64:
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent$NodeStatus r8 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent.NodeStatus.ERROR
            goto L53
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "save creation failed"
            r1.<init>(r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r1)
            goto L3d
        L76:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = X.C0SA3.LIZ(r12)
            kotlin.jvm.functions.Function2 r0 = r13.getOnPreSave()
            if (r0 == 0) goto L92
            r4.L$0 = r11
            r4.L$1 = r13
            r4.L$2 = r5
            r4.label = r1
            java.lang.Object r0 = r0.invoke(r5, r4)
            if (r0 != r2) goto L92
            return r2
        L92:
            r0 = r11
            goto L2c
        L94:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveCreationDraft$1 r4 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveCreationDraft$1
            r4.<init>(r11, r14)
            goto L12
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService.mo959saveCreationDraft0E7RQCE(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.services.external.draft.model.CreationSaveRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService
    /* renamed from: updateDraft-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo962updateDraft0E7RQCE(java.lang.String r6, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$2
            if (r0 == 0) goto L5a
            r4 = r8
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$2 r4 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$2) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L60
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent r0 = com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent.LJFF
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r0.queryDraft(r6)
            if (r0 != 0) goto L51
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no draft with primary key = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L51:
            r4.label = r1
            java.lang.Object r0 = r5.mo961updateDraft0E7RQCE(r0, r7, r4)
            if (r0 != r2) goto L28
            return r2
        L5a:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$2 r4 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$updateDraft$2
            r4.<init>(r5, r8)
            goto L12
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService.mo962updateDraft0E7RQCE(java.lang.String, com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r7, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r8, com.ss.android.ugc.aweme.draft.model.AwemeDraft r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$2
            if (r0 == 0) goto L41
            r5 = r10
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$2 r5 = (com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$2) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L41
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L47
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.draft.core.DraftScope r0 = com.ss.android.ugc.aweme.draft.core.DraftScope.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = r0.getCoroutineContext()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3 r1 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3
            r0 = 0
            r1.<init>(r7, r8, r9, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L41:
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$2 r5 = new com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$2
            r5.<init>(r6, r10)
            goto L12
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService.LIZ(com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
