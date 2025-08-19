package com.ss.android.ugc.aweme.xray.frame;

import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.File;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes32.dex */
public final class FrameExtractJob {
    public static final FrameExtractJob LIZ = new FrameExtractJob();

    public static Object LIZ(MediaExtractResult mediaExtractResult) {
        if (mediaExtractResult == null) {
            return Boxing.boxBoolean(false);
        }
        if (mediaExtractResult.getExtractImages().isEmpty()) {
            return Boxing.boxBoolean(false);
        }
        Iterator<String> it = mediaExtractResult.getExtractImages().iterator();
        while (it.hasNext()) {
            if (!new File(it.next()).exists()) {
                ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "Tarot返回的抽帧文件不存在");
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$readTarotResult$1
            if (r0 == 0) goto L67
            r5 = r8
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$readTarotResult$1 r5 = (com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$readTarotResult$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L67
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L40
            if (r0 == r1) goto L3a
            if (r0 != r2) goto L6f
            java.lang.Object r0 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L27:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r1 = r4.booleanValue()
            if (r1 == 0) goto L6d
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$FeatureAnalysis r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.FeatureAnalysis.INSTANCE
            java.lang.String r1 = "extract frame from 【Tarot】Success"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L3a:
            java.lang.Object r0 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L54
        L40:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0yur r0 = new X.0yur
            r0.<init>(r7)
            r5.L$0 = r6
            r5.label = r1
            java.lang.Object r4 = r0.LIZ(r5)
            if (r4 != r3) goto L53
            return r3
        L53:
            r0 = r6
        L54:
            com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r4 = (com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult) r4
            r5.L$0 = r4
            r5.label = r2
            r0.getClass()
            java.lang.Object r1 = LIZ(r4)
            if (r1 != r3) goto L64
            return r3
        L64:
            r0 = r4
            r4 = r1
            goto L27
        L67:
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$readTarotResult$1 r5 = new com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$readTarotResult$1
            r5.<init>(r6, r8)
            goto L12
        L6d:
            r0 = 0
            return r0
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.FrameExtractJob.LIZLLL(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r16, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult> r17) {
        /*
            r15 = this;
            r3 = r17
            r10 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$extract$1
            r9 = r15
            if (r0 == 0) goto La3
            r8 = r3
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$extract$1 r8 = (com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$extract$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r8.label = r2
        L17:
            java.lang.Object r11 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 2
            r5 = 1
            java.lang.String r4 = "xray_frame_extract"
            if (r0 == 0) goto L56
            if (r0 == r5) goto L48
            if (r0 != r6) goto Laa
            long r0 = r8.J$0
            java.lang.Object r10 = r8.L$1
            com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r10 = (com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams) r10
            java.lang.Object r5 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r11)
        L34:
            com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r11 = (com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult) r11
            long r12 = java.lang.System.currentTimeMillis()
            long r12 = r12 - r0
            r5.getClass()
            kotlin.jvm.internal.ALambdaS45S0200100_37 r9 = new kotlin.jvm.internal.ALambdaS45S0200100_37
            r14 = 7
            r9.<init>(r10, r11, r12, r14)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r4, r9)
            return r11
        L48:
            long r2 = r8.J$0
            java.lang.Object r10 = r8.L$1
            com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r10 = (com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams) r10
            java.lang.Object r5 = r8.L$0
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob r5 = (com.ss.android.ugc.aweme.xray.frame.FrameExtractJob) r5
            kotlin.ResultKt.throwOnFailure(r11)
            goto L77
        L56:
            kotlin.ResultKt.throwOnFailure(r11)
            long r2 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 595(0x253, float:8.34E-43)
            r1.<init>(r10, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r4, r1)
            r8.L$0 = r9
            r8.L$1 = r10
            r8.J$0 = r2
            r8.label = r5
            java.lang.Object r11 = r9.LIZIZ(r10, r8)
            if (r11 != r7) goto L76
            return r7
        L76:
            r5 = r9
        L77:
            com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r11 = (com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult) r11
            long r0 = java.lang.System.currentTimeMillis()
            long r12 = r0 - r2
            r5.getClass()
            kotlin.jvm.internal.ALambdaS45S0200100_37 r9 = new kotlin.jvm.internal.ALambdaS45S0200100_37
            r14 = 6
            r10 = r10
            r11 = r11
            r9.<init>(r10, r11, r12, r14)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r4, r9)
            boolean r2 = r10.getShouldUpload()
            if (r2 != 0) goto L94
            return r11
        L94:
            r8.L$0 = r5
            r8.L$1 = r10
            r8.J$0 = r0
            r8.label = r6
            java.lang.Object r11 = r5.LJ(r11, r10, r8)
            if (r11 != r7) goto L34
            return r7
        La3:
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$extract$1 r8 = new com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$extract$1
            r8.<init>(r9, r3)
            goto L17
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.FrameExtractJob.LIZJ(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r14, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult> r15) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.FrameExtractJob.LIZIZ(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r10, com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r11, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$uploadFrames$1
            if (r0 == 0) goto L57
            r8 = r12
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$uploadFrames$1 r8 = (com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$uploadFrames$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r3 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L5e
            java.lang.Object r10 = r8.L$0
            com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r10 = (com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult) r10
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L5d
            java.util.ArrayList<com.ss.android.ugc.aweme.frame_extract.model.MediaInfo> r1 = r10.medias
            java.util.ArrayList<java.lang.String> r0 = r10.extractImages
            com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r0 = r10.copy(r1, r0, r3)
            return r0
        L37:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask r3 = new com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask
            r3.<init>()
            java.util.ArrayList r4 = r10.getExtractImages()
            kotlin.jvm.internal.ALambdaS974S0100000_37 r7 = new kotlin.jvm.internal.ALambdaS974S0100000_37
            r0 = 43
            r7.<init>(r11, r0)
            r8.L$0 = r10
            r8.label = r1
            r5 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r3 = r3.LIZLLL(r4, r5, r7, r8)
            if (r3 != r2) goto L26
            return r2
        L57:
            com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$uploadFrames$1 r8 = new com.ss.android.ugc.aweme.xray.frame.FrameExtractJob$uploadFrames$1
            r8.<init>(r9, r12)
            goto L12
        L5d:
            return r10
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.FrameExtractJob.LJ(com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult, com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
