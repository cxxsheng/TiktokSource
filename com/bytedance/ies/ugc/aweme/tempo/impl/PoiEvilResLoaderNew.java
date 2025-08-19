package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1528710pm6;
import X.C1528720pm7;
import X.C1528730pm8;
import X.InterfaceC838600WoJ;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.res.ForestConfigSeriveImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes26.dex */
public final class PoiEvilResLoaderNew implements InterfaceC838600WoJ {
    public static final PoiEvilResLoaderNew LIZ = new PoiEvilResLoaderNew();
    public static final C1528720pm7 LIZIZ = new C1528720pm7(((int) Runtime.getRuntime().totalMemory()) / 12);
    public static final String LIZJ = ForestConfigSeriveImpl.LIZJ().LIZ();
    public static final Forest LIZLLL = ForestConfigSeriveImpl.LIZJ().LIZIZ();

    @Override // X.InterfaceC838600WoJ
    public final C1528710pm6 LIZ(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1528730pm8 c1528730pm8LIZLLL = LIZLLL(uri);
        if (c1528730pm8LIZLLL != null && c1528730pm8LIZLLL.LIZ.length() != 0) {
            C1528710pm6 c1528710pm6 = LIZIZ.get(c1528730pm8LIZLLL.LIZ);
            if (c1528710pm6 != null) {
                c1528710pm6.LJIIIIZZ = true;
                c1528710pm6.LIZLLL = "cache";
                LIZJ(c1528730pm8LIZLLL, c1528710pm6);
            }
            return c1528710pm6;
        }
        return null;
    }

    public static C1528730pm8 LIZLLL(String str) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Uri uri = Uri.parse(str);
        if (!Intrinsics.areEqual("aweme", uri.getScheme()) || !Intrinsics.areEqual("tempo", uri.getHost()) || (queryParameter = uri.getQueryParameter("channel")) == null || queryParameter.length() == 0 || (queryParameter2 = uri.getQueryParameter("bundle")) == null || queryParameter2.length() == 0 || (queryParameter3 = uri.getQueryParameter("prefix")) == null || queryParameter3.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append(queryParameter3);
        sb.append('/');
        sb.append(queryParameter);
        sb.append('/');
        sb.append(queryParameter2);
        return new C1528730pm8(StringBuilderCache.release(sb), queryParameter, queryParameter2);
    }

