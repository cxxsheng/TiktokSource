package com.bytedance.forest.pollyfill;

import X.C1529550pnS;
import X.C1530850ppY;
import X.InterfaceC1530750ppO;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DownloadDepender implements InterfaceC1530750ppO {
    public static final JSONObject LIZIZ;
    public static final Method LIZJ;
    public final C1530850ppY LIZ;

    static {
        Object objCreateFailure;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("net_lib_strategy", 5);
        LIZIZ = jSONObject;
        try {
            objCreateFailure = DownloadTask.class.getDeclaredMethod("setCacheLifeTimeMax", Long.TYPE);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.DownloadDepender", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LIZJ = (Method) objCreateFailure;
    }

    public DownloadDepender(C1530850ppY c1530850ppY) {
        this.LIZ = c1530850ppY;
    }

    @Override // X.InterfaceC1530750ppO
    public final void LIZIZ(FetchTask fetchTask) {
        Object obj = fetchTask.LIZLLL;
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            Downloader.getInstance(Forest.Companion.getApp()).cancel(num.intValue());
        }
    }

    public final boolean LIZLLL(Response response, File file) {
        if (file.exists() && file.isFile()) {
            response.LJIILL(true);
            response.LJIIJJI(file.getAbsolutePath());
            response.LJIILIIL(this.LIZ.LIZ(new DownloadDepender$tryLoadFromCDN$$inlined$apply$lambda$1(this, file), response.LJIILLIIL));
            response.LJIIL(ResourceFrom.CDN);
            return true;
        }
        if (StringsKt__StringsKt.isBlank(response.getErrorInfo().LJIIJ)) {
            response.getErrorInfo().LIZJ(ErrorInfo.Type.CDN, 4, "file not exists or a directory");
            return false;
        }
        return false;
    }

    public final void LIZJ(Response response, FetchTask fetchTask, DownloadInfo downloadInfo) {
        boolean zIsSuccessByCache;
        long jLongValue;
        Long longOrNull;
        this.LIZ.LIZIZ(null, new String[]{"cdn_finish"});
        if (downloadInfo != null) {
            zIsSuccessByCache = downloadInfo.isSuccessByCache();
        } else {
            zIsSuccessByCache = false;
        }
        response.LJIIJ(zIsSuccessByCache);
        if (!response.isCache()) {
            response.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZLLL(response.LJIILLIIL.getCacheKey$forest_release());
        }
        if (downloadInfo != null) {
            String mimeType = downloadInfo.getMimeType();
            if (mimeType != null) {
                response.LJI = StringsKt__StringsKt.substringBefore$default(mimeType, ";", (String) null, 2, (Object) null);
                response.LJIIIZ = StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter(mimeType, "charset=", ""), ";", (String) null, 2, (Object) null);
            }
            Map<String, String> httpHeaders = downloadInfo.getHttpHeaders();
            if (httpHeaders != null) {
                String str = httpHeaders.get("x-gecko-proxy-pkgid");
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                response.LJIILLIIL(jLongValue);
                response.LJIILLIIL.getCustomParams().put("http_response_headers", httpHeaders.toString());
            }
        }
        fetchTask.LJ();
    }

    public static final class Companion {
        public static boolean LIZ(String str, Response response, C1530850ppY c1530850ppY) {
            String extension;
            long jLongValue;
            Long longOrNull;
            c1530850ppY.LIZIZ(null, new String[]{"cdn_downloader_build_cached_path_start"});
            String strStringToMd5 = MD5Utils.stringToMd5(str);
            String encodedPath = response.LJIILLIIL.getUri$forest_release().getEncodedPath();
            if (encodedPath == null || (extension = FilesKt__UtilsKt.getExtension(new File(encodedPath))) == null || !(!TextUtils.isEmpty(extension))) {
                extension = "js";
            }
            File fileLIZJ = CDNFetchDepender.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strStringToMd5);
            sb.append('.');
            sb.append(extension);
            File file = new File(fileLIZJ, StringBuilderCache.release(sb));
            c1530850ppY.LIZIZ(null, new String[]{"cdn_downloader_build_cached_path_finish", "cdn_downloader_load_cache_start"});
            if (file.exists() && file.isFile()) {
                DownloadInfo downloadInfo = Downloader.getInstance(Forest.Companion.getApp()).getDownloadInfo(str, file.getParent());
                if (downloadInfo != null && !downloadInfo.cacheExpierd()) {
                    response.LJIILL(true);
                    response.LJIIJ(true);
                    String mimeType = downloadInfo.getMimeType();
                    if (mimeType != null) {
                        response.LJI = StringsKt__StringsKt.substringBefore$default(mimeType, ";", (String) null, 2, (Object) null);
                        response.LJIIIZ = StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter(mimeType, "charset=", ""), ";", (String) null, 2, (Object) null);
                    }
                    Map<String, String> httpHeaders = downloadInfo.getHttpHeaders();
                    if (httpHeaders != null) {
                        String str2 = httpHeaders.get("x-gecko-proxy-pkgid");
                        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        response.LJIILLIIL(jLongValue);
                        response.LJIILLIIL.getCustomParams().put("http_response_headers", httpHeaders.toString());
                    }
                    response.LJIIJJI(file.getAbsolutePath());
                    response.LJIILIIL(c1530850ppY.LIZ(new DownloadDepender$Companion$fetchCache$$inlined$apply$lambda$1(file, c1530850ppY), response.LJIILLIIL));
                    response.LJIIL(ResourceFrom.CDN);
                    return true;
                }
                try {
                    Result.m1866constructorimpl(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.DownloadDepender$Companion", "fetchCache", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c1530850ppY.LIZIZ(null, new String[]{"cdn_downloader_load_cache_finish"});
                return false;
            }
            c1530850ppY.LIZIZ(null, new String[]{"cdn_downloader_load_cache_finish"});
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1530750ppO
    public final void LIZ(Response response, FetchTask fetchTask, boolean z) throws InterruptedException {
        String extension;
        List<String> list;
        int iIntValue;
        Map<String, String> requestHeaders;
        Object objCreateFailure = null;
        this.LIZ.LIZIZ(null, new String[]{"cdn_cache_start", "cdn_downloader_build_cached_path_start"});
        String url = response.LJIILLIIL.getUrl();
        String strStringToMd5 = MD5Utils.stringToMd5(url);
        String encodedPath = response.LJIILLIIL.getUri$forest_release().getEncodedPath();
        if (encodedPath == null || (extension = FilesKt__UtilsKt.getExtension(new File(encodedPath))) == null || !(!TextUtils.isEmpty(extension))) {
            extension = "js";
        }
        File fileLIZJ = CDNFetchDepender.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strStringToMd5);
        sb.append('.');
        sb.append(extension);
        File file = new File(fileLIZJ, StringBuilderCache.release(sb));
        this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_build_cached_path_finish"});
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Request request = response.LJIILLIIL;
        if (z) {
            this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_load_cache_start"});
            DownloadInfo downloadInfo = Downloader.getInstance(Forest.Companion.getApp()).getDownloadInfo(url, file.getParent());
            this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_load_cache_finish"});
            if (downloadInfo != null && LIZLLL(response, file)) {
                this.LIZ.LIZIZ(null, new String[]{"cdn_cache_finish"});
                downloadInfo.setSuccessByCache(true);
                LIZJ(response, fetchTask, downloadInfo);
                return;
            } else {
                this.LIZ.LIZIZ(null, new String[]{"cdn_cache_finish"});
                fetchTask.LIZIZ(new Throwable("only local but no download info found"), true);
                this.LIZ.LIZIZ(null, new String[]{"cdn_finish"});
                return;
            }
        }
        if (!request.getOnlyOnline() && request.getEnableCDNCache()) {
            this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_load_cache_start"});
            DownloadInfo downloadInfo2 = Downloader.getInstance(Forest.Companion.getApp()).getDownloadInfo(url, file.getParent());
            this.LIZ.LIZIZ(null, new String[]{"cdn_downloader_load_cache_finish"});
            if (downloadInfo2 != null && !downloadInfo2.cacheExpierd() && LIZLLL(response, file)) {
                this.LIZ.LIZIZ(null, new String[]{"cdn_cache_finish"});
                downloadInfo2.setSuccessByCache(true);
                LIZJ(response, fetchTask, downloadInfo2);
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        DownloadDepender$fetchFile$absDownloadListener$1 downloadDepender$fetchFile$absDownloadListener$1 = new DownloadDepender$fetchFile$absDownloadListener$1(this, objectRef, response, file, fetchTask, countDownLatch, url);
        boolean zIsCDNMultiVersionResource = GeckoXAdapter.Companion.isCDNMultiVersionResource(url);
        this.LIZ.LIZIZ(null, new String[]{"cdn_download_start"});
        if (zIsCDNMultiVersionResource) {
            url = CDNFetchDepender.LIZ(url);
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(Forest.Companion.getApp());
        downloadTaskWith.url(url);
        downloadTaskWith.name(file.getName());
        downloadTaskWith.savePath(file.getParent());
        downloadTaskWith.addListenerToSameTask(true);
        downloadTaskWith.deleteCacheIfCheckFailed(true);
        downloadTaskWith.retryCount(request.getLoadRetryTimes());
        downloadTaskWith.autoSetHashCodeForSameTask(true);
        if (zIsCDNMultiVersionResource) {
            list = CDNFetchDepender.LIZIZ;
        } else {
            list = null;
        }
        downloadTaskWith.accessHttpHeaderKeys(list);
        downloadTaskWith.ttnetProtectTimeout(C1529550pnS.LIZJ);
        downloadTaskWith.expiredRedownload(request.getEnableNegotiation());
        downloadTaskWith.expiredHttpCheck(request.getOnlyOnline());
        downloadTaskWith.downloadSetting(LIZIZ);
        downloadTaskWith.force(!request.getEnableCDNCache());
        downloadTaskWith.subThreadListener(downloadDepender$fetchFile$absDownloadListener$1);
        downloadTaskWith.monitorScene(GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object webResourceRequest = request.getWebResourceRequest();
        if ((webResourceRequest instanceof WebResourceRequest) && (requestHeaders = ((WebResourceRequest) webResourceRequest).getRequestHeaders()) != null) {
            linkedHashMap.putAll(requestHeaders);
        }
        for (Map.Entry<String, String> entry : request.getInjectedHttpHeaders().entrySet()) {
            if (!linkedHashMap.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(new HttpHeader((String) entry2.getKey(), (String) entry2.getValue()));
        }
        downloadTaskWith.extraHeaders(arrayList);
        try {
            Method method = LIZJ;
            if (method != null) {
                Object[] objArr = new Object[1];
                Integer numValueOf = Integer.valueOf(Forest.Companion.getCdnCacheDiskMaxAge$forest_release());
                if (numValueOf.intValue() > 0) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 14;
                }
                objArr[0] = Long.valueOf(iIntValue * 24 * 60 * 60);
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, downloadTaskWith, objArr);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.DownloadDepender", "fetchFile", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            this.LIZ.LJI.LIZIZ(5, "res-downloaderdepend", false, null, "", new ALambdaS832S0100000_1(thM1869exceptionOrNullimpl, 64));
        }
        fetchTask.LIZLLL = Integer.valueOf(downloadTaskWith.download());
        countDownLatch.await();
        if (objectRef.element != 0) {
            Downloader downloader = Downloader.getInstance(this.LIZ.LIZJ);
            Integer num = (Integer) objectRef.element;
            if (num == null) {
                Intrinsics.throwNpe();
            }
            downloader.removeSubThreadListener(num.intValue(), downloadDepender$fetchFile$absDownloadListener$1);
        }
    }
}
