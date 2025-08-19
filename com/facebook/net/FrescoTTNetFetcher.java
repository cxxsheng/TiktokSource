package com.facebook.net;

import X.AbstractC1888610z8a;
import X.C1889150z9S;
import X.C1891310zCw;
import X.C1891320zCx;
import X.C1891360zD1;
import X.C1891380zD3;
import X.C1891390zD4;
import X.C1891510zDG;
import X.C2177151A2k;
import X.C2370581HkD;
import X.C465330I6m;
import X.InterfaceC1891430zD8;
import X.InterfaceC1891440zD9;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.connectionclass.CdnDeviceBandwidthSampler;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.CdnCacheVerifyException;
import com.bytedance.frameworks.baselib.network.http.exception.ClientProtocolException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.exception.NoHttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowApiHttpException;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowUseNetworkException;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.request.ImageRequest;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class FrescoTTNetFetcher extends AbstractC1888610z8a<C1891310zCw> {
    public static InterfaceC1891430zD8 LIZIZ;
    public static FetcherInterceptorProvider LIZJ;
    public final Executor LIZ = new SsHttpExecutor();

    public interface FetcherInterceptor {
        Pair<InputStream, Long> intercepterStream(InputStream inputStream, String str, long j);

        String intercepterUrl(String str);
    }

    public interface FetcherInterceptorProvider {
        FetcherInterceptor getInterceptor();
    }

    public FrescoTTNetFetcher() {
        FLog.e("FrescoTTNetFetcher", "init FrescoTTNetFetcher");
    }

    public static Object LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.ss.android.ugc.aweme.imageloader.impl.");
        sb.append("ImageLoaderImpl");
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        }
        return null;
    }

    public static int LJFF(C1891310zCw c1891310zCw) {
        Uri uri;
        if (c1891310zCw != null && c1891310zCw.getContext() != null && c1891310zCw.getContext().getCallerContext() != null) {
            Object callerContext = c1891310zCw.getContext().getCallerContext();
            if ((callerContext instanceof TTCallerContext) && (uri = c1891310zCw.getUri()) != null) {
                return ((TTCallerContext) callerContext).getUrlIndex(uri.toString());
            }
            return -1;
        }
        return -1;
    }

    public static InputStream LJIIL(SsResponse ssResponse) throws IOException {
        if (ssResponse.isSuccessful()) {
            return ((TypedInput) ssResponse.body()).in();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected HTTP code ");
        sb.append(ssResponse.code());
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static int LIZLLL(Throwable th) {
        if (th instanceof NetworkNotAvailabeException) {
            return 1003;
        }
        if (th instanceof CronetIOException) {
            String requestLog = ((CronetIOException) th).getRequestLog();
            if (!TextUtils.isEmpty(requestLog)) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(requestLog).optJSONObject("response");
                    if (jSONObjectOptJSONObject != null) {
                        return jSONObjectOptJSONObject.optInt("code");
                    }
                    return -1;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return -1;
                }
            }
            return -1;
        }
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        if (th instanceof CdnCacheVerifyException) {
            return 1001;
        }
        if (th instanceof ClientProtocolException) {
            return 1002;
        }
        if (th instanceof NoHttpResponseException) {
            return 1004;
        }
        if (th instanceof NotAllowApiHttpException) {
            return 1005;
        }
        if (th instanceof NotAllowUseNetworkException) {
            return 1006;
        }
        return 1000;
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public final FetchState createFetchState(Consumer consumer, ProducerContext producerContext) {
        return new C1891310zCw(consumer, producerContext);
    }

    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    public final void onFetchCompletion(FetchState fetchState, int i) {
        ((C1891310zCw) fetchState).LJFF.run();
    }

    public static String LJ(String str, List list) {
        String value = null;
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (str.equalsIgnoreCase(header.getName())) {
                    value = header.getValue();
                }
            }
        }
        return value;
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public final void fetch(FetchState fetchState, NetworkFetcher.Callback callback) {
        C1891310zCw c1891310zCw = (C1891310zCw) fetchState;
        if (c1891310zCw != null) {
            try {
                InterfaceC1891440zD9 interfaceC1891440zD9 = (InterfaceC1891440zD9) LJI();
                if (interfaceC1891440zD9 != null && interfaceC1891440zD9.LIZIZ(c1891310zCw.getUri())) {
                    LIZIZ(c1891310zCw, callback);
                    return;
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LIZJ(c1891310zCw, callback, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[Catch: JSONException -> 0x0046, TryCatch #0 {JSONException -> 0x0046, blocks: (B:2:0x0000, B:5:0x000c, B:7:0x0012, B:9:0x001a, B:12:0x0022, B:14:0x0028, B:16:0x0030, B:19:0x0038, B:21:0x003e, B:23:0x0043, B:15:0x002d, B:8:0x0017), top: B:26:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[Catch: JSONException -> 0x0046, TryCatch #0 {JSONException -> 0x0046, blocks: (B:2:0x0000, B:5:0x000c, B:7:0x0012, B:9:0x001a, B:12:0x0022, B:14:0x0028, B:16:0x0030, B:19:0x0038, B:21:0x003e, B:23:0x0043, B:15:0x002d, B:8:0x0017), top: B:26:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(org.json.JSONObject r10, X.C1891310zCw r11) throws org.json.JSONException {
        /*
            long r1 = r11.LIZIZ     // Catch: org.json.JSONException -> L46
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "queue_time"
            r3 = -1
            if (r0 == 0) goto L17
            long r5 = r11.LIZ     // Catch: org.json.JSONException -> L46
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L17
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L46
            goto L1a
        L17:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L46
        L1a:
            long r1 = r11.LIZJ     // Catch: org.json.JSONException -> L46
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "fetch_time"
            if (r0 == 0) goto L2d
            long r5 = r11.LIZIZ     // Catch: org.json.JSONException -> L46
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L2d
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L46
            goto L30
        L2d:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L46
        L30:
            long r1 = r11.LIZJ     // Catch: org.json.JSONException -> L46
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "total_time"
            if (r0 == 0) goto L43
            long r5 = r11.LIZ     // Catch: org.json.JSONException -> L46
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L43
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L46
            return
        L43:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L46
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.net.FrescoTTNetFetcher.LJIIJJI(org.json.JSONObject, X.0zCw):void");
    }

    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    public final Map getExtraMap(FetchState fetchState, int i) throws JSONException {
        Map<String, String> customParam;
        C1891310zCw c1891310zCw = (C1891310zCw) fetchState;
        HashMap map = new HashMap(1);
        map.put("image_size", Integer.toString(i));
        map.put("hit_cdn_cache", c1891310zCw.LJ);
        map.put("x_response_cache", c1891310zCw.LJII);
        map.put("imagex_demotion", c1891310zCw.LJIIIIZZ);
        map.put("imagex_want_fmt", c1891310zCw.LJIIIZ);
        map.put("imagex_true_fmt", c1891310zCw.LJIIJ);
        map.put("imagex_consistency", c1891310zCw.LJIIJJI);
        map.put("x-imagex-extra", c1891310zCw.LJIIL);
        if (c1891310zCw.getContext() != null && c1891310zCw.getContext().getImageRequest() != null && (customParam = c1891310zCw.getContext().getImageRequest().getCustomParam()) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : customParam.keySet()) {
                    jSONObject.put(str, customParam.get(str));
                }
                map.put("customParam", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException unused) {
            }
        }
        if (c1891310zCw.getContext() != null) {
            map.put("is_prefetch_image", Boolean.toString(c1891310zCw.getContext().isPrefetch()));
        }
        return map;
    }

    public final void LIZIZ(C1891310zCw c1891310zCw, NetworkFetcher.Callback callback) {
        String str;
        c1891310zCw.LIZ = System.currentTimeMillis();
        Uri uri = c1891310zCw.getUri();
        if (uri == null) {
            return;
        }
        String string = uri.toString();
        if (StringUtils.isEmpty(string)) {
            return;
        }
        try {
            LinkedList linkedList = new LinkedList();
            if (c1891310zCw.LIZLLL > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bytes=");
                sb.append(c1891310zCw.LIZLLL);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                linkedList.add(new Header("Range", StringBuilderCache.release(sb)));
            }
            Map<String, String> httpHeader = c1891310zCw.getContext().getImageRequest().getHttpHeader();
            if (httpHeader == null) {
                httpHeader = new HashMap<>();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bytes=");
            sb2.append(c1891310zCw.LIZLLL);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            httpHeader.put("Range", StringBuilderCache.release(sb2));
            HashMap map = new HashMap();
            map.put("read:timeout", String.valueOf(RetryInterceptManager.LIZJ().LIZIZ(c1891310zCw.LJI)));
            map.put("task:connect_timeout", String.valueOf(RetryInterceptManager.LIZJ().LIZ(c1891310zCw.LJI)));
            map.put("task:retrycount", String.valueOf(c1891310zCw.LJI));
            map.put("task:priority", String.valueOf(c1891310zCw.getContext().getPriority()));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1891310zCw.getContext().getImageRequest().isPrefetch()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("task:prefetch", str);
            if (c1891310zCw.getBackupUris() != null && c1891310zCw.getBackupUris().size() > 0) {
                List<Uri> backupUris = c1891310zCw.getBackupUris();
                StringBuilder sb3 = new StringBuilder();
                for (int i = 0; i < backupUris.size(); i++) {
                    if (i == backupUris.size() - 1) {
                        if (backupUris.get(i) != null) {
                            sb3.append(backupUris.get(i));
                        }
                    } else if (backupUris.get(i) != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(backupUris.get(i));
                        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb3.append(StringBuilderCache.release(sb4));
                    }
                }
                map.put("task:backurl", sb3.toString());
            }
            C2370581HkD c2370581HkDLIZ = ((InterfaceC1891440zD9) LJI()).LIZ(string, httpHeader, map);
            HashMap map2 = new HashMap();
            if (C1889150z9S.isAddMDLCancel()) {
                c1891310zCw.getContext().addCallbacks(new C1891390zD4(this, c2370581HkDLIZ));
            }
            c2370581HkDLIZ.LIZ(new C1891360zD1(this, map2, c1891310zCw, jCurrentTimeMillis, string, callback));
        } catch (Throwable th) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("fetchWithMDL: t = ");
            sb5.append(th);
            FLog.d("FrescoTTNetFetcher", StringBuilderCache.release(sb5));
        }
    }

    public static void LJIIJ(C1891310zCw c1891310zCw, boolean z, long j) {
        if (LJFF(c1891310zCw) == 1) {
            if (C2177151A2k.LJFF == null) {
                synchronized (C2177151A2k.LJ) {
                    if (C2177151A2k.LJFF == null) {
                        C2177151A2k.LJFF = new C2177151A2k();
                    }
                }
            }
            C2177151A2k.LJFF.LIZIZ(j, c1891310zCw.getUri().toString(), z, true);
            return;
        }
        if (LJFF(c1891310zCw) == 0) {
            C2177151A2k.LIZ().LIZIZ(j, c1891310zCw.getUri().toString(), z, false);
        }
    }

    public static void LJIIIIZZ(SsResponse ssResponse, String str, C1891310zCw c1891310zCw) {
        List<Header> listHeaders;
        String str2;
        String[] strArrSplit;
        String strReplace;
        Rect rectUnflattenFromString;
        c1891310zCw.LJ = "0";
        String[] strArr = {"X-Cache", "X-Cache-new", "X-Cache-Status", "via", "X-Via-Ucdn", "X-Cache-Lookup", "X-Response-Cache", "Ctl-Cache-Status", "Via"};
        int i = 0;
        while (true) {
            listHeaders = null;
            if (i >= 9) {
                break;
            }
            listHeaders = ssResponse.raw().headers(strArr[i]);
            if (listHeaders != null && listHeaders.size() > 0) {
                break;
            } else {
                i++;
            }
        }
        if (!CollectionUtils.isEmpty(listHeaders)) {
            for (Header header : listHeaders) {
                if (header != null) {
                    String value = header.getValue();
                    if ((!TextUtils.isEmpty(value) && value.toLowerCase(Locale.US).contains("hit")) || ("Via".equals(header.getName()) && ("cHs f".equals(value) || "cRs f".equals(value)))) {
                        c1891310zCw.LJ = ProfileManager.VERSION;
                        break;
                    }
                }
            }
        } else {
            c1891310zCw.LJ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        try {
            Header firstHeader = ssResponse.raw().getFirstHeader("x-response-cache");
            if (firstHeader != null) {
                c1891310zCw.LJII = firstHeader.getValue();
            } else {
                c1891310zCw.LJII = "undefined";
            }
            String strLJ = LJ("X-Crop-Rs", ssResponse.headers());
            if (!TextUtils.isEmpty(strLJ) && (rectUnflattenFromString = Rect.unflattenFromString((strReplace = strLJ.replace("(", "").replace(")", "").replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, Constants.ACCEPT_TIME_SEPARATOR_SP).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, " ")))) != null && !rectUnflattenFromString.isEmpty() && rectUnflattenFromString.left >= 0 && rectUnflattenFromString.top >= 0) {
                HashMap map = new HashMap();
                map.put("regionToDecode", strReplace);
                c1891310zCw.setEncodeImageExtraInfo(map);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!TextUtils.isEmpty(str)) {
            synchronized (RetryInterceptManager.LIZJ()) {
            }
        }
        c1891310zCw.setNeedMd5(false);
        String strLJ2 = LJ("ImageX-Demotion", ssResponse.headers());
        if (strLJ2 == null) {
            strLJ2 = "undefined";
        }
        c1891310zCw.LJIIIIZZ = strLJ2;
        String strLJ3 = LJ("ImageX-Fmt", ssResponse.headers());
        if (strLJ3 != null && (strArrSplit = strLJ3.split("2")) != null && strArrSplit.length > 0) {
            c1891310zCw.LJIIIZ = strArrSplit[0];
            if (strArrSplit.length > 1) {
                c1891310zCw.LJIIJ = strArrSplit[1];
            } else {
                c1891310zCw.LJIIJ = "undefined";
            }
        } else {
            c1891310zCw.LJIIIZ = "undefined";
            c1891310zCw.LJIIJ = "undefined";
        }
        if (!"undefined".equals(c1891310zCw.LJIIIZ) && !"undefined".equals(c1891310zCw.LJIIJ)) {
            if (c1891310zCw.LJIIIZ.equalsIgnoreCase(c1891310zCw.LJIIJ)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c1891310zCw.LJIIJJI = str2;
        } else {
            c1891310zCw.LJIIJJI = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String strLJ4 = LJ("x-imagex-extra", ssResponse.headers());
        if (strLJ4 == null) {
            strLJ4 = "";
        }
        c1891310zCw.LJIIL = strLJ4;
    }

    public static void LJIIIZ(Map map, String str, C1891310zCw c1891310zCw) {
        String str2;
        String[] strArrSplit;
        String strReplace;
        Rect rectUnflattenFromString;
        c1891310zCw.LJ = "0";
        String[] strArr = {"X-Cache", "X-Cache-new", "X-Cache-Status", "via", "X-Via-Ucdn", "X-Cache-Lookup", "X-Response-Cache", "Ctl-Cache-Status", "Via"};
        int i = 0;
        while (true) {
            String str3 = (String) map.get(strArr[i]);
            if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.US).contains("hit")) {
                c1891310zCw.LJ = ProfileManager.VERSION;
                break;
            } else {
                i++;
                if (i >= 9) {
                    break;
                }
            }
        }
        try {
            String str4 = (String) map.get("X-Response-Cache");
            if (!TextUtils.isEmpty(str4)) {
                c1891310zCw.LJII = str4;
            } else {
                c1891310zCw.LJII = "undefined";
            }
            String str5 = (String) map.get("X-Crop-Rs");
            if (!TextUtils.isEmpty(str5) && (rectUnflattenFromString = Rect.unflattenFromString((strReplace = str5.replace("(", "").replace(")", "").replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, Constants.ACCEPT_TIME_SEPARATOR_SP).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, " ")))) != null && !rectUnflattenFromString.isEmpty() && rectUnflattenFromString.left >= 0 && rectUnflattenFromString.top >= 0) {
                HashMap map2 = new HashMap();
                map2.put("regionToDecode", strReplace);
                c1891310zCw.setEncodeImageExtraInfo(map2);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!TextUtils.isEmpty(str)) {
            synchronized (RetryInterceptManager.LIZJ()) {
            }
        }
        c1891310zCw.setNeedMd5(false);
        String str6 = (String) map.get("ImageX-Demotion");
        if (str6 == null) {
            str6 = "undefined";
        }
        c1891310zCw.LJIIIIZZ = str6;
        String str7 = (String) map.get("Imagex-Fmt");
        if (str7 != null && (strArrSplit = str7.split("2")) != null && strArrSplit.length > 0) {
            c1891310zCw.LJIIIZ = strArrSplit[0];
            if (strArrSplit.length > 1) {
                c1891310zCw.LJIIJ = strArrSplit[1];
            } else {
                c1891310zCw.LJIIJ = "undefined";
            }
        } else {
            c1891310zCw.LJIIIZ = "undefined";
            c1891310zCw.LJIIJ = "undefined";
        }
        if (!"undefined".equals(c1891310zCw.LJIIIZ) && !"undefined".equals(c1891310zCw.LJIIJ)) {
            if (c1891310zCw.LJIIIZ.equalsIgnoreCase(c1891310zCw.LJIIJ)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c1891310zCw.LJIIJJI = str2;
        } else {
            c1891310zCw.LJIIJJI = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str8 = (String) map.get("x-imagex-extra");
        if (TextUtils.isEmpty(str8)) {
            str8 = (String) map.get("X-Imagex-Extra");
        }
        if (str8 == null) {
            str8 = "";
        }
        c1891310zCw.LJIIL = str8;
    }

    public final void LIZJ(C1891310zCw c1891310zCw, NetworkFetcher.Callback callback, boolean z) {
        FetcherInterceptor interceptor;
        boolean z2;
        c1891310zCw.LIZ = System.currentTimeMillis();
        Uri uri = c1891310zCw.getUri();
        if (uri == null) {
            return;
        }
        FetcherInterceptorProvider fetcherInterceptorProvider = LIZJ;
        String urlKey = null;
        if (fetcherInterceptorProvider != null) {
            interceptor = fetcherInterceptorProvider.getInterceptor();
        } else {
            interceptor = null;
        }
        String string = uri.toString();
        if (interceptor != null) {
            string = interceptor.intercepterUrl(string);
        }
        if (StringUtils.isEmpty(string)) {
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(string, linkedHashMap);
            String strReplace = (String) url.first;
            if (z) {
                strReplace = strReplace.replace("http://", "https://");
            }
            String str = (String) url.second;
            synchronized (RetryInterceptManager.LIZJ()) {
            }
            IDownloadImage iDownloadImage = (IDownloadImage) RetrofitUtils.createSsService(strReplace, IDownloadImage.class);
            C1891510zDG c1891510zDG = new C1891510zDG(c1891310zCw.getBackupUris(), 0);
            LinkedList linkedList = new LinkedList();
            if (c1891310zCw.LIZLLL > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bytes=");
                sb.append(c1891310zCw.LIZLLL);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                linkedList.add(new Header("Range", StringBuilderCache.release(sb)));
            }
            if (c1891310zCw.getContext() != null && c1891310zCw.getContext().getImageRequest() != null) {
                ImageRequest imageRequest = c1891310zCw.getContext().getImageRequest();
                String publicKey = imageRequest.getPublicKey();
                urlKey = imageRequest.getUrlKey();
                if (!TextUtils.isEmpty(publicKey) && !TextUtils.isEmpty(urlKey)) {
                    String strLIZ = C465330I6m.LIZ(publicKey, urlKey);
                    if (!TextUtils.isEmpty(strLIZ)) {
                        linkedList.add(new Header("imagex-decrypt-key", strLIZ));
                    }
                }
            }
            try {
                throw new IllegalStateException("CloudControl must be initiated first");
            } catch (IllegalStateException unused) {
                Map<String, String> httpHeader = c1891310zCw.getContext().getImageRequest().getHttpHeader();
                if (httpHeader != null) {
                    for (Map.Entry<String, String> entry : httpHeader.entrySet()) {
                        linkedList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                }
                if (iDownloadImage != null) {
                    Call<TypedInput> callDownloadFileForNormal = iDownloadImage.downloadFileForNormal(false, -1, str, linkedHashMap, linkedList, c1891510zDG);
                    try {
                        c1891310zCw.getContext().addCallbacks(new C1891380zD3(this, callDownloadFileForNormal));
                        NetworkParams.CdnConnectionQualitySamplerHook cdnConnectionQualitySamplerHook = NetworkParams.getCdnConnectionQualitySamplerHook();
                        if (cdnConnectionQualitySamplerHook != null && cdnConnectionQualitySamplerHook.cdnShouldSampling(string)) {
                            CdnDeviceBandwidthSampler.getInstance().startSampling();
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        callDownloadFileForNormal.enqueue(new C1891320zCx(this, c1891310zCw, interceptor, urlKey, z, c1891510zDG, callback, z2, callDownloadFileForNormal));
                    } catch (Exception e) {
                        e = e;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void LJII(HttpRequestInfo httpRequestInfo, List list, RequestContext requestContext, Exception exc) {
        if (httpRequestInfo == null) {
            return;
        }
        try {
            if (!StringUtils.isEmpty(httpRequestInfo.remoteIp)) {
                return;
            }
            String value = null;
            if (list != null && list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Header header = (Header) it.next();
                    if ("x-snssdk.remoteaddr".equalsIgnoreCase(header.getName())) {
                        value = header.getValue();
                    }
                }
            }
            if (StringUtils.isEmpty(value) && requestContext != null) {
                value = requestContext.remoteIp;
            }
            if (StringUtils.isEmpty(value)) {
                value = "";
                if (exc != null) {
                    try {
                        String[] strArrSplit = exc.getMessage().split("\\|");
                        if (strArrSplit != null && strArrSplit.length >= 2) {
                            Logger.debug();
                            value = strArrSplit[0];
                        }
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
            if (StringUtils.isEmpty(value)) {
                return;
            }
            httpRequestInfo.remoteIp = value;
            T t2 = httpRequestInfo.reqContext;
            if (t2 != 0) {
                t2.remoteIp = value;
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void LIZ(C1891310zCw c1891310zCw, String str, boolean z, List list, long j) throws NumberFormatException {
        if (z) {
            return;
        }
        try {
            long j2 = Long.parseLong(LJ("X-Length", list));
            if (j2 != -1 && j != -1 && j2 != j) {
                RetryInterceptManager.LIZJ().LIZLLL();
            }
        } catch (Exception unused) {
        }
        String strLJ = LJ("Content-Type", list);
        if (TextUtils.isEmpty(strLJ) || !strLJ.contains("image")) {
            synchronized (RetryInterceptManager.LIZJ()) {
            }
        }
        String md5 = c1891310zCw.getMd5();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(md5) && !str.equals(md5)) {
            throw new RetryHttpsException("MD5 does not match！！");
        }
    }
}
