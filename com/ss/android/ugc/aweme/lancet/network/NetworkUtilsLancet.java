package com.ss.android.ugc.aweme.lancet.network;

import X.C1232530i4O;
import X.C1241500iIr;
import X.C1259950imc;
import X.C1269840j2Z;
import X.C1290670jaA;
import X.C1292650jdM;
import X.C789040UqZ;
import X.C826310WMw;
import X.C997103oM;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.experiment.ALogControlOptAB;
import com.ss.android.ugc.aweme.experiment.BootFeedRequestBlockExp;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayNetworkAB;
import com.ss.android.ugc.aweme.feed.experiment.NetCookieSetSyncOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.network.NetworkUtilsLancet;
import com.ss.android.ugc.aweme.services.ApiMonitorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ttnet.org.chromium.net.UrlResponseInfo;
import com.ttnet.org.chromium.net.impl.UrlRequestBuilderImpl;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class NetworkUtilsLancet {
    public static boolean isCronetUnsupportedABI() {
        return false;
    }

    public static /* synthetic */ void lambda$statParseEnd$4() {
    }

    public static /* synthetic */ void lambda$statParseStart$1() {
    }

    public static /* synthetic */ void lambda$statParseEnd$3() {
        C789040UqZ.LIZIZ("video_tab_parse_duration");
        C789040UqZ.LIZ("video_tab_parse_to_ui");
    }

    public List<Map.Entry<String, String>> getAllHeadersAsList() {
        Object field = This.getField("mResponseHeadersList");
        if (field != null) {
            return (List) field;
        }
        ArrayList arrayList = new ArrayList();
        UrlResponseInfo urlResponseInfo = (UrlResponseInfo) This.getField("mResponseInfo");
        if (urlResponseInfo == null) {
            return null;
        }
        Iterator<Map.Entry<String, String>> it = urlResponseInfo.getAllHeadersAsList().iterator();
        while (it.hasNext()) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void setCookieMgrInited(boolean z) {
        Origin.callVoid();
        if (z) {
            C997103oM.LIZ.LJI("feed_network_init_cookie_duration", false);
        }
    }

    public static /* synthetic */ CallResult lambda$statParseEnd$5(CallScope callScope) {
        callScope.on(5, new Runnable() { // from class: X.0jdS
            @Override // java.lang.Runnable
            public final void run() {
                NetworkUtilsLancet.lambda$statParseEnd$3();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0jdT
            @Override // java.lang.Runnable
            public final void run() {
                NetworkUtilsLancet.lambda$statParseEnd$4();
            }
        });
    }

    public static /* synthetic */ void lambda$statParseStart$0(Request request) {
        if (getFeedRequestVersion(request) != -1) {
            C789040UqZ.LIZIZ("video_tab_feed_network_duration");
            C789040UqZ.LIZ("video_tab_parse_duration");
        }
    }

    public static int getFeedRequestVersion(Request request) {
        if (request == null) {
            return -1;
        }
        String path = request.getPath();
        if (TextUtils.isEmpty(path)) {
            return -1;
        }
        if (path.contains("/aweme/v1/feed/")) {
            return 1;
        }
        if (!path.contains("/aweme/v2/feed/")) {
            return -1;
        }
        return 2;
    }

    public Response executeCall(SsCall ssCall) throws Exception {
        Request request = (Request) This.getField("mOriginalRequest");
        statNetworkStart(request);
        try {
            return (Response) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.net25", "execal", "java/lang/Exception", ProfileManager.VERSION);
            if (request != null) {
                C1292650jdM c1292650jdM = C1292650jdM.LIZ;
                C1292650jdM.LIZ(request, e);
            }
            throw e;
        }
    }

    public static void statNetworkStart(Request request) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        if ((c1259950imc.LJ || (!C1241500iIr.LIZ)) && C1290670jaA.LIZ(request)) {
            if (c1259950imc.LJ) {
                System.currentTimeMillis();
                c1259950imc.LJI("feed_request_to_network", true);
                c1259950imc.LJI("feed_boot_to_network", false);
                if (!c1259950imc.LJIIIZ("feed_network_duration")) {
                    c1259950imc.LIZLLL("feed_network_duration", true);
                }
                if (c1259950imc.LJIIIZ("feed_init_ttnet_end_to_network")) {
                    c1259950imc.LJI("feed_init_ttnet_end_to_network", false);
                }
                c1259950imc.LIZLLL("feed_network_to_ensure_main_interceptor", false);
            }
            if (!C1241500iIr.LIZ) {
                C1241500iIr.LJ("feed_request_to_network");
                C1241500iIr.LJ("feed_boot_to_network");
                C1241500iIr.LIZIZ("feed_network_duration");
            }
        }
    }

    public SsCall createRawCall(Request request) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SsCall ssCall = (SsCall) Origin.call();
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ && getFeedRequestVersion(request) != -1) {
            c1259950imc.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_create_sslcall");
        }
        if (!((Boolean) ALogControlOptAB.LIZ.getValue()).booleanValue()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createRawCall: start for->");
                sb.append(request.getUrl());
                CrashlyticsWrapper.log(3, "API_URL", StringBuilderCache.release(sb));
                return ssCall;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.net25", "cracal", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return ssCall;
    }

    public static /* synthetic */ CallResult lambda$statParseStart$2(final Request request, CallScope callScope) {
        callScope.on(5, new Runnable() { // from class: X.0jdQ
            @Override // java.lang.Runnable
            public final void run() {
                NetworkUtilsLancet.lambda$statParseStart$0(request);
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0jdU
            @Override // java.lang.Runnable
            public final void run() {
                NetworkUtilsLancet.lambda$statParseStart$1();
            }
        });
    }

    public UrlRequestBuilderImpl addHeader(String str, String str2) {
        UrlRequestBuilderImpl urlRequestBuilderImpl = (UrlRequestBuilderImpl) Origin.call();
        if ("Accept-Encoding".equalsIgnoreCase(str)) {
            ((ArrayList) This.getField("mRequestHeaders")).add(Pair.create(str, str2));
        }
        return urlRequestBuilderImpl;
    }

    public SsResponse parseResponse(Response response, RetrofitMetrics retrofitMetrics) {
        Request request = (Request) This.getField("mOriginalRequest");
        boolean z = C997103oM.LIZ.LJ;
        boolean z2 = !C1241500iIr.LIZ;
        statParseStart(request, z, z2);
        try {
            SsResponse<?> ssResponse = (SsResponse) Origin.call();
            statParseEnd(request, z, z2);
            if (request != null) {
                ApiMonitorService.Companion.getInstance().addALog(request.getUrl(), ssResponse);
            }
            return ssResponse;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.n.net25", "pares1", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof ApiServerException) && response != null && th.getErrorCode() == 8) {
                TTTokenMonitor.LJII(response.getUrl(), response.getHeaders(), AccountProxyService.userService().isLogin());
            }
            throw th;
        }
    }

    public void setCookie(String str, String str2) {
        String cookie;
        IECMallBootService iECMallBootServiceLJI;
        Origin.callVoid();
        if (NetCookieSetSyncOptExp.LIZ()) {
            return;
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
            iECMallBootServiceLJI.LJFF(str);
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !cookie.equals(C826310WMw.LIZ())) {
            C826310WMw.LIZIZ(cookie);
        }
    }

    public static void tryInitCookieManager(Context context, boolean z, boolean z2) {
        C997103oM.LIZ.LIZLLL("feed_network_init_cookie_duration", false);
        Origin.callVoid();
    }

    public void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && Looper.myLooper() != null) {
            IECMallBootService iECMallBootServiceLJI = ECMallBootService.LJI();
            if (iECMallBootServiceLJI != null && iECMallBootServiceLJI.LIZJ(str, str2, valueCallback)) {
                return;
            }
            if (C1232530i4O.LIZ()) {
                SetCookieCallbackLancet.setCookie(str, str2, valueCallback);
                return;
            }
        }
        Origin.callVoid();
    }

    public static void statParseEnd(Request request, boolean z, boolean z2) {
        if ((z || z2) && !C1269840j2Z.LIZIZ && !C1269840j2Z.LIZ && getFeedRequestVersion(request) != -1) {
            if (z) {
                C1259950imc c1259950imc = C997103oM.LIZ;
                boolean zLJIIIZ = c1259950imc.LJIIIZ("feed_parse_duration");
                boolean zLJIIJ = c1259950imc.LJIIJ("feed_parse_duration");
                if (zLJIIIZ && !zLJIIJ) {
                    c1259950imc.LJI("feed_parse_duration", true);
                }
                if (!c1259950imc.LJIIIZ("feed_parse_to_ui")) {
                    c1259950imc.LIZLLL("feed_parse_to_ui", true);
                }
                c1259950imc.LIZLLL("feed_net_api_to_feed_api", false);
            }
            if (z2) {
                C1241500iIr.LJ("feed_parse_duration");
                C1241500iIr.LIZIZ("feed_net_api_to_feed_api");
            }
            AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0jdR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetworkUtilsLancet.lambda$statParseEnd$5((CallScope) obj);
                }
            });
        }
    }

    public static void statParseStart(final Request request, boolean z, boolean z2) {
        if (z || z2) {
            if (!C1269840j2Z.LIZIZ && !C1269840j2Z.LIZ) {
                if (getFeedRequestVersion(request) != -1) {
                    Lazy lazy = FeedCacheDelayNetworkAB.LIZ;
                    BootFeedRequestBlockExp.LIZ();
                    if (FeedCacheDelayNetworkAB.LIZ() > 0 && FeedCacheDelayNetworkAB.LIZJ != 3 && FeedCacheDelayNetworkAB.LIZJ != 2) {
                        Object obj = FeedCacheDelayNetworkAB.LIZIZ;
                        synchronized (obj) {
                            int i = FeedCacheDelayNetworkAB.LIZJ;
                            FeedCacheDelayNetworkAB.LIZJ = 2;
                            if (i == 1) {
                                try {
                                    obj.wait(FeedCacheDelayNetworkAB.LIZ());
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.fee191", "wafecaplvi", "java/lang/InterruptedException", ProfileManager.VERSION);
                                }
                                FeedCacheDelayNetworkAB.LIZJ = 3;
                            }
                        }
                    }
                    if (z) {
                        C1259950imc c1259950imc = C997103oM.LIZ;
                        c1259950imc.LJI("feed_network_duration", true);
                        if (!c1259950imc.LJIIIZ("feed_parse_duration")) {
                            c1259950imc.LIZLLL("feed_parse_duration", true);
                        }
                    }
                    if (z2) {
                        C1241500iIr.LJ("feed_network_duration");
                        C1241500iIr.LIZIZ("feed_parse_duration");
                    }
                }
            } else {
                return;
            }
        }
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0jdP
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NetworkUtilsLancet.lambda$statParseStart$2(request, (CallScope) obj2);
            }
        });
    }
}
