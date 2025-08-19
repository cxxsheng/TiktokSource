package com.ss.android.ugc.aweme.lancet.network;

import O.O;
import android.text.TextUtils;
import android.webkit.CookieManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.config.AppConfig;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CookieMonitor {
    public static volatile boolean hasLogin;
    public static volatile boolean hasSend;
    public static CookieLogLister logLister;
    public static final CookieMonitor INSTANCE = new CookieMonitor();
    public static final List<String> cookieKeys = CollectionsKt__CollectionsKt.arrayListOf("sessionid", "sid_tt", "sid_guard", "uid_tt");
    public static final Lazy removeCookieMonitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(970));

    public interface CookieLogLister {
        void write(String str);
    }

    private final boolean getRemoveCookieMonitor() {
        return ((Boolean) removeCookieMonitor$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean isLogin() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return false;
        }
        return hasLogin;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final void setLogin() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
        } else {
            hasLogin = !hasLogin;
        }
    }

    public final List<String> getShareCookieHosts() {
        try {
            return AppConfig.getInstance(AppContextManager.INSTANCE.getApplicationContext()).LIZJ(NetworkUtils.getShareCookieHost());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.coo1", "gshcoohos2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean isOpen() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return false;
        }
        if (!TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "lark_inhouse")) {
            return false;
        }
        return true;
    }

    private final String getCommonParameter() {
        String string;
        List<String> shareCookieHosts = getShareCookieHosts();
        boolean z = hasLogin;
        StringBuffer stringBuffer = new StringBuffer();
        if (shareCookieHosts != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(shareCookieHosts, 10));
            for (String str : shareCookieHosts) {
                stringBuffer.append(str);
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(CookieManager.getInstance().getCookie(str));
                arrayList.add(stringBuffer);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\ntime:");
        sb.append(new Date().toLocaleString());
        sb.append(" tid:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" login:");
        sb.append(z);
        sb.append(" hosts:");
        if (shareCookieHosts != null) {
            string = shareCookieHosts.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(" cookie:");
        sb.append((Object) stringBuffer);
        return StringBuilderCache.release(sb);
    }

    private final boolean missCookie(String str) {
        Iterator<String> it = cookieKeys.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                i++;
            }
        }
        if (i >= cookieKeys.size()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final void checkCookie(final String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
        } else {
            if (TextUtils.isEmpty(str) || !hasLogin) {
                return;
            }
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.lancet.network.CookieMonitor.checkCookie.4
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    String str2;
                    String str3 = str;
                    if ((str3 != null && StringsKt__StringsJVMKt.startsWith$default(str3, "http://", false, 2, null)) || ((str2 = str) != null && StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null))) {
                        CookieMonitor cookieMonitor = CookieMonitor.INSTANCE;
                        List<String> shareCookieHosts = cookieMonitor.getShareCookieHosts();
                        if (shareCookieHosts != null && !shareCookieHosts.isEmpty()) {
                            URI uriCreate = URI.create(str);
                            String host = uriCreate.getHost();
                            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                            String secondHost = cookieMonitor.getSecondHost(host);
                            if (secondHost != null && shareCookieHosts.contains(secondHost)) {
                                cookieMonitor.calculateCookie(uriCreate, shareCookieHosts, CookieManager.getInstance().getCookie(uriCreate.getHost()));
                            }
                        } else {
                            CookieMonitor.cookieCustomLog("empty share cookie list", false);
                            cookieMonitor.send(CookieMonitor.getSimpleUrl(str), shareCookieHosts, null);
                            return null;
                        }
                    }
                    return null;
                }
            }, ThreadPoolHelper.getBackgroundExecutor());
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final String getSimpleUrl(String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        String strC = "";
        if (((Boolean) obj) != null) {
            return "";
        }
        if (str != null) {
            try {
                URI uriCreate = URI.create(str);
                if (uriCreate == null) {
                    return "";
                }
                new StringBuilder();
                strC = O.C(uriCreate.getHost(), uriCreate.getPath());
                return strC;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.coo1", "gsimur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strC;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    public final String getSecondHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return null;
        }
        int length = host.length() - 1;
        int i = 0;
        boolean z = false;
        while (true) {
            if (-1 >= length) {
                break;
            }
            if (host.charAt(length) == '.') {
                if (z) {
                    if (length > 0) {
                        i = length;
                    }
                } else {
                    z = true;
                }
            }
            length--;
        }
        String strSubstring = host.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmStatic
    public static final void init(CookieLogLister cookieLogLister, boolean z) {
        logLister = cookieLogLister;
        hasLogin = z;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final void cookieCommonLog(String str, boolean z) {
        CookieLogLister cookieLogLister;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return;
        }
        if (isOpen()) {
            if ((hasLogin || z) && str != null && (cookieLogLister = logLister) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(' ');
                sb.append(INSTANCE.getCommonParameter());
                cookieLogLister.write(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final void cookieCustomLog(String str, boolean z) {
        CookieLogLister cookieLogLister;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(INSTANCE.getRemoveCookieMonitor());
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return;
        }
        if (isOpen()) {
            if ((hasLogin || z) && str != null && (cookieLogLister = logLister) != null) {
                cookieLogLister.write(str);
            }
        }
    }

    @JvmStatic
    public static final void checkCookie(URI uri, Map<String, ? extends List<String>> map) {
        CookieMonitor cookieMonitor = INSTANCE;
        if (cookieMonitor.getRemoveCookieMonitor()) {
            return;
        }
        try {
            if (hasLogin && uri != null) {
                List<String> shareCookieHosts = cookieMonitor.getShareCookieHosts();
                if (shareCookieHosts != null && !shareCookieHosts.isEmpty()) {
                    String host = uri.getHost();
                    Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                    String secondHost = cookieMonitor.getSecondHost(host);
                    if (secondHost != null && shareCookieHosts.contains(secondHost)) {
                        String string = "";
                        if (map != null && (!map.isEmpty())) {
                            StringBuilder sb = new StringBuilder();
                            Iterator<Map.Entry<String, ? extends List<String>>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                sb.append(it.next());
                                sb.append(";");
                            }
                            string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        }
                        INSTANCE.calculateCookie(uri, shareCookieHosts, string);
                        return;
                    }
                    return;
                }
                cookieCustomLog("empty share cookie list", false);
                cookieMonitor.send(getSimpleUrl(uri.toString()), shareCookieHosts, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.coo1", "chcoo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void send(String str, List<String> list, String str2) throws JSONException {
        if (hasSend) {
            return;
        }
        hasSend = true;
        String strC = "";
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str3 : list) {
                new StringBuilder();
                strC = O.C(strC, str3);
                arrayList.add(Unit.INSTANCE);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put("host", strC);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("error_desc", str2);
            }
            jSONObject.put("uri", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.coo1", "sen", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("cookie_error", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
    public final void calculateCookie(URI uri, List<String> list, String str) throws JSONException {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        Object obj = callScope.getCallResult().value;
        if (!((Boolean) obj).booleanValue()) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            return;
        }
        if (uri != null && str != null) {
            if (TextUtils.isEmpty(str)) {
                if (isOpen()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lostCookie ");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(uri.getHost());
                    sb2.append(uri.getPath());
                    sb.append(StringBuilderCache.release(sb2));
                    cookieCommonLog(StringBuilderCache.release(sb), false);
                }
                send(getSimpleUrl(uri.toString()), list, str);
                return;
            }
            if (!missCookie(str)) {
                return;
            }
            if (isOpen()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("lessCookie ");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(uri.getHost());
                sb4.append(uri.getPath());
                sb3.append(StringBuilderCache.release(sb4));
                cookieCommonLog(StringBuilderCache.release(sb3), false);
            }
            send(getSimpleUrl(uri.toString()), list, str);
        }
    }
}
