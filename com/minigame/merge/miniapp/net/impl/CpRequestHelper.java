package com.minigame.merge.miniapp.net.impl;

import X.C1C4L;
import X.C2228551C4c;
import X.C485620IuL;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.ToolUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CpRequestHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(351));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(350));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(64));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(352));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(349));

    public static boolean LJI() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LJIIIIZZ() {
        JSONObject jSONObject = (JSONObject) LIZJ.getValue();
        if (jSONObject != null) {
            return jSONObject.optBoolean("enable_http2");
        }
        return false;
    }

    @JvmStatic
    public static final String LJFF(BdpAppContext bdpAppContext) throws NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        JsRuntimeService jsRuntimeService;
        BaseBundleModel baseBundle;
        if (bdpAppContext == null || (jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)) == null || (baseBundle = jsRuntimeService.getBaseBundle()) == null || (currentVersionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) == null) {
            currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
        }
        String customUA = ToolUtils.getCustomUA(currentVersionInfo);
        Intrinsics.checkNotNullExpressionValue(customUA, "getCustomUA(info)");
        return customUA;
    }

    public static boolean LJII(String appId) {
        List<String> listOptListString;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Lazy lazy = LJ;
        JSONObject jSONObject = (JSONObject) lazy.getValue();
        if (jSONObject != null) {
            String string = Settings.BdpRequestCookieConfig.BLOCK_LIST.toString();
            Intrinsics.checkNotNullExpressionValue(string, "BLOCK_LIST.toString()");
            listOptListString = MiniAppSettingsHelper.optListString(jSONObject, string);
        } else {
            listOptListString = null;
        }
        if (listOptListString != null && listOptListString.contains(appId)) {
            return false;
        }
        JSONObject jSONObject2 = (JSONObject) lazy.getValue();
        if (jSONObject2 == null) {
            return true;
        }
        return jSONObject2.optBoolean(Settings.BdpRequestCookieConfig.ENABLE_APPEND_COOKIE.toString(), true);
    }

    @JvmStatic
    public static final String LJ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        String version = appContext.getAppInfo().getVersion();
        StringBuilder sb = new StringBuilder();
        sb.append(AppbrandConstant.OpenApi.getInst().getRequestRefere());
        if (appId != null && version != null) {
            sb.append("?appid=");
            sb.append(appId);
            sb.append("&version=");
            sb.append(version);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "referer.toString()");
        return string;
    }

    public static Map LJIIJ(String str) {
        HashMap map = new HashMap();
        for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{";"}, false, 0, 6, (Object) null)) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                String strSubstring = str2.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string = StringsKt__StringsKt.trim((CharSequence) strSubstring).toString();
                String strSubstring2 = str2.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                map.put(string, StringsKt__StringsKt.trim((CharSequence) strSubstring2).toString());
            }
        }
        return map;
    }

    @JvmStatic
    public static final JSONObject LIZLLL(BdpNetworkMetric metric) throws JSONException {
        Intrinsics.checkNotNullParameter(metric, "metric");
        String str = metric.estimateNetType;
        int i = 0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -284840886) {
                if (iHashCode != 1653) {
                    if (iHashCode != 1684) {
                        if (iHashCode != 1715) {
                            if (iHashCode != 3387192) {
                                if (iHashCode == 3649301 && str.equals("wifi")) {
                                    i = 6;
                                }
                            } else if (str.equals("none")) {
                                i = 1;
                            }
                        } else if (str.equals("4g")) {
                            i = 5;
                        }
                    } else if (str.equals("3g")) {
                        i = 4;
                    }
                } else if (str.equals("2g")) {
                    i = 3;
                }
            } else {
                str.equals("unknown");
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fetchStart", metric.requestStart);
            jSONObject.put("domainLookupStart", RangesKt___RangesKt.coerceAtLeast(metric.domainLookupStart, metric.requestStart));
            jSONObject.put("domainLookupEnd", RangesKt___RangesKt.coerceAtLeast(metric.domainLookupEnd, metric.requestStart));
            jSONObject.put("connectStart", RangesKt___RangesKt.coerceAtLeast(metric.connectStart, metric.requestStart));
            jSONObject.put("connectEnd", RangesKt___RangesKt.coerceAtLeast(metric.connectEnd, metric.requestStart));
            jSONObject.put("SSLconnectionStart", metric.sslConnectionStart);
            jSONObject.put("SSLconnectionEnd", metric.sslConnectionEnd);
            jSONObject.put("requestStart", metric.requestStart);
            jSONObject.put("requestEnd", metric.requestEnd);
            jSONObject.put("responseStart", metric.responseStart);
            jSONObject.put("responseEnd", metric.responseEnd);
            jSONObject.put("rtt", metric.rtt);
            jSONObject.put("estimateNetType", i);
            jSONObject.put("throughputKbps", metric.throughputKbps);
            jSONObject.put("peerIP", metric.peerIP);
            jSONObject.put("port", metric.port);
            jSONObject.put("socketReused", metric.socketReused);
            jSONObject.put("sentBytesCount", metric.sentBytesCount);
            jSONObject.put("receivedBytesCount", metric.receivedBytesCount);
            jSONObject.put("protocol", metric.protocol);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ne.im.cpr", "burepro", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static RequestHeaders LIZIZ(BdpNetHeaders headers, int i) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        HashMap map = new HashMap();
        for (BdpNetHeaders.Header header : headers.getHeaderList()) {
            String str = (String) map.get(header.getName());
            if (str != null && str.length() != 0) {
                String name = header.getName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(',');
                sb.append(header.getValue());
                map.put(name, StringBuilderCache.release(sb));
            } else {
                map.put(header.getName(), header.getValue());
            }
        }
        if (map.isEmpty() && i >= 400) {
            map.put("code", String.valueOf(i));
        }
        return new RequestHeaders(map);
    }

    public static String LIZ(BdpAppContext appContext, String url) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(url, "url");
        String appId = appContext.getAppInfo().getAppId();
        JSONObject jSONObject = (JSONObject) LIZLLL.getValue();
        if (jSONObject != null) {
            String string = Settings.TmaProxyList.APP_LIST.toString();
            Intrinsics.checkNotNullExpressionValue(string, "APP_LIST.toString()");
            List<String> listOptListString = MiniAppSettingsHelper.optListString(jSONObject, string);
            if (listOptListString != null && CollectionsKt___CollectionsKt.contains(listOptListString, appId)) {
                Uri uri = Uri.parse(url);
                DeviceInfoService deviceInfoService = (DeviceInfoService) appContext.getService(DeviceInfoService.class);
                HostInfoService hostInfoService = (HostInfoService) appContext.getService(HostInfoService.class);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (uri.getQueryParameter("device_id") == null) {
                    builderBuildUpon.appendQueryParameter("device_id", deviceInfoService.getRealtimeDeviceInfo().getDeviceId());
                }
                if (uri.getQueryParameter("aid") == null) {
                    builderBuildUpon.appendQueryParameter("aid", hostInfoService.getRegularHostAppInfo().getAppId());
                }
                String string2 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "uri.buildUpon().apply {\n…     }.build().toString()");
                return string2;
            }
        }
        return url;
    }

    @JvmStatic
    public static final JSONObject LIZJ(Context context, String netLib, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(netLib, "netLib");
        JSONObject jSONObjectPut = new JSONObject().put("isNetAvailable", NetUtil.isNetworkAvailable(context) ? 1 : 0).put("netLib", netLib).put("protocol", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …put(\"protocol\", protocol)");
        return jSONObjectPut;
    }

    public static String LJIIIZ(Context context, String appId, String url, List list, boolean z, boolean z2, boolean z3) {
        boolean z4;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        if (list != null && !list.isEmpty()) {
            z4 = false;
        } else {
            z4 = true;
        }
        String domainCookie = null;
        if (z4 && !z && !z3 && !z2) {
            return null;
        }
        HashMap map = new HashMap();
        if (z2) {
            MiniAppCookieJar miniAppCookieJarLIZ = C1C4L.LIZ(context, appId);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Uri uri = Uri.parse(url);
                MiniAppCookieStore miniAppCookieStore = (MiniAppCookieStore) miniAppCookieJarLIZ.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                List<C2228551C4c> listLIZ = miniAppCookieStore.LIZ(uri);
                MiniAppCookieJar.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_get");
                Iterator it = ((ArrayList) listLIZ).iterator();
                while (it.hasNext()) {
                    C2228551C4c c2228551C4c = (C2228551C4c) it.next();
                    map.put(c2228551C4c.LIZ, c2228551C4c.LIZIZ);
                }
            } catch (Throwable th) {
                MiniAppCookieJar.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_get");
                throw th;
            }
        }
        if (z) {
            try {
                domainCookie = C485620IuL.LIZLLL().getDomainCookie(url);
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "gdomcoo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("getDomainCookie ipc fail", e);
            }
            if (domainCookie != null) {
                for (Map.Entry entry : ((HashMap) LJIIJ(domainCookie)).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (z3 && (strLIZIZ = C485620IuL.LIZIZ()) != null) {
            for (Map.Entry entry2 : ((HashMap) LJIIJ(strLIZIZ)).entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                for (Map.Entry entry3 : ((HashMap) LJIIJ((String) it2.next())).entrySet()) {
                    map.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry4 : map.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry4.getKey());
            sb.append('=');
            sb.append((String) entry4.getValue());
            arrayList.add(StringBuilderCache.release(sb));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, null, 62, null);
    }
}
