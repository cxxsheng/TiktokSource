package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C426320Ggt;
import X.C750150TNy;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FastImportSaveHandler extends SimpleDraftSaveHandler {
    @Override // X.AbstractC427230GiM, X.InterfaceC426440Gh5
    public final void LIZ(C426320Ggt<VideoPublishEditModel> params) {
        C750150TNy c750150TNyLJJJJI;
        EditPreviewInfo editPreviewInfoLLFFF;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (c750150TNyLJJJJI = awemeDraft.LJJJJI()) != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI.LLFFF()) != null) {
            AwemeDraft awemeDraft2 = params.LIZIZ;
            Intrinsics.checkNotNull(awemeDraft2);
            awemeDraft2.LLLLLLLLLL(editPreviewInfoLLFFF.getVideoList());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C0TW1> LJI(X.C426320Ggt<com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel> r24) {
        /*
            r23 = this;
            java.lang.String r0 = "params"
            r1 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r1.LIZIZ
            if (r0 == 0) goto Le3
            X.0TNy r0 = r0.LJJJJI()
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r0.LLFFF()
            if (r0 == 0) goto Le3
            java.util.List r0 = r0.getVideoList()
            java.util.Iterator r16 = r0.iterator()
            r7 = 0
            r2 = 0
        L26:
            boolean r0 = r16.hasNext()
            if (r0 == 0) goto Le3
            java.lang.Object r9 = r16.next()
            int r15 = r2 + 1
            if (r2 >= 0) goto L37
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L37:
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r9 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r9
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo r3 = r9.getVideoCutInfo()
            if (r3 == 0) goto Lc6
            long r0 = r3.getStart()
            int r4 = (int) r0
            long r0 = r3.getEnd()
            int r3 = (int) r0
            r10 = 2
            int[] r6 = new int[r10]
            r6[r7] = r4
            r0 = 1
            r6[r0] = r3
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r0 = r9.getVideoFileInfo()
            long r13 = r0.getDuration()
            int r0 = r3 - r4
            long r0 = (long) r0
            long r13 = r13 - r0
            r11 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            r5 = 0
            if (r0 <= 0) goto Ldd
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r9.getVideoPath()
            r1.<init>(r0)
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "migrate"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r7, r10, r5)
            if (r0 != 0) goto Ldd
            java.lang.String r0 = r9.getVideoPath()
            boolean r0 = X.C1893500zGT.LIZJ(r0)
            if (r0 != 0) goto Ldd
            com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.FastImportSaveHandler$getDraftSaveCommand$1$1$1$1 r5 = new com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.FastImportSaveHandler$getDraftSaveCommand$1$1$1$1
            r5.<init>()
        L8d:
            java.lang.String r4 = r9.getVideoPath()
            java.lang.String r0 = r9.getVideoPath()
            boolean r0 = X.C1893500zGT.LIZJ(r0)
            java.lang.String r3 = ".mp4"
            if (r0 == 0) goto Lc9
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r9.getVideoPath()
            r1.<init>(r0)
            java.lang.String r2 = r1.getName()
        Laa:
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r1 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.IMPORT
            kotlin.jvm.internal.ALambdaS49S1300000_17 r0 = new kotlin.jvm.internal.ALambdaS49S1300000_17
            r22 = 2
            r18 = r23
            r20 = r3
            r21 = r6
            r17 = r0
            r19 = r9
            r17.<init>(r18, r19, r20, r21, r22)
            X.0TWT r0 = X.C0TWK.LIZJ(r4, r2, r1, r0)
            r0.LIZ = r5
            r8.add(r0)
        Lc6:
            r2 = r15
            goto L26
        Lc9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fast_import_"
            r1.append(r0)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto Laa
        Ldd:
            java.lang.String r0 = "import copy: full video data"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
            goto L8d
        Le3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.FastImportSaveHandler.LJI(X.0Ggt):java.util.List");
    }
}
