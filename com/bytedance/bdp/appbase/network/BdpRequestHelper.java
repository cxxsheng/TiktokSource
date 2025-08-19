package com.bytedance.bdp.appbase.network;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpRequestHelper {
    public static final BdpRequestHelper INSTANCE = new BdpRequestHelper();
    public static final AtomicInteger ID_CREATOR = new AtomicInteger(0);
    public static final String[] mNetworkDisableDic = {"network not available", "network_not_available", "network_access_denied"};
    public static final String[] mDNSErrorDic = {"unknownhost", "no address associated with hostname", "unknownhostexception", "name_not_resolved"};
    public static final String[] mConnectTimeoutDic = {"timed_out", "timeout", "timedout", "timed out"};
    public static final String[] mConnectionErrorDic = {"exception in connect", "connect failed", "connection_failed", "connection_closed", "connection_reset", "connection_refused", "connection reset", "socket closed", "socket is closed"};
    public static final String[] mErrorNetworkChangedDic = {"network_changed", "network changed"};
    public static final String[] mSSLErrorDic = {"ssl_protocol_error"};
    public static final String[] mCertErrorDic = {"cert_authority_invalid", "cert_common_name_invalid", "ssl_client_auth_cert_needed", "cert_date_invalid"};
    public static final String[] mAbortedErrorDic = {"connection_aborted"};
    public static final String[] mCancelErrorDic = {"cancel"};
    public static final String[] mUrlErrorDic = {"unknown_url_scheme", "invalid_url", "address_unreachable"};
    public static final String[] mIOErrorDic = {"caused by java.io.interruptedioexception"};

    @JvmStatic
    public static final String getTTNetProtocol(int i) {
        switch (i) {
            case 1:
                return "http/1.1";
            case 2:
            case 3:
                return "spdy";
            case 4:
            case 6:
            case 7:
                return "h2";
            case 5:
                return "quic";
            case 8:
                return "http/0.9";
            case 9:
                return "http/1.0";
            default:
                return i != 5 ? (10 > i || i >= 28) ? "unknown" : "quic" : "quic";
        }
    }

    public final String buildNativeErrorMsg(int i) {
        if (i == -200) {
            return "native buffer exceed size limit";
        }
        if (i == -111) {
            return "url error";
        }
        if (i == -95) {
            return "Unexpected request usage, caught in CronetHttpURLConnection, caused by java.io.InterruptedIOException";
        }
        switch (i) {
            case -109:
                return "certificate error";
            case -108:
                return "interrupted";
            case -107:
                return "network changed";
            case -106:
                return "connection error";
            default:
                switch (i) {
                    case -104:
                        return "request time out";
                    case -103:
                        return "ssl error";
                    case -102:
                        return "dns error";
                    case -101:
                        return "network not available";
                    default:
                        return "other";
                }
        }
    }

    public final int generateRequestId() {
        return ID_CREATOR.incrementAndGet();
    }

    private final String getTimezoneOffset() {
        try {
            return String.valueOf(TimeZone.getDefault().getRawOffset() / 1000);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.bdp43", "gtim7off1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpRequestHelper", "getTimezoneOffsetError", e);
            return "";
        }
    }

    public final Map<String, String> getBdpCommonParams(BdpAppContext bdpAppContext) {
        IAppInfo appInfo;
        if (bdpAppContext != null) {
            appInfo = bdpAppContext.getAppInfo();
        } else {
            appInfo = null;
        }
        return getBdpCommonParams(appInfo);
    }

    public final Throwable realCause(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        int i = 0;
        Throwable cause = th;
        while (cause.getCause() != null) {
            cause = cause.getCause();
            Intrinsics.checkNotNull(cause);
            i++;
            if (i >= 4) {
                return th;
            }
        }
        return cause;
    }

    public final byte[] convertToBytes(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = content.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.bdp43", "con1tbyt1", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final boolean permitsRequestBody(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!requiresRequestBody(method) && !Intrinsics.areEqual(method, "OPTIONS") && !Intrinsics.areEqual(method, "DELETE") && !Intrinsics.areEqual(method, "PROPFIND") && !Intrinsics.areEqual(method, "MKCOL") && !Intrinsics.areEqual(method, "LOCK")) {
            return false;
        }
        return true;
    }

    public final boolean requiresRequestBody(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!Intrinsics.areEqual(method, "POST") && !Intrinsics.areEqual(method, "PUT") && !Intrinsics.areEqual(method, "PATCH") && !Intrinsics.areEqual(method, "PROPPATCH") && !Intrinsics.areEqual(method, "REPORT")) {
            return false;
        }
        return true;
    }

    public final int buildNativeErrorCode(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (isError(e, mNetworkDisableDic)) {
            return -101;
        }
        if (isError(e, mCancelErrorDic)) {
            return -110;
        }
        if (isError(e, mErrorNetworkChangedDic)) {
            return -107;
        }
        if (isException(e, OutOfMemoryError.class)) {
            return -200;
        }
        if (!isException(e, SocketTimeoutException.class) && !isError(e, mConnectTimeoutDic)) {
            if (!isException(e, UnknownHostException.class) && !isError(e, mDNSErrorDic)) {
                if (!isException(e, SSLException.class) && !isError(e, mSSLErrorDic)) {
                    if (isError(e, mCertErrorDic)) {
                        return -109;
                    }
                    if (!isError(e, mConnectionErrorDic) && !isException(e, ConnectException.class)) {
                        if (!isException(e, InterruptedException.class) && !isError(e, mAbortedErrorDic)) {
                            if (isError(e, mUrlErrorDic)) {
                                return -111;
                            }
                            if (isError(e, mIOErrorDic)) {
                                return -95;
                            }
                            return -1;
                        }
                        return -108;
                    }
                    return -106;
                }
                return -103;
            }
            return -102;
        }
        return -104;
    }

    public final Map<String, String> getBdpCommonParams(IAppInfo iAppInfo) throws UnsupportedEncodingException {
        String appId;
        String appId2;
        HashMap map = new HashMap();
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
        String appId3 = null;
        if (iAppInfo != null) {
            appId = iAppInfo.getAppId();
        } else {
            appId = null;
        }
        BdpUserInfo userInfo = bdpAccountService.getUserInfo(appId);
        if (iAppInfo != null) {
            appId2 = iAppInfo.getAppId();
        } else {
            appId2 = null;
        }
        String str = "";
        if (appId2 == null) {
            appId2 = "";
        }
        map.put("bdp-app-id", appId2);
        String it = userInfo.userId;
        if (it != null && it.length() != 0) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
        } else {
            it = "0";
        }
        map.put("bdp-uid", it);
        String str2 = userInfo.secUID;
        if (str2 != null) {
            str = str2;
        }
        map.put("bdp-sec-uid", str);
        map.put("bdp-os-name", "Android");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        map.put("bdp-device-manufacturer", MANUFACTURER);
        map.put("bdp-device-timezone-offset", getTimezoneOffset());
        String appId4 = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId4, "hostInfo.appId");
        map.put("bdp-aid", appId4);
        String versionCode = hostInfo.getVersionCode();
        Intrinsics.checkNotNullExpressionValue(versionCode, "hostInfo.versionCode");
        map.put("bdp-version-code", versionCode);
        BdpAppInfoUtil bdpAppInfoUtil = BdpAppInfoUtil.getInstance();
        if (iAppInfo != null) {
            appId3 = iAppInfo.getAppId();
        }
        String deviceId = bdpAppInfoUtil.getDeviceId(appId3);
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(appInfo?.getAppId())");
        map.put("bdp-did", deviceId);
        String devicePlatform = hostInfo.getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "hostInfo.devicePlatform");
        map.put("bdp-device-platform", devicePlatform);
        String strEncode = URLEncoder.encode(Build.MODEL, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(Build.MODEL, \"UTF-8\")");
        map.put("bdp-device-model", strEncode);
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "hostInfo.channel");
        map.put("bdp-channel", channel);
        String osVersion = hostInfo.getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "hostInfo.osVersion");
        map.put("bdp-os-version", osVersion);
        return map;
    }

    @JvmStatic
    public static final List<String> optListString(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArrayOptJSONArray.optString(i));
        }
        return arrayList;
    }

    public final File getHttpCacheDir(Context context, String cacheId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TT/http_cache/");
        sb.append(cacheId);
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, StringBuilderCache.release(sb));
    }

    public final boolean isException(Throwable th, Class<?> cls) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(cls, "cls");
        int i = 0;
        while (!cls.isInstance(th)) {
            th = th.getCause();
            i++;
            if (i >= 4 || th == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isError(java.lang.Throwable r11, java.lang.String[] r12) {
        /*
            r10 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "errorDic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r3 = r11.getMessage()
            java.lang.String r2 = "toLowerCase(...)"
            r6 = 0
            if (r3 == 0) goto L42
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r4 = r3.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            java.lang.String r0 = ">> ["
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r0)
            r8 = 6
            r9 = 0
            r7 = r6
            kotlin.Pair r0 = kotlin.text.StringsKt.findAnyOf$default(r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L3c:
            java.lang.CharSequence r5 = r4.subSequence(r6, r0)
            if (r5 != 0) goto L4f
        L42:
            java.lang.String r0 = r11.getMessage()
            if (r0 == 0) goto L67
            java.lang.String r5 = r0.toLowerCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
        L4f:
            int r4 = r12.length
            r3 = 0
        L51:
            if (r3 >= r4) goto L67
            r2 = r12[r3]
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r2, r6, r1, r0)
            if (r0 == 0) goto L5f
            r0 = 1
            return r0
        L5f:
            int r3 = r3 + 1
            goto L51
        L62:
            int r0 = r4.length()
            goto L3c
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.network.BdpRequestHelper.isError(java.lang.Throwable, java.lang.String[]):boolean");
    }

    public final BdpNetResponse buildNativeErrorResponse(String url, int i, String errorMsg, BdpRequestType libType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(libType, "libType");
        return new BdpNetResponse(i, errorMsg, url, BdpNetHeaders.Companion.getEmpty(), null, new Exception(errorMsg), libType, new BdpNetworkMetric(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[Catch: JSONException -> 0x014e, TryCatch #1 {JSONException -> 0x014e, blocks: (B:4:0x0023, B:6:0x002e, B:8:0x0035, B:10:0x003d, B:11:0x0043, B:13:0x0049, B:16:0x0054, B:19:0x006d, B:23:0x0079, B:24:0x0091, B:26:0x009d, B:27:0x00a3, B:33:0x00b1, B:35:0x00b7, B:38:0x00c0, B:40:0x00c6, B:43:0x00d0, B:45:0x00d6, B:46:0x00dc, B:48:0x00e4, B:49:0x00ea, B:51:0x00f2, B:52:0x00fc, B:54:0x0102, B:55:0x0108, B:57:0x0112, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:5:0x0029), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6 A[Catch: JSONException -> 0x014e, TryCatch #1 {JSONException -> 0x014e, blocks: (B:4:0x0023, B:6:0x002e, B:8:0x0035, B:10:0x003d, B:11:0x0043, B:13:0x0049, B:16:0x0054, B:19:0x006d, B:23:0x0079, B:24:0x0091, B:26:0x009d, B:27:0x00a3, B:33:0x00b1, B:35:0x00b7, B:38:0x00c0, B:40:0x00c6, B:43:0x00d0, B:45:0x00d6, B:46:0x00dc, B:48:0x00e4, B:49:0x00ea, B:51:0x00f2, B:52:0x00fc, B:54:0x0102, B:55:0x0108, B:57:0x0112, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:5:0x0029), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4 A[Catch: JSONException -> 0x014e, TryCatch #1 {JSONException -> 0x014e, blocks: (B:4:0x0023, B:6:0x002e, B:8:0x0035, B:10:0x003d, B:11:0x0043, B:13:0x0049, B:16:0x0054, B:19:0x006d, B:23:0x0079, B:24:0x0091, B:26:0x009d, B:27:0x00a3, B:33:0x00b1, B:35:0x00b7, B:38:0x00c0, B:40:0x00c6, B:43:0x00d0, B:45:0x00d6, B:46:0x00dc, B:48:0x00e4, B:49:0x00ea, B:51:0x00f2, B:52:0x00fc, B:54:0x0102, B:55:0x0108, B:57:0x0112, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:5:0x0029), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2 A[Catch: JSONException -> 0x014e, TryCatch #1 {JSONException -> 0x014e, blocks: (B:4:0x0023, B:6:0x002e, B:8:0x0035, B:10:0x003d, B:11:0x0043, B:13:0x0049, B:16:0x0054, B:19:0x006d, B:23:0x0079, B:24:0x0091, B:26:0x009d, B:27:0x00a3, B:33:0x00b1, B:35:0x00b7, B:38:0x00c0, B:40:0x00c6, B:43:0x00d0, B:45:0x00d6, B:46:0x00dc, B:48:0x00e4, B:49:0x00ea, B:51:0x00f2, B:52:0x00fc, B:54:0x0102, B:55:0x0108, B:57:0x0112, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:5:0x0029), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102 A[Catch: JSONException -> 0x014e, TryCatch #1 {JSONException -> 0x014e, blocks: (B:4:0x0023, B:6:0x002e, B:8:0x0035, B:10:0x003d, B:11:0x0043, B:13:0x0049, B:16:0x0054, B:19:0x006d, B:23:0x0079, B:24:0x0091, B:26:0x009d, B:27:0x00a3, B:33:0x00b1, B:35:0x00b7, B:38:0x00c0, B:40:0x00c6, B:43:0x00d0, B:45:0x00d6, B:46:0x00dc, B:48:0x00e4, B:49:0x00ea, B:51:0x00f2, B:52:0x00fc, B:54:0x0102, B:55:0x0108, B:57:0x0112, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:5:0x0029), top: B:78:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void reportNetworkEvent(java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.Throwable r40) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.network.BdpRequestHelper.reportNetworkEvent(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.Throwable):void");
    }
}
