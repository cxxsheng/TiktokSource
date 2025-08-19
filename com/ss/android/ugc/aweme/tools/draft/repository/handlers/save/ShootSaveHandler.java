package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;

/* loaded from: classes11.dex */
public final class ShootSaveHandler extends SimpleDraftSaveHandler {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C0TW1> LJI(X.C426320Ggt<com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r9.LIZIZ
            r7 = 0
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r1 = r0.LJIJJ()
            r0 = 1
            if (r1 == 0) goto L4c
        L16:
            r6 = 0
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r9.LIZIZ
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r4 = r0.LJIJJ()
            if (r4 == 0) goto L62
            java.util.List r1 = r4.getSourceInfo()
            if (r1 == 0) goto L4e
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L38:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment r0 = (com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment) r0
            java.lang.String r0 = r0.getSourcePath()
            r3.add(r0)
            goto L38
        L4c:
            r0 = 0
            goto L16
        L4e:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L52:
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r2 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.SHOOT
            kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            r0 = 271(0x10f, float:3.8E-43)
            r1.<init>(r4, r0)
            X.0TWU r0 = X.C0TWK.LIZLLL(r3, r6, r2, r7, r1)
            r5.add(r0)
        L62:
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r9.LIZIZ
            if (r0 == 0) goto L86
            com.ss.ugc.aweme.AwemeDraftModel r0 = r0.LJJIJ()
            if (r0 == 0) goto L86
            com.ss.ugc.aweme.creative.LivePhotoDraftModel r4 = r0.getLivePhotoDraftModel()
            if (r4 == 0) goto L86
            java.lang.String r3 = r4.getVideoSource()
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r2 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.SHOOT
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 426(0x1aa, float:5.97E-43)
            r1.<init>(r4, r0)
            X.0TWT r0 = X.C0TWK.LIZJ(r3, r6, r2, r1)
            r5.add(r0)
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.ShootSaveHandler.LJI(X.0Ggt):java.util.List");
    }
}