    public static void LIZJ(C1528730pm8 c1528730pm8, C1528710pm6 c1528710pm6) {
        if (System.currentTimeMillis() - c1528710pm6.LJFF <= 60000) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PoiEvilResLoaderNew$checkUpdate$1(c1528730pm8, null), 2, null);
    }

    public static C1528710pm6 LJFF(Response response, String str) {
        byte[] bArrProvideBytes;
        boolean zIsSucceed;
        ErrorInfo errorInfo;
        Long lValueOf;
        String filePath;
        long length;
        ResourceFrom from;
        String strName;
        Map<String, Long> map = null;
        if (response != null) {
            bArrProvideBytes = response.provideBytes();
            zIsSucceed = response.isSucceed();
        } else {
            bArrProvideBytes = null;
            zIsSucceed = false;
        }
        if (response != null) {
            errorInfo = response.getErrorInfo();
        } else {
            errorInfo = null;
        }
        String strValueOf = String.valueOf(errorInfo);
        if (response != null) {
            lValueOf = Long.valueOf(response.getVersion());
        } else {
            lValueOf = null;
        }
        C1528710pm6 c1528710pm6 = new C1528710pm6(strValueOf, zIsSucceed, false, String.valueOf(lValueOf), bArrProvideBytes);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1528710pm6.LIZ = str;
        String str2 = "";
        if (response == null || (filePath = response.getFilePath()) == null) {
            filePath = "";
        }
        c1528710pm6.LIZIZ = filePath;
        byte[] bArr = c1528710pm6.LJI;
        if (bArr != null) {
            length = bArr.length;
        } else {
            length = -1;
        }
        c1528710pm6.LIZJ = length;
        if (response != null && (from = response.getFrom()) != null && (strName = from.name()) != null) {
            str2 = strName;
        }
        c1528710pm6.LIZLLL = str2;
        if (response != null) {
            map = response.LIZJ;
        }
        c1528710pm6.LJ = map;
        return c1528710pm6;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C1528730pm8 r10, kotlin.coroutines.Continuation<? super X.C1528710pm6> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$1
            if (r0 == 0) goto L92
            r6 = r11
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$1 r6 = (com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L92
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L23
            if (r0 != r5) goto L99
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            return r1
        L23:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.forest.model.RequestParams r4 = new com.bytedance.forest.model.RequestParams
            r3 = 0
            r4.<init>(r3, r5, r3)
            r4.setDisableBuiltin(r5)
            r0 = 3
            r4.setLoadRetryTimes(r0)
            r4.LJIILIIL = r5
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r4.setEnableMemoryCache(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r4.setEnableCDNCache(r0)
            java.lang.String r0 = r10.LIZIZ
            r4.setChannel(r0)
            java.lang.String r0 = r10.LIZJ
            r4.setBundle(r0)
            java.lang.String r1 = r10.LIZ
            com.bytedance.forest.Forest r8 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZLLL
            if (r8 == 0) goto L90
            r4.setDisableCdn(r5)
            com.bytedance.forest.model.RequestOperation r0 = r8.createSyncRequest(r1, r4)
            if (r0 == 0) goto L90
            com.bytedance.forest.model.Response r0 = r0.execute()
        L60:
            X.0pm6 r1 = LJFF(r0, r1)
            byte[] r0 = r1.LJI
            r2 = 0
            if (r0 == 0) goto L6c
            int r0 = r0.length
            if (r0 != 0) goto L22
        L6c:
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La1
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$2 r0 = new com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$2
            r0.<init>(r10, r4, r3)
            r6.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r1 != r7) goto L22
            return r7
        L90:
            r0 = r3
            goto L60
        L92:
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$1 r6 = new com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$1
            r6.<init>(r9, r11)
            goto L12
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La1:
            java.lang.String r1 = r10.LIZ
            if (r8 == 0) goto Lb2
            r4.setDisableCdn(r2)
            com.bytedance.forest.model.RequestOperation r0 = r8.createSyncRequest(r1, r4)
            if (r0 == 0) goto Lb2
            com.bytedance.forest.model.Response r3 = r0.execute()
        Lb2:
            X.0pm6 r1 = LJFF(r3, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LJ(X.0pm8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    @Override // X.InterfaceC838600WoJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r10, com.bytedance.ies.ugc.aweme.evil.engine.Type r11, kotlin.coroutines.Continuation<? super X.C1528710pm6> r12) throws java.security.NoSuchAlgorithmException {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$load$1
            if (r0 == 0) goto L7f
            r4 = r12
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$load$1 r4 = (com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$load$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r8 = 3
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L29
            if (r0 == r6) goto L8d
            if (r0 == r7) goto Lc6
            if (r0 != r8) goto L85
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            return r2
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            int[] r1 = X.C1528740pm9.LIZ
            int r0 = r11.ordinal()
            r0 = r1[r0]
            if (r0 == r6) goto L97
            if (r0 != r7) goto L91
            r4.L$0 = r10
            r4.label = r8
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r3.<init>(r0)
            com.ss.android.socialbase.downloader.logger.Logger.setLogLevel(r8)
            com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager r0 = com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager.INSTANCE
            com.ss.android.ugc.aweme.download.component_api.service.IDownloadService r0 = r0.getDownloadService()
            java.lang.String r2 = X.C0HG3.LIZ(r10)
            com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask r1 = r0.with(r10)
            r1.autoDeleteAfterFailed(r6)
            r1.name(r2)
            r1.needCommonParams(r6)
            X.0pqZ r0 = new X.0pqZ
            r0.<init>()
            r1.subThreadListener(r0)
            java.lang.String r0 = "tempo_font_res_download"
            r1.monitorScene(r0)
            r1.download()
            java.lang.Object r2 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L7c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L7c:
            if (r2 != r5) goto L28
            return r5
        L7f:
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$load$1 r4 = new com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$load$1
            r4.<init>(r9, r12)
            goto L12
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8d:
            kotlin.ResultKt.throwOnFailure(r2)
            return r2
        L91:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L97:
            X.0pm8 r3 = LIZLLL(r10)
            if (r3 == 0) goto Ld5
            java.lang.String r1 = r3.LIZ
            if (r1 == 0) goto Ld5
            int r0 = r1.length()
            if (r0 == 0) goto Ld5
            X.0pm7 r0 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZIZ
            java.lang.Object r2 = r0.get(r1)
            X.0pm6 r2 = (X.C1528710pm6) r2
            if (r2 == 0) goto Lbb
            r2.LJIIIIZZ = r6
            java.lang.String r0 = "cache"
            r2.LIZLLL = r0
            LIZJ(r3, r2)
            return r2
        Lbb:
            r4.L$0 = r1
            r4.label = r7
            java.lang.Object r2 = r9.LJ(r3, r4)
            if (r2 != r5) goto Lcd
            return r5
        Lc6:
            java.lang.Object r1 = r4.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r2)
        Lcd:
            X.0pm6 r2 = (X.C1528710pm6) r2
            X.0pm7 r0 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZIZ
            r0.LIZ(r1, r2)
            return r2
        Ld5:
            X.0pm6 r0 = new X.0pm6
            r5 = 0
            r2 = 0
            java.lang.String r1 = "url is null or empty"
            java.lang.String r4 = ""
            r3 = r2
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZIZ(java.lang.String, com.bytedance.ies.ugc.aweme.evil.engine.Type, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
