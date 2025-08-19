package com.bytedance.bdp.app.miniapp.lynx.env;

/* loaded from: classes26.dex */
public final class BdpAnnieXIniter {
    public static final BdpAnnieXIniter LIZ = new BdpAnnieXIniter();

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(org.json.JSONObject r3, org.json.JSONObject r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L21
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L21
        Ld:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r4.opt(r1)     // Catch: java.lang.Throwable -> L29
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L29
            goto Ld
        L21:
            r0 = 0
            goto L25
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
        L25:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.b.bd.ap.m.ly.env.bdp68"
            java.lang.String r2 = "wra"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3c:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto L61
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "JsonUtils.wrap "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "BdpLynxServiceImpl"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.env.BdpAnnieXIniter.LIZIZ(org.json.JSONObject, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0177 A[Catch: all -> 0x01f8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0023, B:8:0x008e, B:10:0x00a4, B:12:0x00ae, B:13:0x00b8, B:15:0x00c5, B:19:0x00cc, B:22:0x0146, B:23:0x014b, B:25:0x0177, B:26:0x017b, B:28:0x0181, B:29:0x0186, B:31:0x01ac, B:32:0x01b6, B:35:0x01c3, B:36:0x01cd, B:7:0x007a), top: B:44:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0181 A[Catch: all -> 0x01f8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0023, B:8:0x008e, B:10:0x00a4, B:12:0x00ae, B:13:0x00b8, B:15:0x00c5, B:19:0x00cc, B:22:0x0146, B:23:0x014b, B:25:0x0177, B:26:0x017b, B:28:0x0181, B:29:0x0186, B:31:0x01ac, B:32:0x01b6, B:35:0x01c3, B:36:0x01cd, B:7:0x007a), top: B:44:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01ac A[Catch: all -> 0x01f8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0023, B:8:0x008e, B:10:0x00a4, B:12:0x00ae, B:13:0x00b8, B:15:0x00c5, B:19:0x00cc, B:22:0x0146, B:23:0x014b, B:25:0x0177, B:26:0x017b, B:28:0x0181, B:29:0x0186, B:31:0x01ac, B:32:0x01b6, B:35:0x01c3, B:36:0x01cd, B:7:0x007a), top: B:44:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c3 A[Catch: all -> 0x01f8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0023, B:8:0x008e, B:10:0x00a4, B:12:0x00ae, B:13:0x00b8, B:15:0x00c5, B:19:0x00cc, B:22:0x0146, B:23:0x014b, B:25:0x0177, B:26:0x017b, B:28:0x0181, B:29:0x0186, B:31:0x01ac, B:32:0x01b6, B:35:0x01c3, B:36:0x01cd, B:7:0x007a), top: B:44:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(android.app.Application r23, boolean r24, java.util.List<? extends com.lynx.tasm.behavior.Behavior> r25) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.env.BdpAnnieXIniter.LIZ(android.app.Application, boolean, java.util.List):void");
    }
}
