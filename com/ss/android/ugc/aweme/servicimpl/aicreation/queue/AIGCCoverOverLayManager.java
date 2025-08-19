package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GIT;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCCoverOverLayManager implements C0GIT {
    public static final AIGCCoverOverLayManager LIZ = new AIGCCoverOverLayManager();

    @Override // X.C0GIT
    public final void LIZIZ(ViewGroup container, AwemeDraft awemeDraft) {
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        AigcLivePhotoInfo aigcLivePhotoInfo;
        AICreationQueueInfo aiCreationQueueInfo;
        Integer numValueOf;
        int iIntValue;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniProjectData infiniProjectData2;
        AigcInfoModel aIGCInfoModel;
        InfiniProjectData infiniProjectData3;
        AigcInfoModel aIGCInfoModel2;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        AICreationEditModel aiCreationEditModel = null;
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData3 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (aIGCInfoModel2 = infiniProjectData3.getAIGCInfoModel()) != null) {
            aigcAsyncTemplateInfo = aIGCInfoModel2.getAigcAsyncTemplateInfo();
        } else {
            aigcAsyncTemplateInfo = null;
        }
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = awemeDraft.LJJLIIIIJ();
        if ((infiniProjectDraftDataLJJLIIIIJ2 instanceof InfiniProjectData) && (infiniProjectData2 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2) != null && (aIGCInfoModel = infiniProjectData2.getAIGCInfoModel()) != null) {
            aigcLivePhotoInfo = aIGCInfoModel.getAigcLivePhotoInfo();
        } else {
            aigcLivePhotoInfo = null;
        }
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ3 = awemeDraft.LJJLIIIIJ();
        if ((infiniProjectDraftDataLJJLIIIIJ3 instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ3) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        }
        if (aigcAsyncTemplateInfo != null) {
            iIntValue = aigcAsyncTemplateInfo.getTaskStatus();
        } else if (aigcLivePhotoInfo != null) {
            iIntValue = aigcLivePhotoInfo.getTaskStatus();
        } else if (aiCreationEditModel == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || (numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus())) == null) {
            return;
        } else {
            iIntValue = numValueOf.intValue();
        }
        if (iIntValue != -1) {
            if (iIntValue == 1) {
                container.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d1de2, container, false));
                return;
            }
            return;
        }
        container.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d1de1, container, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(final java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$downloadCover$1
            if (r0 == 0) goto L65
            r5 = r9
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$downloadCover$1 r5 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$downloadCover$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 != r3) goto L6b
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 == 0) goto L7a
            return r1
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r8 == 0) goto L7a
            if (r7 == 0) goto L7a
            boolean r0 = X.C029N.LIZLLL(r8)
            if (r0 == 0) goto L73
            r5.label = r3
            kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r2.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r8)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            r1.bitmapConfig(r0)
            r1.LJJJJIZL = r3
            X.0GMk r0 = new X.0GMk
            r0.<init>()
            r1.loadBitmap(r0)
            java.lang.Object r1 = r2.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L62
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L62:
            if (r1 != r4) goto L22
            return r4
        L65:
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$downloadCover$1 r5 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$downloadCover$1
            r5.<init>(r6, r9)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L73:
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r8)
            if (r0 == 0) goto L7a
            return r8
        L7a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager.LIZJ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(android.content.Context r16, com.ss.android.ugc.aweme.draft.model.AwemeDraft r17, kotlin.coroutines.Continuation<? super java.lang.String> r18) {
        /*
            r15 = this;
            r4 = r18
            r7 = r16
            r3 = r17
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1
            if (r0 == 0) goto L55
            r6 = r4
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1 r6 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r6.label = r2
        L18:
            java.lang.Object r1 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L3c
            if (r0 != r2) goto La9
            java.lang.Object r3 = r6.L$1
            com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft r3 = (com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft) r3
            java.lang.Object r7 = r6.L$0
            android.content.Context r7 = (android.content.Context) r7
            kotlin.ResultKt.throwOnFailure(r1)
        L31:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto La8
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r1)
            if (r0 == 0) goto La8
            goto L5b
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$draftCover$1
            r0.<init>(r3, r5)
            r6.L$0 = r7
            r6.L$1 = r3
            r6.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r4) goto L31
            return r4
        L55:
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1 r6 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1
            r6.<init>(r15, r4)
            goto L18
        L5b:
            android.graphics.Bitmap r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r1)     // Catch: java.lang.Throwable -> L95
            int r2 = r10.getWidth()     // Catch: java.lang.Throwable -> L95
            int r1 = r10.getHeight()     // Catch: java.lang.Throwable -> L95
            android.graphics.Bitmap$Config r0 = r10.getConfig()     // Catch: java.lang.Throwable -> L95
            android.graphics.Bitmap r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r8 = r3.LIZIZ()     // Catch: java.lang.Throwable -> L95
            java.lang.String r9 = "failed_notice"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Throwable -> L95
            r12 = 0
            r13 = 1
            X.0GTE r14 = new X.0GTE     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "#80000000"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> L95
            r0 = 14
            r14.<init>(r1, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = X.C0GTB.LIZJ(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L95
            return r0
        L95:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ser1.aic.qu.AIGCCoverOverLayManager"
            java.lang.String r2 = "getNoticeCoverForFailedTask"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La8:
            return r5
        La9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    @Override // X.C0GIT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$saveInProgressNoticeCover$1
            if (r0 == 0) goto L8c
            r6 = r11
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$saveInProgressNoticeCover$1 r6 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$saveInProgressNoticeCover$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8c
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L49
            if (r0 != r4) goto L92
            java.lang.Object r3 = r6.L$1
            com.ss.ugc.aweme.creative.AigcLoraCoverImgModel r3 = (com.ss.ugc.aweme.creative.AigcLoraCoverImgModel) r3
            java.lang.Object r8 = r6.L$0
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r8 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            java.lang.String r1 = (java.lang.String) r1
            r3.setAigcResultImg(r1)
            if (r1 == 0) goto L46
            int r0 = r1.length()
            if (r0 == 0) goto L46
            com.ss.ugc.aweme.AwemeDraftModel r0 = r8.LJJIJ()
            if (r0 == 0) goto L46
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublish()
            if (r0 == 0) goto L46
            r0.setCoverImagePath(r1)
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.LJLJLJ()
            com.ss.ugc.aweme.creative.CoverImgModel r0 = r0.getCoverImgModel()
            if (r0 == 0) goto L73
            com.ss.ugc.aweme.creative.AigcLoraCoverImgModel r3 = r0.getAigcLoraCoverImgModel()
            if (r3 == 0) goto L73
        L5c:
            r3.setNoticeCover(r9)
            r3.setOriginCover(r10)
            java.lang.String r0 = r8.LJJIII()
            r6.L$0 = r8
            r6.L$1 = r3
            r6.label = r4
            java.lang.Object r1 = r7.LIZJ(r0, r10, r6)
            if (r1 != r5) goto L2a
            return r5
        L73:
            com.ss.ugc.aweme.creative.AigcLoraCoverImgModel r3 = new com.ss.ugc.aweme.creative.AigcLoraCoverImgModel
            r2 = 0
            r3.<init>(r2, r2, r2)
            if (r0 != 0) goto L88
            com.ss.ugc.aweme.creative.PublishModel r1 = r8.LJLJLJ()
            com.ss.ugc.aweme.creative.CoverImgModel r0 = new com.ss.ugc.aweme.creative.CoverImgModel
            r0.<init>(r2, r3, r2, r2)
            r1.setCoverImgModel(r0)
            goto L5c
        L88:
            r0.setAigcLoraCoverImgModel(r3)
            goto L5c
        L8c:
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$saveInProgressNoticeCover$1 r6 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager$saveInProgressNoticeCover$1
            r6.<init>(r7, r11)
            goto L12
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
