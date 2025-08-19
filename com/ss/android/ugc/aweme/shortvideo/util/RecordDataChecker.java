package com.ss.android.ugc.aweme.shortvideo.util;

/* loaded from: classes9.dex */
public final class RecordDataChecker {
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.asve.wrap.model.IRecordData r13, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r14) {
        /*
            java.lang.String r6 = "checkRecordData"
            java.lang.String r7 = "ve_create_record_data"
            r5 = 0
            if (r13 == 0) goto Lcc
            boolean r0 = r13.checkValidator()
            if (r0 == 0) goto Lcc
            java.util.List r1 = r13.getSegmentList()
            r11 = 500(0x1f4, double:2.47E-321)
            r4 = 0
            r10 = 1
            if (r1 == 0) goto Lc1
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L96
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L96
        L24:
            r0 = 0
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lc1
            java.util.List r0 = r13.getSegmentList()
            if (r0 == 0) goto Lc0
            java.util.Iterator r9 = r0.iterator()
        L35:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r8 = r9.next()
            r3 = r8
            com.ss.android.ugc.asve.wrap.model.IRecordSegmentData r3 = (com.ss.android.ugc.asve.wrap.model.IRecordSegmentData) r3
            java.lang.String r0 = r3.getVideoPath()
            if (r0 == 0) goto L35
            java.lang.String r2 = r3.getVideoPath()
            java.lang.String r1 = "content://"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r1, r5, r0, r4)
            if (r0 != 0) goto L35
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r3.getVideoPath()
            r1.<init>(r0)
            long r1 = r1.length()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L35
            r4 = r8
        L67:
            com.ss.android.ugc.asve.wrap.model.IRecordSegmentData r4 = (com.ss.android.ugc.asve.wrap.model.IRecordSegmentData) r4
            if (r4 == 0) goto Lc0
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r4.getVideoPath()
            r1.<init>(r0)
            long r3 = r1.length()
            com.ss.android.ugc.aweme.shortvideo.util.RecordDataChecker$passCheck$3 r0 = new com.ss.android.ugc.aweme.shortvideo.util.RecordDataChecker$passCheck$3
            r0.<init>()
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r7, r0)
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "record data size too short! size is "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJII(r2, r6, r0)
            return r5
        L96:
            java.util.Iterator r3 = r1.iterator()
        L9a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.asve.wrap.model.IRecordSegmentData r2 = (com.ss.android.ugc.asve.wrap.model.IRecordSegmentData) r2
            java.lang.String r0 = r2.getVideoPath()
            if (r0 == 0) goto L9a
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r2.getVideoPath()
            r1.<init>(r0)
            long r1 = r1.length()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L9a
            r0 = 1
            goto L25
        Lc0:
            return r10
        Lc1:
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 266(0x10a, float:3.73E-43)
            r1.<init>(r13, r14, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r7, r1)
            return r10
        Lcc:
            r0 = 199(0xc7, float:2.79E-43)
            kotlin.jvm.internal.AFLambdaS367S0000000_13 r0 = kotlin.jvm.internal.AFLambdaS367S0000000_13.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS367S0000000_13 r0 = (kotlin.jvm.internal.AFLambdaS367S0000000_13) r0
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r7, r0)
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "record data == null"
            X.C1G59.LJII(r1, r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.RecordDataChecker.LIZ(com.ss.android.ugc.asve.wrap.model.IRecordData, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):boolean");
    }
}
