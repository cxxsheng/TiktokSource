package com.ss.android.ugc.aweme.miniapp;

import com.ss.android.ugc.aweme.services.external.miniapp.IExternalMiniAppService;

/* loaded from: classes38.dex */
public final class ExternalMiniAppServiceImpl implements IExternalMiniAppService {
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.services.external.miniapp.IExternalMiniAppService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult getPublishResult(com.ss.android.ugc.aweme.shortvideo.publish.EndResult r14, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r15) {
        /*
            r13 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            int r0 = r15.getPrePublishType()
            r10 = 0
            if (r0 == 0) goto L12
            return r10
        L12:
            boolean r0 = r14 instanceof X.C502410JgK
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ResultType r5 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ResultType.Success
        L18:
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = r15.getEditModel()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            java.lang.String r3 = ""
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            java.lang.String r8 = r1.getStickers()
            if (r8 != 0) goto L2b
        L2a:
            r8 = r3
        L2b:
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r15.getEditModel()
            com.ss.ugc.aweme.commerce.CommerceModel r0 = r0.getCommerceModel()
            if (r0 == 0) goto L49
            com.ss.ugc.aweme.commerce.Anchor r2 = r0.getAnchor()
            if (r2 == 0) goto L4a
            java.lang.String r0 = r2.getContent()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4a
            r7 = 1
        L46:
            if (r7 == 0) goto L9a
            goto L65
        L49:
            r2 = r10
        L4a:
            r7 = 0
            goto L46
        L4c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r1
            java.lang.String r8 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJJLL(r1)
            goto L2b
        L57:
            boolean r0 = r14 instanceof X.C520050KKy
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ResultType r5 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ResultType.Failed
            goto L18
        L5e:
            boolean r0 = r14 instanceof X.C519560KJb
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ResultType r5 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ResultType.Cancel
            goto L18
        L65:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7d
            if (r2 == 0) goto L70
            java.lang.String r0 = r2.getContent()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L70
            r3 = r0
        L70:
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "appId"
            java.lang.String r9 = r1.optString(r0)     // Catch: java.lang.Throwable -> L7d
            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> L7d
            goto L90
        L7d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.m.ext33"
            java.lang.String r0 = "gpubres"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r9)
        L90:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
            if (r0 == 0) goto L97
            r9 = r10
        L97:
            java.lang.String r9 = (java.lang.String) r9
            goto L9b
        L9a:
            r9 = r10
        L9b:
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult r3 = new com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult
            java.lang.String r4 = r15.getCreationId()
            java.lang.String r6 = r14.toString()
            boolean r0 = r14 instanceof X.C502410JgK
            if (r0 == 0) goto Laf
            X.0JgK r14 = (X.C502410JgK) r14
            com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r0 = r14.LIZ
            java.lang.String r10 = r0.itemAwemeId
        Laf:
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ContentType$Companion r1 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ContentType.Companion
            int r0 = r15.getPublishType()
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ContentType r11 = r1.parse(r0)
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r15.getEditModel()
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            boolean r0 = r0.isFromShortCutPublish()
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ContentScene r12 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ContentScene.Daily
        Lc9:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r3
        Lcd:
            com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult$ContentScene r12 = com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult.ContentScene.Normal
            goto Lc9
        Ld0:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.ExternalMiniAppServiceImpl.getPublishResult(com.ss.android.ugc.aweme.shortvideo.publish.EndResult, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel):com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult");
    }
}
