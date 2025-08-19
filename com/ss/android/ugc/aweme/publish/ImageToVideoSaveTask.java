package com.ss.android.ugc.aweme.publish;

import X.C526560KeB;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageToVideoSaveTask extends AbsSaveTask {
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final void LJIILL() {
        String str;
        if (LJIIL() == 3) {
            str = "both";
        } else if (LJIIL() == 2) {
            str = "cloud";
        } else {
            str = "local";
        }
        C526560KeB.LIZLLL(68, 1, "slideshow", str, "video_edit_page");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageToVideoSaveTask(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098 A[LOOP:0: B:18:0x0092->B:20:0x0098, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f4 A[PHI: r13
      0x01f4: PHI (r13v4 java.lang.Object) = (r13v0 java.lang.Object), (r13v6 java.lang.Object) binds: [B:76:0x01f1, B:74:0x01ee] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.ss.android.ugc.aweme.publish.AbsSaveTask, com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.ss.android.ugc.aweme.publish.AbsSaveTask] */
    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r25, kotlin.coroutines.Continuation<? super java.lang.String> r26) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask.LJIIZILJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJLI(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r9, java.lang.Boolean r10, kotlin.coroutines.Continuation<? super java.lang.String> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$doImageBeatVideoSynthetic$1
            if (r0 == 0) goto La7
            r4 = r11
            com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$doImageBeatVideoSynthetic$1 r4 = (com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$doImageBeatVideoSynthetic$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La7
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 0
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 != r5) goto Lb6
            java.lang.Object r9 = r4.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r9 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            java.lang.String r1 = r9.getLocalTempPath()
            if (r1 == 0) goto Lae
            int r0 = r1.length()
            if (r0 == 0) goto Lae
            return r1
        L34:
            kotlin.ResultKt.throwOnFailure(r2)
            X.C747830TFa.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r7 = r9.getEditPermissionModel()
            java.lang.String r0 = "getEditPermissionModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            X.1FTD r2 = new X.1FTD
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag r1 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag.OLD_IMAGE_TO_VIDEO_SAVE_LOCAL
            X.0T5o r0 = X.C0TDB.LJIILIIL(r9)
            java.lang.String r0 = r0.LIZ
            r6 = 0
            r2.<init>(r1, r0, r6)
            X.C0TDB.LJIIL(r2, r7)
            com.ss.ugc.aweme.creative.PublishModel r0 = r9.getPublishModel()
            com.ss.ugc.aweme.creative.UploadSaveModel r2 = r0.getSaveModel()
            if (r2 == 0) goto L67
            if (r10 == 0) goto L90
            boolean r0 = r10.booleanValue()
        L64:
            r2.setWaterMark(r0)
        L67:
            com.ss.ugc.aweme.creative.SaveLocalModel r0 = r9.getSaveLocalModel()
            java.lang.Long r0 = r0.getStartDownloadTime()
            if (r0 != 0) goto L80
            com.ss.ugc.aweme.creative.SaveLocalModel r2 = r9.getSaveLocalModel()
            X.0KOm r0 = r8.f11930m
            long r0 = r0.LIZIZ
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r2.setStartDownloadTime(r0)
        L80:
            com.ss.android.ugc.aweme.shortvideo.images.ImagesEditBeatSaveLocalEntrance r0 = new com.ss.android.ugc.aweme.shortvideo.images.ImagesEditBeatSaveLocalEntrance
            r0.<init>(r9)
            r4.L$0 = r9
            r4.label = r5
            java.lang.Object r0 = r0.LIZ(r4)
            if (r0 != r3) goto L27
            return r3
        L90:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.selfWaterMarkSettingExperimentIsEnabled()
            if (r0 == 0) goto L9d
            boolean r0 = r1.isWaterMarkChecked(r6)
            goto L64
        L9d:
            boolean r0 = X.C503140JhV.LIZ()
            if (r0 != 0) goto La5
            r0 = 1
            goto L64
        La5:
            r0 = 0
            goto L64
        La7:
            com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$doImageBeatVideoSynthetic$1 r4 = new com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$doImageBeatVideoSynthetic$1
            r4.<init>(r8, r11)
            goto L12
        Lae:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Video synthetic returns null"
            r1.<init>(r0)
            throw r1
        Lb6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask.LJIJJLI(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
