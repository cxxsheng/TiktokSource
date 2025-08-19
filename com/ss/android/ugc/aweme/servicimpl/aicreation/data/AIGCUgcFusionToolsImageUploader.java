package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsImageUploader {
    public static final AIGCUgcFusionToolsImageUploader LIZ = new AIGCUgcFusionToolsImageUploader();
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Deferred<List<String>>> LIZJ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:31:0x007f, B:32:0x0082, B:34:0x008d, B:35:0x0092, B:40:0x00a6, B:24:0x0055, B:25:0x0058, B:36:0x0095, B:37:0x0099, B:39:0x00a1, B:17:0x0039, B:19:0x0042, B:21:0x004a, B:28:0x005d), top: B:47:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1 A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:31:0x007f, B:32:0x0082, B:34:0x008d, B:35:0x0092, B:40:0x00a6, B:24:0x0055, B:25:0x0058, B:36:0x0095, B:37:0x0099, B:39:0x00a1, B:17:0x0039, B:19:0x0042, B:21:0x004a, B:28:0x005d), top: B:47:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r13, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$1
            if (r0 == 0) goto L25
            r4 = r14
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L36
            if (r0 == r2) goto L33
            if (r0 != r3) goto L2b
            java.lang.Object r13 = r4.L$0
            goto L7f
        L25:
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$1
            r4.<init>(r12, r14)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            java.lang.Object r13 = r4.L$0
            goto L55
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Deferred<java.util.List<java.lang.String>>> r1 = com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader.LIZJ     // Catch: java.lang.Throwable -> Laa
            boolean r0 = r1.containsKey(r13)     // Catch: java.lang.Throwable -> Laa
            r7 = 0
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r1.get(r13)     // Catch: java.lang.Throwable -> Laa
            kotlinx.coroutines.Deferred r0 = (kotlinx.coroutines.Deferred) r0     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto L5a
            r4.L$0 = r13     // Catch: java.lang.Throwable -> Laa
            r4.label = r2     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r7 = r0.await(r4)     // Catch: java.lang.Throwable -> Laa
            if (r7 != r5) goto L58
            return r5
        L55:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> Laa
        L58:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> Laa
        L5a:
            if (r7 != 0) goto L99
            goto L95
        L5d:
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> Laa
            kotlinx.coroutines.CoroutineScope r6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)     // Catch: java.lang.Throwable -> Laa
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$2$deferred$1 r9 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$2$deferred$1     // Catch: java.lang.Throwable -> Laa
            r9.<init>(r13, r7)     // Catch: java.lang.Throwable -> Laa
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Laa
            r1.put(r13, r0)     // Catch: java.lang.Throwable -> Laa
            r4.L$0 = r13     // Catch: java.lang.Throwable -> Laa
            r4.label = r3     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r7 = r0.await(r4)     // Catch: java.lang.Throwable -> Laa
            if (r7 != r5) goto L82
            return r5
        L7f:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> Laa
        L82:
            r0 = r7
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Laa
            if (r1 == 0) goto L92
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader.LIZIZ     // Catch: java.lang.Throwable -> Laa
            r0.put(r13, r1)     // Catch: java.lang.Throwable -> Laa
        L92:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> Laa
            goto La6
        L95:
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> Laa
        L99:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r7)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Laa
            if (r1 == 0) goto La6
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader.LIZIZ     // Catch: java.lang.Throwable -> Laa
            r0.put(r13, r1)     // Catch: java.lang.Throwable -> Laa
        La6:
            kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> Laa
            goto Lbd
        Laa:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ser1.aic.dat.AIGCUgcFusionToolsImageUploader"
            java.lang.String r0 = "up"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r7)
        Lbd:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 == 0) goto Lc8
            return r1
        Lc8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
