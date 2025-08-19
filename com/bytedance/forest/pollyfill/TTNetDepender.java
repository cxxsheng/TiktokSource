package com.bytedance.forest.pollyfill;

import X.AbstractC1530570pp6;
import X.AbstractC1530860ppZ;
import X.AbstractC1531060ppt;
import X.C1530670ppG;
import X.C1530850ppY;
import X.C1531030ppq;
import X.C1531210pq8;
import X.C1531310pqI;
import X.InterfaceC1530750ppO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.pollyfill.FetchTask;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TTNetDepender implements InterfaceC1530750ppO {
    public final C1530850ppY LIZ;
    public static final Companion LJ = new Companion();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, FetchTask> LIZJ = new ConcurrentHashMap<>();
    public static final DefaultForestNetAPI LIZLLL = new DefaultForestNetAPI();

    public TTNetDepender(C1530850ppY c1530850ppY) {
        this.LIZ = c1530850ppY;
    }

    @Override // X.InterfaceC1530750ppO
    public final void LIZIZ(FetchTask fetchTask) {
        Object obj = fetchTask.LIZLLL;
        if (!(obj instanceof AbstractC1531060ppt)) {
            obj = null;
        }
        AbstractC1531060ppt abstractC1531060ppt = (AbstractC1531060ppt) obj;
        if (abstractC1531060ppt != null) {
            abstractC1531060ppt.LIZ();
        }
    }

    public final boolean LIZJ(ForestNetAPI.HttpResponse httpResponse, AbstractC1530860ppZ abstractC1530860ppZ, Response response) {
        Object obj;
        HttpResponseCache httpResponseCache;
        if (!abstractC1530860ppZ.isCacheProvided$forest_release()) {
            C1530670ppG.LIZ(this.LIZ.LJI, 6, "TTNetDepender", "forest buffer does not provide cache", false, null, null, 56);
            return false;
        }
        try {
            httpResponseCache = new HttpResponseCache(httpResponse.LIZLLL.LIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.TTNetDepender", "com11", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (abstractC1530860ppZ.isCacheProvided$forest_release()) {
            httpResponseCache.LJIIIIZZ(httpResponse, abstractC1530860ppZ, response);
            Result.m1866constructorimpl(httpResponseCache);
            obj = httpResponseCache;
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            HttpResponseCache httpResponseCache2 = (HttpResponseCache) obj2;
            if (httpResponseCache2 == null) {
                return false;
            }
            C1531210pq8.LIZ(httpResponse.LIZLLL.LIZJ, this.LIZ.LJI, null, new ALambdaS504S0200000_31(this, httpResponseCache2, 17), new ALambdaS504S0200000_31(this, httpResponseCache2, 18));
            return true;
        }
        throw new IllegalArgumentException("forest buffer not support cache");
    }

    public static final class Companion {
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
        
            if (r3 != null) goto L26;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static X.AbstractC1531060ppt LIZ(java.lang.String r7, com.bytedance.forest.model.Request r8, X.C1530850ppY r9) {
            /*
                java.lang.Object r3 = r8.getWebResourceRequest()
                boolean r0 = r3 instanceof android.webkit.WebResourceRequest
                r4 = 0
                if (r0 == 0) goto L67
                android.webkit.WebResourceRequest r3 = (android.webkit.WebResourceRequest) r3
                java.lang.String r2 = r3.getMethod()
                java.lang.String r0 = "webResourceRequest.method"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
                java.util.Locale r1 = java.util.Locale.ENGLISH
                java.lang.String r0 = "Locale.ENGLISH"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                java.lang.String r1 = r2.toLowerCase(r1)
                java.lang.String r0 = "(this as java.lang.String).toLowerCase(locale)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                java.lang.String r0 = "get"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto Le9
                java.util.Map r0 = r8.getInjectedHttpHeaders()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r6 = r0.iterator()
            L38:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L96
                java.lang.Object r5 = r6.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.util.Map r1 = r3.getRequestHeaders()
                java.lang.Object r0 = r5.getKey()
                boolean r0 = r1.containsKey(r0)
                if (r0 != 0) goto L38
                java.util.Map r2 = r3.getRequestHeaders()
                java.lang.String r0 = "webReq.requestHeaders"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
                java.lang.Object r1 = r5.getKey()
                java.lang.Object r0 = r5.getValue()
                r2.put(r1, r0)
                goto L38
            L67:
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>()
                com.bytedance.forest.utils.LoaderUtils r1 = com.bytedance.forest.utils.LoaderUtils.INSTANCE
                java.lang.String r0 = r8.getInjectedUserAgent()
                boolean r0 = r1.isNotNullOrEmpty(r0)
                if (r0 == 0) goto L86
                java.lang.String r1 = r8.getInjectedUserAgent()
                if (r1 != 0) goto L81
                kotlin.jvm.internal.Intrinsics.throwNpe()
            L81:
                java.lang.String r0 = "user-agent"
                r2.put(r0, r1)
            L86:
                java.util.Map r0 = r8.getInjectedHttpHeaders()
                r2.putAll(r0)
                com.bytedance.forest.pollyfill.DefaultForestNetAPI r0 = com.bytedance.forest.pollyfill.TTNetDepender.LIZLLL
                X.0ppr r3 = r0.LIZ(r7, r2)
                if (r3 == 0) goto Le9
                goto Lbf
            L96:
                com.bytedance.forest.pollyfill.DefaultForestNetAPI r0 = com.bytedance.forest.pollyfill.TTNetDepender.LIZLLL
                r0.getClass()
                if (r7 == 0) goto Ld9
                boolean r0 = kotlin.text.StringsKt.isBlank(r7)
                r0 = r0 ^ 1
                if (r0 == 0) goto Ld9
            La5:
                r1 = 35
                r0 = 2
                java.lang.String r2 = kotlin.text.StringsKt.substringBefore$default(r7, r1, r4, r0, r4)
                java.util.Map r1 = r3.getRequestHeaders()
                java.lang.String r0 = "If-Modified-Since"
                r1.remove(r0)
                java.lang.String r0 = "If-None-Match"
                r1.remove(r0)
                X.0ppr r3 = new X.0ppr
                r3.<init>(r2, r1)
            Lbf:
                boolean r0 = r8.isPreload()
                if (r0 == 0) goto Ld8
                java.lang.String r2 = r8.getPreloadFrom()
                if (r2 == 0) goto Ld8
                int r0 = r2.length()
                if (r0 == 0) goto Ld8
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = r3.LIZIZ
                java.lang.String r0 = "x-forest-preload"
                r1.put(r0, r2)
            Ld8:
                return r3
            Ld9:
                android.net.Uri r0 = r3.getUrl()
                if (r0 == 0) goto Le6
                java.lang.String r7 = r0.toString()
                if (r7 == 0) goto Le6
                goto La5
            Le6:
                java.lang.String r7 = ""
                goto La5
            Le9:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.pollyfill.TTNetDepender.Companion.LIZ(java.lang.String, com.bytedance.forest.model.Request, X.0ppY):X.0ppt");
        }

        public static ForestNetAPI.HttpResponse LIZIZ(Response response, AbstractC1531060ppt abstractC1531060ppt, C1530850ppY c1530850ppY) throws ForestNetAPI.HttpResponse.Companion.ForestNetException {
            C1531030ppq c1531030ppqLIZIZ;
            Ref.IntRef intRef = new Ref.IntRef();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(response.LJIILLIIL.getLoadRetryTimes(), 1);
            intRef.element = iCoerceAtLeast;
            if (iCoerceAtLeast <= 0) {
                c1530850ppY.LJI.LIZIZ(6, "TTNetDepender", true, null, "", new ALambdaS845S0100000_14(response, 848));
            }
            Throwable th = null;
            while (true) {
                int i = intRef.element;
                if (i > 0) {
                    intRef.element = i - 1;
                    try {
                        try {
                            c1531030ppqLIZIZ = TTNetDepender.LIZLLL.LIZIZ(abstractC1531060ppt, c1530850ppY);
                        } catch (ForestNetAPI.HttpResponse.Companion.ForestNetException e) {
                            CatcherTrace.reportThrowable(e, "c.b.for2.pollyfill.TTNetDepender$Companion", "getHttpResponse$forest_release", "com/bytedance/forest/pollyfill/ForestNetAPI$HttpResponse$Companion$ForestNetException", ProfileManager.VERSION);
                            C1530670ppG.LIZ(c1530850ppY.LJI, 6, "TTNetDepender", "Forest defined exception", true, e, null, 32);
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (ForestNetAPI.HttpResponse.LJFF.contains(Integer.valueOf(c1531030ppqLIZIZ.LIZ))) {
                        c1530850ppY.LJI.LIZIZ(5, "TTNetDepender", true, null, "", new ALambdaS556S0200000_31(c1531030ppqLIZIZ, intRef, 14));
                    } else {
                        return c1531030ppqLIZIZ;
                    }
                } else {
                    if (th == null) {
                        return null;
                    }
                }
            }
            CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.TTNetDepender$Companion", "getHttpResponse$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
            C1530670ppG.LIZ(c1530850ppY.LJI, 6, "TTNetDepender", "net error", true, th, null, 32);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1530750ppO
    public final void LIZ(Response response, FetchTask fetchTask, boolean z) throws InterruptedException {
        FetchTask fetchTaskPutIfAbsent;
        Map<String, String> map;
        Request request = response.LJIILLIIL;
        String url = request.getUrl();
        Companion companion = LJ;
        C1530850ppY c1530850ppY = this.LIZ;
        companion.getClass();
        AbstractC1531060ppt abstractC1531060pptLIZ = Companion.LIZ(url, request, c1530850ppY);
        if (abstractC1531060pptLIZ == null) {
            this.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_request_empty_error", new ALambdaS862S0100000_31(abstractC1531060pptLIZ, 117));
            response.LJIILL(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create request failed, ");
            sb.append(abstractC1531060pptLIZ);
            fetchTask.LIZIZ(new Throwable(StringBuilderCache.release(sb)), true);
            return;
        }
        fetchTask.LIZLLL = abstractC1531060pptLIZ;
        boolean z2 = fetchTask.LJFF;
        if (!z2 && !fetchTask.LJ && (fetchTaskPutIfAbsent = LIZJ.putIfAbsent(abstractC1531060pptLIZ.toString(), fetchTask)) != null) {
            this.LIZ.LJI.LIZIZ(4, "TTNetDepender", false, null, "", new ALambdaS305S0300000_31(this, abstractC1531060pptLIZ, fetchTask, 2));
            if (Intrinsics.areEqual(fetchTask, fetchTaskPutIfAbsent)) {
                fetchTaskPutIfAbsent.LJII.LJI.LIZIZ(6, "fetch_task", true, null, "", new ALambdaS862S0100000_31(fetchTaskPutIfAbsent, 113));
            } else {
                fetchTaskPutIfAbsent.LIZIZ = true;
                while (fetchTaskPutIfAbsent.LIZ == FetchTask.State.PENDING) {
                    Thread.sleep(200L);
                }
                int i = C1531310pqI.LIZ[fetchTaskPutIfAbsent.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        C1530670ppG c1530670ppG = fetchTaskPutIfAbsent.LJII.LJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("failed, state: ");
                        sb2.append(fetchTaskPutIfAbsent.LIZ);
                        C1530670ppG.LIZ(c1530670ppG, 6, CDNFetcher.TAG, StringBuilderCache.release(sb2), false, null, null, 56);
                        C1530670ppG.LIZ(this.LIZ.LJI, 6, "TTNetDepender", "request hit by loading cache but failed", true, null, null, 48);
                    } else {
                        String str = fetchTaskPutIfAbsent.LIZJ;
                        if (str == null) {
                            str = "";
                        }
                        fetchTask.LIZLLL(str);
                    }
                } else {
                    AbstractC1530570pp6 abstractC1530570pp6LJFF = fetchTaskPutIfAbsent.LJI.LJFF();
                    if (abstractC1530570pp6LJFF != null && fetchTaskPutIfAbsent.LJI.isSucceed() && abstractC1530570pp6LJFF.supportReuse()) {
                        Response response2 = fetchTask.LJI;
                        Response response3 = fetchTaskPutIfAbsent.LJI;
                        response2.LJ = response3.LJ;
                        response2.LJFF = response3.LJFF;
                        response2.LJI = response3.LIZJ();
                        response2.LJIIIZ = fetchTaskPutIfAbsent.LJI.LIZIZ();
                        response2.LJIILLIIL(fetchTaskPutIfAbsent.LJI.getVersion());
                        response2.LJIIJ = fetchTaskPutIfAbsent.LJI.LJIIJ;
                        response2.LJIILIIL(abstractC1530570pp6LJFF);
                        response2.LJIIJ(true);
                        Response response4 = fetchTaskPutIfAbsent.LJI;
                        response2.LJIJ = response4.LJIJ;
                        response2.LJIIZILJ = response4.LJIIZILJ;
                        response2.LJIIJJI(response4.getFilePath());
                        ConcurrentHashMap<String, Long> concurrentHashMap = fetchTaskPutIfAbsent.LJII.LIZLLL;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Long> entry : concurrentHashMap.entrySet()) {
                            String key = entry.getKey();
                            if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "cdn_", false, 2, (Object) null) && !fetchTask.LJII.LIZLLL.containsKey(key)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            fetchTask.LJII.LIZLLL.put(entry2.getKey(), entry2.getValue());
                        }
                        fetchTask.LJII.LJFF.putAll(fetchTaskPutIfAbsent.LJII.LJFF);
                        if (response2.LJIILLIIL.isWebRequest()) {
                            List<String> list = OfflineUtil.LIZ;
                            String strLIZJ = fetchTaskPutIfAbsent.LJI.LIZJ();
                            String strLIZIZ = fetchTaskPutIfAbsent.LJI.LIZIZ();
                            InputStream inputStreamProvideInputStream = abstractC1530570pp6LJFF.provideInputStream(response2);
                            String url2 = response2.LJIILLIIL.getUrl();
                            ForestNetAPI.HttpResponse httpResponse = response2.LJ;
                            if (httpResponse != null) {
                                map = httpResponse.LIZJ;
                            } else {
                                map = null;
                            }
                            response2.LIZLLL = OfflineUtil.LIZJ(strLIZJ, strLIZIZ, inputStreamProvideInputStream, url2, map);
                        }
                        fetchTask.LJ();
                    } else {
                        fetchTaskPutIfAbsent.LJII.LJI.LIZIZ(6, "fetch_task", true, null, "", new ALambdaS862S0100000_31(fetchTaskPutIfAbsent, 114));
                        C1530670ppG.LIZ(this.LIZ.LJI, 6, "TTNetDepender", "request hit by loading cache but failed", true, null, null, 48);
                    }
                }
            }
            C1530670ppG.LIZ(this.LIZ.LJI, 4, "TTNetDepender", "request hit by loading cache", false, null, null, 56);
            return;
        }
        try {
            if (response.LJIILLIIL.getEnableCDNCache() && !z2) {
                try {
                    this.LIZ.LIZIZ(null, new String[]{"cdn_cache_start"});
                    C1531210pq8.LIZ(abstractC1531060pptLIZ.LIZJ, this.LIZ.LJI, new ALambdaS915S0100000_31(this, 64), new TTNetDepender$tryFetchFromCache$2(this, response, abstractC1531060pptLIZ, z2, z), null);
                    boolean zIsSucceed = response.isSucceed();
                    this.LIZ.LIZIZ(null, new String[]{"cdn_ttnet_load_cache_finish"});
                    if (!zIsSucceed) {
                        JSONObject jSONObject = DownloadDepender.LIZIZ;
                        zIsSucceed = DownloadDepender.Companion.LIZ(url, response, this.LIZ);
                        this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_load_cache_finish"});
                    }
                    this.LIZ.LIZIZ(null, new String[]{"cdn_cache_finish"});
                    if (zIsSucceed) {
                        fetchTask.LJ();
                        if (response.getFilePath() != null) {
                            new File(response.getFilePath()).setLastModified(System.currentTimeMillis());
                            LIZJ.remove(abstractC1531060pptLIZ.toString());
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    this.LIZ.LIZIZ(null, new String[]{"cdn_cache_finish"});
                    throw th;
                }
            } else {
                this.LIZ.LJI.LIZIZ(4, "TTNetDepender", true, null, "cdn_ttnet_disable_fetch_cache", new ALambdaS862S0100000_31(abstractC1531060pptLIZ, 118));
            }
            if (z) {
                response.LJIILL(false);
                fetchTask.LIZIZ(new Throwable("only local but no cache found"), true);
                LIZJ.remove(abstractC1531060pptLIZ.toString());
                return;
            }
            LJ(abstractC1531060pptLIZ, fetchTask, response);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.for2.pollyfill.TTNetDepender", "fetchFile", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception occurred:");
            sb3.append(th2);
            sb3.append(", msg=");
            sb3.append(th2.getMessage());
            sb3.append(", request:");
            sb3.append(abstractC1531060pptLIZ);
            String strRelease = StringBuilderCache.release(sb3);
            C1530670ppG.LIZ(this.LIZ.LJI, 6, "TTNetDepender", strRelease, true, th2, null, 32);
            LIZJ.remove(abstractC1531060pptLIZ.toString());
            fetchTask.LIZIZ(new Throwable(strRelease), false);
            this.LIZ.LJI.LIZIZ(6, "TTNetDepender", false, th2, "", new ALambdaS862S0100000_31(request, 119));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final X.AbstractC1531060ppt r23, com.bytedance.forest.pollyfill.FetchTask r24, final com.bytedance.forest.model.Response r25) throws com.bytedance.forest.pollyfill.ForestNetAPI.HttpResponse.Companion.ForestNetException {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.pollyfill.TTNetDepender.LJ(X.0ppt, com.bytedance.forest.pollyfill.FetchTask, com.bytedance.forest.model.Response):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.util.Map r4, com.bytedance.forest.model.Response r5, boolean r6, X.AbstractC1530860ppZ r7) {
        /*
            if (r4 == 0) goto L67
            if (r6 == 0) goto La
            java.util.List<java.lang.String> r0 = com.bytedance.forest.utils.OfflineUtil.LIZ
            java.util.Map r4 = com.bytedance.forest.utils.OfflineUtil.LJI(r4)
        La:
            r5.LJFF = r4
            java.lang.String r0 = "content-type"
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L18
            java.lang.String r0 = "text/html; charset=UTF-8"
        L18:
            okhttp3.MediaType r2 = okhttp3.MediaType.parse(r0)
            if (r2 != 0) goto L6b
            java.lang.String r1 = "text/html"
        L20:
            java.lang.String r0 = ""
        L22:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r0.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            r5.LJI = r3
            r5.LJIIIZ = r2
            java.lang.String r0 = "x-gecko-proxy-pkgid"
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L68
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L68
            long r0 = r0.longValue()
        L4a:
            r5.LJIILLIIL(r0)
            com.bytedance.forest.model.Request r0 = r5.LJIILLIIL
            boolean r0 = r0.isWebRequest()
            if (r0 == 0) goto L67
            java.util.List<java.lang.String> r0 = com.bytedance.forest.utils.OfflineUtil.LIZ
            java.io.InputStream r1 = r7.provideInputStream(r5)
            com.bytedance.forest.model.Request r0 = r5.LJIILLIIL
            java.lang.String r0 = r0.getUrl()
            android.webkit.WebResourceResponse r0 = com.bytedance.forest.utils.OfflineUtil.LIZJ(r3, r2, r1, r0, r4)
            r5.LIZLLL = r0
        L67:
            return
        L68:
            r0 = 0
            goto L4a
        L6b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r2.type()
            r1.append(r0)
            java.lang.String r0 = "/"
            r1.append(r0)
            java.lang.String r0 = r2.subtype()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.nio.charset.Charset r0 = r2.charset()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L20
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.pollyfill.TTNetDepender.LIZLLL(java.util.Map, com.bytedance.forest.model.Response, boolean, X.0ppZ):void");
    }
}
