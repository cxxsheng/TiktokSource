package com.ss.android.common.util;

import X.C1267970izY;
import X.C1271640j5T;
import X.C1281090jKi;
import X.C1292900jdl;
import X.C1440650nU4;
import X.C1A6Q;
import X.C1A6S;
import X.C1A6T;
import X.C1A6V;
import X.C1A6W;
import X.C1A6Y;
import X.C1A6Z;
import X.C2177201A2p;
import X.C2376851HuK;
import X.C2376871HuM;
import X.C464010I1k;
import X.C603502Gw;
import X.InterfaceC1234240i79;
import X.InterfaceC1234250i7A;
import X.InterfaceC1234260i7B;
import X.InterfaceC1271650j5U;
import X.InterfaceC1277660jFB;
import X.InterfaceC2178151A6g;
import X.InterfaceC444190HNe;
import X.InterfaceC464020I1l;
import X.InterfaceC603602Gx;
import X.InterfaceC972540bJ3;
import Y.ARunnableS167S0000000_45;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lancet.refact.ServerClockTimeInvoker;
import com.ss.android.ugc.aweme.legoImp.configservice.NetworkUtilsConfigServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.client.RedirectHandler;
import org.apache.http.params.HttpParams;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class NetworkUtils {
    public static int isForceHttps;
    public static volatile boolean mAllowKeepAlive;
    public static volatile long mLocalTime;
    public static volatile long mServerTime;
    public static InterfaceC1234250i7A sApiInterceptor;
    public static InterfaceC1234240i79 sApiLibSelector;
    public static InterfaceC464020I1l sApiProcessHook;
    public static Context sAppContext;
    public static InterfaceC444190HNe sCommandListener;
    public static final AtomicInteger sCommandListenerLock;
    public static volatile boolean sHasRebuildSsl;
    public static InterfaceC1271650j5U sMonitorProcessHook;
    public static ArrayList<String> sNoHttpWhiteList;
    public static volatile InterfaceC1234260i7B sServerTimeFromResponse;
    public static String sShareCookieHost;
    public static volatile int sUseDnsMapping;
    public static INetworkUtilsConfigService service;
    public static final Object sCookieLock = new Object();
    public static volatile boolean sCookieMgrInited = false;
    public static final AtomicInteger sApiProcessHookLock = new AtomicInteger(0);
    public static String sUserAgent = null;
    public static final AtomicInteger sUserAgentLock = new AtomicInteger(0);
    public static final AtomicInteger sAppContextLock = new AtomicInteger(0);

    public static String filterUrl(String str) {
        return str;
    }

    public static InterfaceC1234250i7A getApiRequestInterceptor() {
        return null;
    }

    public static List<String> getShareCookie(CookieManager cookieManager, String str) {
        return null;
    }

    public static List<String> getShareCookieHostList(String str) {
        return null;
    }

    public static void handleTimeStampFromResponse(String str) {
    }

    public static void setApiLibrarySelector(InterfaceC1234240i79 interfaceC1234240i79) {
    }

    public static void setApiRequestInterceptor(InterfaceC1234250i7A interfaceC1234250i7A) {
    }

    public static void setServerTimeFromResponse(InterfaceC1234260i7B interfaceC1234260i7B) {
    }

    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static boolean getAllowKeepAlive() {
        return mAllowKeepAlive;
    }

    public static boolean getHasRebuildSsl() {
        return sHasRebuildSsl;
    }

    public static int getIsForceHttps() {
        return isForceHttps;
    }

    public static String getShareCookieHost() {
        return sShareCookieHost;
    }

    public static String executeGet(int i, int i2, String str, int i3, int i4) {
        return executeGet(i, i2, str, true, true, (List<C1A6Y>) null, (C1292900jdl) null, true);
    }

    public static String executeGet(int i, String str, int i2, int i3) {
        return executeGet(0, i, str, true, true, (List<C1A6Y>) null, (C1292900jdl) null, true);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<C1A6Y> list, C1292900jdl c1292900jdl, boolean z3) {
        return executeGet(i, i2, str, z, z2, list, c1292900jdl, z3, null);
    }

    public static String executeGet(int i, int i2, String str, List<C2376871HuM> list) {
        return executeGet(i, i2, str, true, true, list);
    }

    public static String executeGet(int i, String str, List<C2376871HuM> list) {
        return executeGet(0, i, str, true, true, list);
    }

    public static String executeGet(int i, int i2, String str, int i3, int i4, List<C2376871HuM> list) {
        return executeGet(i, i2, str, true, true, null, null, true, list);
    }

    public static String executeGet(int i, String str, int i2, int i3, List<C2376871HuM> list) {
        return executeGet(0, i, str, true, true, null, null, true, list);
    }

    public static String executeGet(int i, int i2, String str, boolean z, List<C2376871HuM> list) {
        return executeGet(i, i2, str, z, true, list);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<C2376871HuM> list) {
        return executeGet(i, i2, str, z, z2, null, null, true, list);
    }

    public static String executeGet(int i, String str, boolean z, List<C2376871HuM> list) {
        return executeGet(0, i, str, z, true, list);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<C1A6Y> list, C1292900jdl c1292900jdl, boolean z3, List<C2376871HuM> list2) {
        try {
            filterUrl(str);
            return executeGetRetry(i, i2, addGetRetryCountParam(str, "no_retry"), z, list, c1292900jdl, z3, list2, z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "exeg", "java/lang/Exception", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(str) && str.startsWith("https") && ((e instanceof SSLException) || (e instanceof GeneralSecurityException))) {
                if (!isHitWhiteList(str)) {
                    return executeGetRetry(i, i2, addGetRetryCountParam(str, "retry_http"), z, list, c1292900jdl, z3, list2, z2);
                }
                filterUrl(str);
                return executeGetRetry(i, i2, addGetRetryCountParam(str, "first_retry"), z, list, c1292900jdl, z3, list2, z2);
            }
            filterUrl(str);
            return executeGetRetry(i, i2, addGetRetryCountParam(str, "first_retry"), z, list, c1292900jdl, z3, list2, z2);
        }
    }

    public static String executePost(String str, JSONObject jSONObject, String str2, List<C1A6Y> list) throws JSONException {
        if (str2 != null && str2.startsWith("application/json")) {
            return executePost(-1, str, jSONObject == null ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"), CompressType.GZIP, str2, list);
        }
        ArrayList arrayList = new ArrayList();
        jsonObjectToBasicNameValuePairs(arrayList, jSONObject, "");
        return executePost(0, 0, str, arrayList, (InterfaceC2178151A6g[]) null, list);
    }

    public static String executePost(int i, String str, byte[] bArr, CompressType compressType, String str2, List<C1A6Y> list) {
        if (str == null) {
            return null;
        }
        return execute("post", i, addCommonParams(str, true), bArr, compressType, str2, list);
    }

    public static String executePost(int i, int i2, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        filterUrl(str);
        try {
            return executePostRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(null, "no_retry"), true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "exepo", "java/lang/Exception", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(str) && str.startsWith("https") && ((e instanceof SSLException) || (e instanceof GeneralSecurityException))) {
                return executePostRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(null, "retry_http"), false);
            }
            filterUrl(str);
            return executePostRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(null, "first_retry"), false);
        }
    }

    public static String executePost(int i, int i2, String str, byte[] bArr, CompressType compressType, String str2) throws IOException {
        String str3;
        filterUrl(str);
        if (str == null) {
            return null;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (CompressType.GZIP == compressType) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
                str3 = "gzip";
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.uti.net4", "exepo", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                } finally {
                    gZIPOutputStream.close();
                }
            }
        } else if (CompressType.DEFLATER == compressType && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            bArr = byteArrayOutputStream2.toByteArray();
            str3 = "deflate";
        } else {
            str3 = null;
        }
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q != null) {
            return c1a6q.LJIIJ(i, i2, str, bArr, str3, str2);
        }
        return null;
    }

    public static boolean getUseDnsMapping() {
        if (sUseDnsMapping > 0) {
            return true;
        }
        return false;
    }

    public static int getServerTime() {
        return ServerClockTimeInvoker.createIServerClockTimeInvokerbyMonsterPlugin(false).invokeGetServerTime();
    }

    public static long getServerTimeMs() {
        return ServerClockTimeInvoker.createIServerClockTimeInvokerbyMonsterPlugin(false).invokeGetServerTimeMs();
    }

    public static /* synthetic */ void lambda$getApiProcessHook$3() {
        INetworkUtilsConfigService iNetworkUtilsConfigService = service;
        if (iNetworkUtilsConfigService != null) {
            sApiProcessHook = iNetworkUtilsConfigService.LIZ();
        }
    }

    public static /* synthetic */ void lambda$getAppContext$1() {
        INetworkUtilsConfigService iNetworkUtilsConfigService = service;
        if (iNetworkUtilsConfigService != null) {
            sAppContext = iNetworkUtilsConfigService.getAppContext();
        }
    }

    public static /* synthetic */ void lambda$getCommandListener$0() {
        INetworkUtilsConfigService iNetworkUtilsConfigService = service;
        if (iNetworkUtilsConfigService != null) {
            sCommandListener = iNetworkUtilsConfigService.LIZIZ();
        }
    }

    public static /* synthetic */ void lambda$getUserAgent$2() {
        INetworkUtilsConfigService iNetworkUtilsConfigService = service;
        if (iNetworkUtilsConfigService != null) {
            setDefaultUserAgent(iNetworkUtilsConfigService.LIZJ());
        }
    }

    public static InterfaceC464020I1l getApiProcessHook() {
        AtomicInteger atomicInteger = sApiProcessHookLock;
        if (atomicInteger.get() < 2 && sApiProcessHook == null) {
            initValueSafe(atomicInteger, new ARunnableS167S0000000_45(4));
        }
        return sApiProcessHook;
    }

    public static Context getAppContext() {
        AtomicInteger atomicInteger = sAppContextLock;
        if (atomicInteger.get() < 2 && sAppContext == null) {
            initValueSafe(atomicInteger, new ARunnableS167S0000000_45(3));
        }
        return sAppContext;
    }

    public static InterfaceC444190HNe getCommandListener() {
        AtomicInteger atomicInteger = sCommandListenerLock;
        if (atomicInteger.get() < 2 && sCommandListener == null) {
            initValueSafe(atomicInteger, new ARunnableS167S0000000_45(1));
        }
        return sCommandListener;
    }

    public static String getUserAgent() {
        AtomicInteger atomicInteger = sUserAgentLock;
        if (atomicInteger.get() < 2 && sUserAgent == null) {
            initValueSafe(atomicInteger, new ARunnableS167S0000000_45(2));
        }
        return sUserAgent;
    }

    public static CookieManager tryNecessaryInit() {
        synchronized (sCookieLock) {
            if (!sCookieMgrInited) {
                try {
                    Thread.sleep(1500L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "tryNecessaryInit", "java/lang/Exception", ProfileManager.VERSION);
                }
                sCookieMgrInited = true;
            }
        }
        InterfaceC464020I1l apiProcessHook = getApiProcessHook();
        if (apiProcessHook != null) {
            ((C464010I1k) apiProcessHook).LIZ();
        }
        CookieManager cookieManager = CookieManager.getInstance();
        if (!cookieManager.acceptCookie()) {
            cookieManager.setAcceptCookie(true);
        }
        return cookieManager;
    }

    static {
        INetworkUtilsConfigService iNetworkUtilsConfigServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkUtilsConfigService.class, false);
        if (serviceFromMap != null) {
            iNetworkUtilsConfigServiceLIZLLL = (INetworkUtilsConfigService) serviceFromMap;
        } else {
            iNetworkUtilsConfigServiceLIZLLL = NetworkUtilsConfigServiceImpl.LIZLLL();
        }
        service = iNetworkUtilsConfigServiceLIZLLL;
        sCommandListenerLock = new AtomicInteger(0);
        mAllowKeepAlive = true;
        sHasRebuildSsl = false;
        sUseDnsMapping = -1;
        mServerTime = -1L;
        mLocalTime = -1L;
        sNoHttpWhiteList = new ArrayList<>();
        isForceHttps = 1;
    }

    public static void setAllowKeepAlive(boolean z) {
        mAllowKeepAlive = z;
    }

    public static void setApiProcessHook(InterfaceC464020I1l interfaceC464020I1l) {
        sApiProcessHook = interfaceC464020I1l;
    }

    public static void setAppContext(Context context) {
        sAppContext = context;
    }

    public static void setCommandListener(InterfaceC444190HNe interfaceC444190HNe) {
        sCommandListener = interfaceC444190HNe;
    }

    public static void setHasRebuildSsl(boolean z) {
        sHasRebuildSsl = z;
    }

    public static void setIsForceHttps(int i) {
        isForceHttps = i;
    }

    public static void setMonitorProcessHook(InterfaceC1271650j5U interfaceC1271650j5U) {
        sMonitorProcessHook = interfaceC1271650j5U;
    }

    public static void setNoHttpWhiteList(ArrayList<String> arrayList) {
        sNoHttpWhiteList = arrayList;
    }

    public static void setShareCookieHost(String str) {
        sShareCookieHost = str;
    }

    public static void setUseDnsMapping(int i) {
        sUseDnsMapping = i;
    }

    public static void safeClose(Closeable closeable) {
        safeClose(closeable, null);
    }

    public static String getNetworkAccessType(Context context) {
        return getNetworkAccessType(getNetworkType(context));
    }

    public static void setTimeout(URLConnection uRLConnection) {
        if (uRLConnection != null) {
            uRLConnection.setConnectTimeout(15000);
            uRLConnection.setReadTimeout(15000);
        }
    }

    public static String getEtag(C1292900jdl c1292900jdl) {
        C1A6Y c1a6yLIZ;
        if (c1292900jdl == null || (c1a6yLIZ = c1292900jdl.LIZ("ETag")) == null) {
            return null;
        }
        return c1a6yLIZ.getValue();
    }

    public static String getLastModified(C1292900jdl c1292900jdl) {
        C1A6Y c1a6yLIZ;
        if (c1292900jdl == null || (c1a6yLIZ = c1292900jdl.LIZ("Last-Modified")) == null) {
            return null;
        }
        return c1a6yLIZ.getValue();
    }

    public static String getNetworkOperatorCode(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "gnetope2cod", "java/lang/Exception", ProfileManager.VERSION);
            return "unkown";
        }
    }

    public static boolean isMobile(Context context) {
        NetworkType networkType = getNetworkType(context);
        if (NetworkType.MOBILE_2G != networkType && NetworkType.MOBILE_3G != networkType && NetworkType.MOBILE_4G != networkType && NetworkType.MOBILE != networkType) {
            return false;
        }
        return true;
    }

    public static void setUserAgent(HttpParams httpParams) {
        String userAgent = getUserAgent();
        if (!TextUtils.isEmpty(userAgent)) {
            if (httpParams != null) {
                httpParams.setParameter("http.useragent", userAgent);
                return;
            }
            throw new IllegalArgumentException("HTTP parameters may not be null");
        }
    }

    public static boolean testIsSSBinary(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("application/octet-stream")) < 0 || str.indexOf("ssmix=", iIndexOf + 24) <= 0) {
            return false;
        }
        return true;
    }

    public static String getNetworkAccessType(NetworkType networkType) {
        int i;
        try {
            i = C2177201A2p.LIZ[networkType.ordinal()];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "gnetacc2ty", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return "mobile";
                    }
                    return "4g";
                }
                return "3g";
            }
            return "2g";
        }
        return "wifi";
    }

    public static boolean isHitWhiteList(String str) {
        ArrayList<String> arrayList;
        if (isForceHttps == 1) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && (arrayList = sNoHttpWhiteList) != null && !arrayList.isEmpty()) {
            Iterator<String> it = sNoHttpWhiteList.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static Pair<String, String> parseContentType(String str) {
        String value = null;
        if (str == null) {
            return null;
        }
        C1A6V[] elements = new C2376851HuK("Content-Type", str).getElements();
        if (elements.length == 0) {
            return null;
        }
        int i = 0;
        C1A6V c1a6v = elements[0];
        String name = c1a6v.getName();
        InterfaceC603602Gx[] parameters = c1a6v.getParameters();
        if (parameters != null) {
            int length = parameters.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                InterfaceC603602Gx interfaceC603602Gx = parameters[i];
                if ("charset".equalsIgnoreCase(interfaceC603602Gx.getName())) {
                    value = interfaceC603602Gx.getValue();
                    break;
                }
                i++;
            }
        }
        return new Pair<>(name, value);
    }

    public static void setDefaultUserAgent(String str) {
        if (str != null) {
            try {
                char[] charArray = str.toCharArray();
                int length = charArray.length;
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    char c = charArray[i];
                    if (c < ' ' || c > '~') {
                        charArray[i] = '?';
                        z = true;
                    }
                }
                if (z) {
                    str = new String(charArray);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "setDefaultUserAgent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        sUserAgent = str;
    }

    public static long extractMaxAge(C1292900jdl c1292900jdl) throws NumberFormatException {
        C1A6Y c1a6yLIZ;
        long j = -1;
        if (c1292900jdl == null || (c1a6yLIZ = c1292900jdl.LIZ("Cache-Control")) == null) {
            return -1L;
        }
        try {
            C1A6V[] elements = c1a6yLIZ.getElements();
            if (elements != null) {
                for (C1A6V c1a6v : elements) {
                    if ("max-age".equals(c1a6v.getName())) {
                        String value = c1a6v.getValue();
                        if (value == null) {
                            return -1L;
                        }
                        j = Long.parseLong(value);
                        return j;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "extractMaxAge", "java/lang/Exception", ProfileManager.VERSION);
        }
        return j;
    }

    public static NetworkType getNetworkType(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) context.getSystemService("phone"))) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return NetworkType.MOBILE_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return NetworkType.MOBILE_3G;
                        case 13:
                            return NetworkType.MOBILE_4G;
                        default:
                            return NetworkType.MOBILE;
                    }
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }

    public static String addCommonParams(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        return NetworkCommonParams.LIZIZ(url, z, 12);
    }

    public static byte[] downloadFile(int i, String str) {
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q != null) {
            return c1a6q.LJ(i, str);
        }
        return null;
    }

    public static String getNetworkAccessTypeWithCert(Context context, Cert cert) {
        return getNetworkAccessType(getNetworkTypeWithCert(context, cert));
    }

    public static String addGetRetryCountParam(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            C1440650nU4 c1440650nU4 = new C1440650nU4(str);
            c1440650nU4.LIZLLL("retry_type", str2);
            return c1440650nU4.LJ();
        }
        return str;
    }

    public static List<C2376871HuM> addPostRetryCountParam(List<C2376871HuM> list, String str) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new C2376871HuM("retry_type", str));
        return list;
    }

    public static String getNetworkOperatorCodeWithCert(Context context, Cert cert) {
        try {
            return TelephonyManagerEntry.getNetworkOperator((TelephonyManager) context.getSystemService("phone"), cert);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "getNetworkOperatorCodeWithCert", "java/lang/Exception", ProfileManager.VERSION);
            return "unkown";
        }
    }

    public static void initValueSafe(AtomicInteger atomicInteger, Runnable runnable) {
        while (atomicInteger.get() < 2) {
            if (atomicInteger.compareAndSet(0, 1)) {
                runnable.run();
                atomicInteger.compareAndSet(1, 2);
                return;
            } else if (atomicInteger.get() > 1) {
                return;
            }
        }
    }

    public static boolean isMobileWithCert(Context context, Cert cert) {
        NetworkType networkTypeWithCert = getNetworkTypeWithCert(context, cert);
        if (NetworkType.MOBILE_2G != networkTypeWithCert && NetworkType.MOBILE_3G != networkTypeWithCert && NetworkType.MOBILE_4G != networkTypeWithCert && NetworkType.MOBILE != networkTypeWithCert) {
            return false;
        }
        return true;
    }

    public static void safeClose(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "safclo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static String joinCommonParams(String str, List<C2376871HuM> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder(str);
            if (str.indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            sb.append(C603502Gw.LIZIZ(list, "UTF-8"));
            return sb.toString();
        }
        return str;
    }

    public static NetworkType getNetworkTypeWithCert(Context context, Cert cert) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    Integer networkType = TelephonyManagerEntry.getNetworkType((TelephonyManager) context.getSystemService("phone"), cert);
                    if (networkType == null) {
                        return NetworkType.MOBILE;
                    }
                    switch (networkType.intValue()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return NetworkType.MOBILE_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return NetworkType.MOBILE_3G;
                        case 13:
                            return NetworkType.MOBILE_4G;
                        default:
                            return NetworkType.MOBILE;
                    }
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.net4", "getNetworkTypeWithCert", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }

    public static String executeGet(int i, String str) {
        return executeGet(0, i, str, true, true);
    }

    /* loaded from: classes3.dex */
    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    public static void addCacheValidationHeaders(List<C1A6Y> list, String str, String str2) {
        if (list == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            list.add(new C2376851HuK("If-None-Match", str));
        }
        if (!TextUtils.isEmpty(str2)) {
            list.add(new C2376851HuK("If-Modified-Since", str2));
        }
    }

    public static String decodeSSBinary(byte[] bArr, int i, String str) {
        if (bArr != null && i > 0) {
            byte[] bArr2 = {-99, -114, Byte.MAX_VALUE, 90};
            int i2 = 0;
            do {
                bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % 4]);
                i2++;
            } while (i2 < i);
            return new String(bArr, 0, i, str);
        }
        return null;
    }

    public static void putCommonParams(String str, List<C2376871HuM> list, boolean z) {
        HashMap map = new HashMap();
        Uri uri = Uri.parse(str);
        NetworkCommonParams.LIZ(uri.getPath(), uri.getHost(), map, z);
        for (Map.Entry entry : map.entrySet()) {
            list.add(new C2376871HuM((String) entry.getKey(), (String) entry.getValue()));
        }
    }

    public static String executePost(int i, String str, C1A6S c1a6s) {
        return executePost(0, i, str, c1a6s, (InterfaceC2178151A6g[]) null);
    }

    public static byte[] getBytes(InputStream inputStream, long j, String str) throws IOException {
        if (j <= 2147483647L) {
            int i = (int) j;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            if (i2 >= i) {
                inputStream.close();
                return bArr;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not completely read file ");
            sb.append(str);
            throw new IOException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("File is too large: ");
        sb2.append(str);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static void jsonObjectToBasicNameValuePairs(List<C2376871HuM> list, JSONObject jSONObject, String str) throws JSONException {
        String strRelease;
        String string;
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (TextUtils.isEmpty(str)) {
                strRelease = next;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("[");
                sb.append(next);
                sb.append("]");
                strRelease = StringBuilderCache.release(sb);
            }
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                jsonObjectToBasicNameValuePairs(list, (JSONObject) obj, strRelease);
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i = 0; i < jSONArray.length(); i++) {
                    jsonObjectToBasicNameValuePairs(list, JSONArrayProtectorUtils.getJSONObject(jSONArray, i), strRelease);
                }
            } else {
                if (obj == null) {
                    string = "";
                } else {
                    string = obj.toString();
                }
                list.add(new C2376871HuM(strRelease, string));
            }
        }
    }

    public static byte[] stream2ByteArray(int i, InputStream inputStream, long j) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (j > 2147483647L) {
            return null;
        }
        if (j < 0) {
            j = 4096;
        } else if (j > i) {
            return null;
        }
        try {
            C1A6T c1a6t = new C1A6T((int) j);
            byte[] bArr = new byte[4096];
            int i2 = 0;
            do {
                int i3 = inputStream.read(bArr);
                if (i3 != -1) {
                    c1a6t.LIZ(bArr, i3);
                    i2 += i3;
                } else {
                    int i4 = c1a6t.LIZIZ;
                    byte[] bArr2 = new byte[i4];
                    if (i4 > 0) {
                        System.arraycopy(c1a6t.LIZ, 0, bArr2, 0, i4);
                    }
                    return bArr2;
                }
            } while (i2 <= i);
            return null;
        } finally {
            inputStream.close();
        }
    }

    public static String executeGet(int i, int i2, String str) {
        return executeGet(i, i2, str, true, true);
    }

    public static String executePost(int i, String str, List<C2376871HuM> list) {
        return executePost(0, i, str, list, (InterfaceC2178151A6g[]) null);
    }

    public static String executeGet(int i, String str, boolean z) {
        return executeGet(0, i, str, z, true);
    }

    public static String executePost(int i, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        return executePost(0, i, str, c1a6s, interfaceC2178151A6gArr);
    }

    public static String executePost(int i, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        return executePost(0, i, str, list, interfaceC2178151A6gArr);
    }

    public static String executeGet(int i, String str, boolean z, boolean z2) {
        return executeGet(0, i, str, z, z2, (List<C1A6Y>) null, (C1292900jdl) null, true);
    }

    public static String executePost(int i, int i2, String str, List<C2376871HuM> list) {
        return executePost(i, i2, str, list, (InterfaceC2178151A6g[]) null);
    }

    public static String executePost(int i, int i2, String str, C1A6S c1a6s) {
        return executePost(i, i2, str, c1a6s, (InterfaceC2178151A6g[]) null);
    }

    public static String executePut(String str, JSONObject jSONObject, String str2, List<C1A6Y> list) throws JSONException, UnsupportedEncodingException {
        byte[] bytes;
        if (str2 != null && str2.startsWith("application/json")) {
            if (jSONObject == null) {
                bytes = null;
            } else {
                bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
            }
            return executePut(-1, str, bytes, CompressType.GZIP, str2, list);
        }
        ArrayList arrayList = new ArrayList();
        jsonObjectToBasicNameValuePairs(arrayList, jSONObject, "");
        return executePut(0, 0, str, arrayList, (InterfaceC2178151A6g[]) null, list);
    }

    public static String executeGet(int i, int i2, String str, boolean z) {
        return executeGet(i, i2, str, z, true);
    }

    public static String postFile(int i, String str, String str2, String str3) {
        C1A6S c1a6s = new C1A6S();
        if (str3.startsWith("content://")) {
            Uri uri = Uri.parse(str3);
            InputStream inputStream = BdFileSystem.getInputStream(getAppContext(), uri);
            long length = BdMediaFileSystem.getLength(getAppContext(), uri);
            String path = uri.getPath();
            c1a6s.LIZ(str2, path, getBytes(inputStream, length, path));
        } else {
            c1a6s.LIZIZ(new File(str3), str2);
        }
        return executePost(0, i, str, c1a6s);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2) {
        return executeGet(i, i2, str, z, z2, (List<C1A6Y>) null, (C1292900jdl) null, true);
    }

    public static String executePostFile(int i, int i2, String str, C1A6S c1a6s, List<C2376871HuM> list) {
        return executePostFile(i, i2, str, c1a6s, null, list);
    }

    public static String executePostRetry(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        return executePostRetry(i, i2, str, list, interfaceC2178151A6gArr, null);
    }

    public static String executeDelete(int i, int i2, String str, List<C1A6Y> list, List<C2376871HuM> list2) {
        if (str == null) {
            return null;
        }
        String strAddCommonParams = addCommonParams(str, true);
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q == null) {
            return null;
        }
        return c1a6q.LJFF(i, i2, strAddCommonParams, list);
    }

    public static void monitorApiSample(final long j, final long j2, final String str, final String str2, C1A6Z c1a6z) {
        InterfaceC1271650j5U interfaceC1271650j5U = sMonitorProcessHook;
        if (!TextUtils.isEmpty(str) && j > 0 && interfaceC1271650j5U != null) {
            final C1271640j5T c1271640j5T = (C1271640j5T) interfaceC1271650j5U;
            try {
                TerminalMonitor.EXECUTOR_SERVICE.submit(new Runnable() { // from class: X.0j5a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String queryParameter;
                        String[] strArr = new String[1];
                        StringUtils.isEmpty(strArr[0]);
                        if (!TextUtils.isEmpty(str)) {
                            queryParameter = Uri.parse(str).getQueryParameter("retry_type");
                        } else {
                            queryParameter = null;
                        }
                        if (!c1271640j5T.LIZ && !TextUtils.isEmpty(str) && str.contains("aweme/v1/feed/?type=0")) {
                            c1271640j5T.LIZ = true;
                        }
                        long j3 = j;
                        long j4 = j2;
                        String str3 = str;
                        String str4 = strArr[0];
                        String str5 = str2;
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("retry_type", queryParameter);
                        eventJsonBuilderNewBuilder.addValuePair("First_Request", String.valueOf(c1271640j5T.LIZ));
                        TerminalMonitor.monitorSLA(j3, j4, str3, str4, str5, CameraPositionSearchWaitTime.DEFAULT, eventJsonBuilderNewBuilder.build());
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.AwemeMonitor$3", "moapiok", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String postFile(int i, String str, String str2, String str3, List<C2376871HuM> list) {
        C1A6S c1a6s = new C1A6S();
        if (str3.startsWith("content://")) {
            Uri uri = Uri.parse(str3);
            InputStream inputStream = BdFileSystem.getInputStream(getAppContext(), uri);
            long length = BdMediaFileSystem.getLength(getAppContext(), uri);
            String path = uri.getPath();
            c1a6s.LIZ(str2, path, getBytes(inputStream, length, path));
        } else {
            c1a6s.LIZIZ(new File(str3), str2);
        }
        return executePostFile(0, i, str, c1a6s, list);
    }

    public static String response2String(boolean z, boolean z2, int i, InputStream inputStream, String str) {
        int i2;
        if (i <= 0) {
            i = 5242880;
        }
        if (i < 1048576) {
            i = 1048576;
        }
        if (inputStream == null) {
            return null;
        }
        if (str == null) {
            str = "UTF-8";
        }
        if (z) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } finally {
                safeClose(inputStream);
            }
        }
        byte[] bArr = new byte[8192];
        int i3 = 0;
        do {
            try {
                if (i3 + 4096 > bArr.length) {
                    byte[] bArr2 = new byte[bArr.length * 2];
                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                    bArr = bArr2;
                }
                i2 = inputStream.read(bArr, i3, 4096);
            } catch (EOFException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "response2String", "java/io/EOFException", ProfileManager.VERSION);
                if (!z || i3 <= 0) {
                    throw e;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.net4", "response2String", "java/io/IOException", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (!z || i3 <= 0 || (!"CRC mismatch".equals(message) && !"Size mismatch".equals(message))) {
                    throw e2;
                }
            }
            if (i2 > 0) {
                i3 += i2;
            } else {
                if (i3 <= 0) {
                    return null;
                }
                if (z2) {
                    return decodeSSBinary(bArr, i3, str);
                }
                return new String(bArr, 0, i3, str);
            }
        } while (i3 <= i);
        return null;
    }

    public static String executePost(int i, String str, byte[] bArr, CompressType compressType, String str2) {
        return executePost(i, str, bArr, compressType, str2, (List<C1A6Y>) null);
    }

    public static String executePost(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        return executePost(i, i2, str, list, interfaceC2178151A6gArr, (List<C1A6Y>) null);
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<C2376871HuM> list) {
        return executeGet(0, i, str, z, z2, null, null, true, list);
    }

    public static String executePostRetry(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        return executetRetry("post", i, i2, str, list, interfaceC2178151A6gArr, list2);
    }

    public static String executePut(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        return execute("put", i, i2, str, list, interfaceC2178151A6gArr, list2);
    }

    public static String executePutRetry(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        return executetRetry("put", i, i2, str, list, interfaceC2178151A6gArr, list2);
    }

    public static String executePut(int i, String str, byte[] bArr, CompressType compressType, String str2, List<C1A6Y> list) {
        if (str == null) {
            return null;
        }
        return execute("put", i, addCommonParams(str, true), bArr, compressType, str2, list);
    }

    public static void monitorApiError(final long j, final long j2, final String str, final String str2, C1A6Z c1a6z, final Throwable th) {
        InterfaceC1271650j5U interfaceC1271650j5U;
        if (!TextUtils.isEmpty(str) && th != null && (interfaceC1271650j5U = sMonitorProcessHook) != null) {
            final C1271640j5T c1271640j5T = (C1271640j5T) interfaceC1271650j5U;
            try {
                TerminalMonitor.EXECUTOR_SERVICE.submit(new Runnable() { // from class: X.1A6k
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 734
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2178191A6k.run():void");
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.AwemeMonitor$3", "moapier", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String executePostFile(int i, int i2, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C2376871HuM> list) {
        filterUrl(str);
        try {
            return executePostFileRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(list, "no_retry"), true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "executePostFile", "java/lang/Exception", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(str) && str.startsWith("https") && ((e instanceof SSLException) || (e instanceof GeneralSecurityException))) {
                return executePostFileRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(list, "retry_http"), false);
            }
            filterUrl(str);
            return executePostFileRetry(i, i2, str, c1a6s, interfaceC2178151A6gArr, addPostRetryCountParam(list, "first_retry"), false);
        }
    }

    public static String postFile(int i, String str, String str2, String str3, Map<String, String> map, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        C1A6S c1a6s = new C1A6S();
        if (str3.startsWith("content://")) {
            Uri uri = Uri.parse(str3);
            InputStream inputStream = BdFileSystem.getInputStream(getAppContext(), uri);
            long length = BdMediaFileSystem.getLength(getAppContext(), uri);
            String path = uri.getPath();
            c1a6s.LIZ(str2, path, getBytes(inputStream, length, path));
        } else {
            c1a6s.LIZIZ(new File(str3), str2);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                ((HashSet) c1a6s.LIZ).add(new C1A6W(key, value));
            }
        }
        return executePost(0, i, str, c1a6s, interfaceC2178151A6gArr);
    }

    public static String executePost(int i, int i2, String str, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        return execute("post", i, i2, str, list, interfaceC2178151A6gArr, list2);
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<C1A6Y> list, C1292900jdl c1292900jdl, boolean z3) {
        return executeGet(0, i, str, z, z2, list, c1292900jdl, z3);
    }

    public static String executePostFileRetry(int i, int i2, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C2376871HuM> list, boolean z) {
        filterUrl(str);
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        putCommonParams(str, arrayList, true);
        String strJoinCommonParams = joinCommonParams(str, arrayList);
        list.addAll(arrayList);
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q == null) {
            return null;
        }
        return c1a6q.LJII(i, i2, strJoinCommonParams, c1a6s, interfaceC2178151A6gArr, list);
    }

    public static String executePostRetry(int i, int i2, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C2376871HuM> list, boolean z) {
        filterUrl(str);
        if (str == null) {
            return null;
        }
        putCommonParams(str, list, true);
        String strJoinCommonParams = joinCommonParams(str, list);
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q == null) {
            return null;
        }
        return c1a6q.LJII(i, i2, strJoinCommonParams, c1a6s, interfaceC2178151A6gArr, list);
    }

    public static String postData(int i, String str, String str2, byte[] bArr, String str3, Map<String, String> map, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        C1A6S c1a6s = new C1A6S();
        c1a6s.LIZ(str2, str3, bArr);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                ((HashSet) c1a6s.LIZ).add(new C1A6W(key, value));
            }
        }
        return executePost(0, i, str, c1a6s, interfaceC2178151A6gArr);
    }

    public static String uploadFile(int i, String str, String str2, String str3, InterfaceC972540bJ3 interfaceC972540bJ3, long j, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        filterUrl(str);
        if (str != null && !TextUtils.isEmpty(str3)) {
            File file = new File(str3);
            C1A6S c1a6s = new C1A6S();
            c1a6s.LIZIZ(file, str2);
            ArrayList arrayList = new ArrayList();
            putCommonParams(str, arrayList, true);
            String strJoinCommonParams = joinCommonParams(str, arrayList);
            C1A6Q c1a6q = C1281090jKi.LIZ;
            if (c1a6q != null) {
                return c1a6q.LIZ(i, strJoinCommonParams, c1a6s, j, interfaceC2178151A6gArr);
            }
            return null;
        }
        return null;
    }

    public static String execute(String str, int i, int i2, String str2, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        filterUrl(str2);
        try {
            list2 = list2;
            interfaceC2178151A6gArr = interfaceC2178151A6gArr;
            i2 = i2;
            i = i;
            str = str;
            return executetRetry(str, i, i2, str2, addPostRetryCountParam(list, "no_retry"), interfaceC2178151A6gArr, list2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.net4", "exe", "java/lang/Exception", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(str2) && str2.startsWith("https")) {
                if (!isHitWhiteList(str2)) {
                    return executetRetry(str, i, i2, str2, addPostRetryCountParam(list, "retry_http"), interfaceC2178151A6gArr, list2);
                }
                filterUrl(str2);
                return executetRetry(str, i, i2, str2, addPostRetryCountParam(list, "first_retry"), interfaceC2178151A6gArr, list2);
            }
            filterUrl(str2);
            return executetRetry(str, i, i2, str2, addPostRetryCountParam(list, "first_retry"), interfaceC2178151A6gArr, list2);
        }
    }

    public static String executetRetry(String str, int i, int i2, String str2, List<C2376871HuM> list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List<C1A6Y> list2) {
        if (str2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (!FetchV3Method.METHOD_GET.equals(str)) {
            if (!"delete".equals(str)) {
                ArrayList arrayList = new ArrayList();
                putCommonParams(str2, arrayList, true);
                String strJoinCommonParams = joinCommonParams(str2, arrayList);
                list.addAll(arrayList);
                C1A6Q c1a6q = C1281090jKi.LIZ;
                if (c1a6q == null) {
                    return null;
                }
                if ("put".equals(str)) {
                    return c1a6q.LJIIIIZZ(i, i2, strJoinCommonParams, list, interfaceC2178151A6gArr, list2);
                }
                return c1a6q.LIZLLL(i, i2, strJoinCommonParams, list, interfaceC2178151A6gArr, list2);
            }
            throw new RuntimeException("executetRetry does not support [delete]");
        }
        throw new RuntimeException("executetRetry does not support [get]");
    }

    public static String execute(String str, int i, String str2, byte[] bArr, CompressType compressType, String str3, List<C1A6Y> list) throws IOException {
        String str4;
        byte[] byteArray = bArr;
        if (!FetchV3Method.METHOD_GET.equals(str)) {
            if (!"delete".equals(str)) {
                filterUrl(str2);
                if (str2 != null && !TextUtils.isEmpty(str)) {
                    if (byteArray == null) {
                        byteArray = new byte[0];
                    }
                    int length = byteArray.length;
                    if (CompressType.GZIP == compressType) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream.write(byteArray);
                            gZIPOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            str4 = "gzip";
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.net4", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                return null;
                            } finally {
                                gZIPOutputStream.close();
                            }
                        }
                    } else if (CompressType.DEFLATER == compressType && length > 128) {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
                        Deflater deflater = new Deflater();
                        deflater.setInput(byteArray);
                        deflater.finish();
                        byte[] bArr2 = new byte[8192];
                        while (!deflater.finished()) {
                            byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
                        }
                        deflater.end();
                        byteArray = byteArrayOutputStream2.toByteArray();
                        str4 = "deflate";
                    } else {
                        str4 = null;
                    }
                    C1A6Q c1a6q = C1281090jKi.LIZ;
                    if (c1a6q != null) {
                        if ("put".equals(str)) {
                            return c1a6q.LJI(i, str2, byteArray, str4, str3, list);
                        }
                        return c1a6q.LJIIIZ(0, i, str2, byteArray, str4, str3, list);
                    }
                }
                return null;
            }
            throw new RuntimeException("This method does not support [delete]");
        }
        throw new RuntimeException("this method does not support [get]");
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<C1A6Y> list, C1292900jdl c1292900jdl, boolean z3, List<C2376871HuM> list2) {
        return executeGet(0, i, str, z, z2, list, c1292900jdl, z3, list2);
    }

    public static String executeGetRetry(int i, int i2, String str, boolean z, List<C1A6Y> list, C1292900jdl c1292900jdl, boolean z2, List<C2376871HuM> list2, boolean z3) {
        if (str == null) {
            return null;
        }
        if (z3) {
            str = addCommonParams(str, true);
        }
        if (!mAllowKeepAlive) {
            z = false;
        }
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q == null) {
            return null;
        }
        return c1a6q.LJIIJJI(i, i2, str, z, list, c1292900jdl, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0100, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0106, code lost:
    
        if (r13 <= 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010a, code lost:
    
        r2.seek(0);
        r3 = new java.io.FileOutputStream(new java.io.File(r7, r29));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r1 = r2.read(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011d, code lost:
    
        if (r1 == (-1)) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x011f, code lost:
    
        r3.write(r11, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0124, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0128, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        r9 = null;
        r2 = r2;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012b, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012c, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012f, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0132, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0135, code lost:
    
        safeClose(null, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0140, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0141, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0142, code lost:
    
        r9 = null;
        r2 = 0;
        r3 = null;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0146, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0147, code lost:
    
        r9 = null;
        r3 = null;
        r2 = r2;
        r5 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean stream2File(java.io.InputStream r22, long r23, X.InterfaceC2178091A6a r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, X.InterfaceC1277660jFB<java.lang.String> r30, java.lang.String r31, X.C1267970izY r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.util.NetworkUtils.stream2File(java.io.InputStream, long, X.1A6a, int, java.lang.String, java.lang.String, java.lang.String, X.0jFB, java.lang.String, X.0izY):boolean");
    }

    public static boolean downloadFile(int i, String str, String str2, String str3, String str4, InterfaceC1277660jFB<String> interfaceC1277660jFB, String str5, C1267970izY c1267970izY, List<C2376871HuM> list, String[] strArr, int[] iArr) {
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q != null) {
            return c1a6q.LIZIZ(i, str, str2, str3, str4, interfaceC1277660jFB, str5, list, strArr, iArr);
        }
        return false;
    }

    public static boolean downloadVideo(int i, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2, StringBuffer stringBuffer3, InterfaceC1277660jFB<String> interfaceC1277660jFB, String str2, C1267970izY c1267970izY, List<C2376871HuM> list, String[] strArr, int[] iArr, RedirectHandler redirectHandler) {
        C1A6Q c1a6q = C1281090jKi.LIZ;
        if (c1a6q != null) {
            return c1a6q.LIZJ(i, str, stringBuffer, stringBuffer2, stringBuffer3, interfaceC1277660jFB, str2, list, strArr, iArr, redirectHandler);
        }
        return false;
    }
}
