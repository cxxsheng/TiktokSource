package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper;

/* loaded from: classes44.dex */
public final class GenerateCoverDiagnoseWithHelper {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r7, kotlin.coroutines.Continuation<? super X.C01OF> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$deleteCoverOptimization$1
            if (r0 == 0) goto L20
            r5 = r9
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$deleteCoverOptimization$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$deleteCoverOptimization$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L32
            if (r0 != r3) goto L2a
            goto L26
        L20:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$deleteCoverOptimization$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$deleteCoverOptimization$1
            r5.<init>(r6, r9)
            goto L12
        L26:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L4a
            return r1
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion r2 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.LIZ     // Catch: java.lang.Exception -> L4a
            X.01Or r1 = new X.01Or     // Catch: java.lang.Exception -> L4a
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)     // Catch: java.lang.Exception -> L4a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L4a
            r5.label = r3     // Catch: java.lang.Exception -> L4a
            java.lang.Object r1 = r2.LIZ(r1, r5)     // Catch: java.lang.Exception -> L4a
            if (r1 != r4) goto L49
            return r4
        L49:
            return r1
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.dia1.h.gen4"
            java.lang.String r0 = "delcovopt4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper.LIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r6, kotlin.coroutines.Continuation<? super X.C617950O5m> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1
            if (r0 == 0) goto L20
            r4 = r8
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1 r4 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L26
            goto L40
        L20:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1 r4 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseOptimization$1
            r4.<init>(r5, r8)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion r1 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.LIZ     // Catch: java.lang.Exception -> L52
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)     // Catch: java.lang.Exception -> L52
            r4.label = r2     // Catch: java.lang.Exception -> L52
            java.lang.Object r1 = r1.LIZIZ(r0, r4)     // Catch: java.lang.Exception -> L52
            if (r1 != r3) goto L43
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L52
        L43:
            X.0O5m r1 = (X.C617950O5m) r1     // Catch: java.lang.Exception -> L52
            java.lang.Integer r0 = r1.LJIIIIZZ()     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L5e
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L52
            if (r0 != 0) goto L5e
            return r1
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.dia1.h.gen4"
            java.lang.String r0 = "pol1ser1covdiaopt4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper.LIZIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.CoverQualityParams r6, kotlin.coroutines.Continuation<? super X.C617950O5m> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseQuality$1
            if (r0 == 0) goto L20
            r4 = r7
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseQuality$1 r4 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseQuality$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L26
            goto L3c
        L20:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseQuality$1 r4 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$pollServerCoverDiagnoseQuality$1
            r4.<init>(r5, r7)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.LIZ     // Catch: java.lang.Exception -> L4e
            r4.label = r1     // Catch: java.lang.Exception -> L4e
            java.lang.Object r3 = r0.LIZJ(r6, r4)     // Catch: java.lang.Exception -> L4e
            if (r3 != r2) goto L3f
            return r2
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L4e
        L3f:
            X.0O5m r3 = (X.C617950O5m) r3     // Catch: java.lang.Exception -> L4e
            java.lang.Integer r0 = r3.LJIIIIZZ()     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L5a
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L4e
            if (r0 != 0) goto L5a
            return r3
        L4e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.dia1.h.gen4"
            java.lang.String r0 = "pol1ser1covdiaqua"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper.LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.CoverQualityParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(long r9, java.lang.String r11, long r12, long r14, kotlin.coroutines.Continuation<? super X.C372401Pz> r16) {
        /*
            r8 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1
            if (r0 == 0) goto L22
            r7 = r3
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1 r7 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L22
            int r2 = r2 - r1
            r7.label = r2
        L14:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L34
            if (r0 != r5) goto L2c
            goto L28
        L22:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1 r7 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper$updateCoverOptimize$1
            r7.<init>(r8, r3)
            goto L14
        L28:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L54
            return r1
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion r4 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.LIZ     // Catch: java.lang.Exception -> L54
            X.0L8S r3 = new X.0L8S     // Catch: java.lang.Exception -> L54
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)     // Catch: java.lang.Exception -> L54
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r12)     // Catch: java.lang.Exception -> L54
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r14)     // Catch: java.lang.Exception -> L54
            r3.<init>(r2, r11, r1, r0)     // Catch: java.lang.Exception -> L54
            r7.label = r5     // Catch: java.lang.Exception -> L54
            java.lang.Object r1 = r4.LIZLLL(r3, r7)     // Catch: java.lang.Exception -> L54
            if (r1 != r6) goto L53
            return r6
        L53:
            return r1
        L54:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.dia1.h.gen4"
            java.lang.String r0 = "ucovopt3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper.LIZLLL(long, java.lang.String, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
