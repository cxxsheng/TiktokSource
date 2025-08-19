package com.bytedance.frameworks.baselib.network.http.impl;

import X.C1280550jJq;
import X.C1280570jJs;
import X.C1280630jJy;
import X.C1A5T;
import X.InterfaceC1270810j48;
import X.InterfaceC1280540jJp;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.net.CookieManager;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SSCookieHandler extends CookieManager {
    public final android.webkit.CookieManager LIZ;
    public volatile C1280570jJs LIZIZ;
    public final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?<=Domain=)([^;]*)", 2);
    public final InterfaceC1280540jJp LIZLLL;
    public final ArrayList<String> LJ;

    public enum ReqCookieSource {
        UNKNOWN,
        APP_COOKIE_STORE,
        SHARE_INTERCEPTOR_MAIN,
        SHARE_INTERCEPTOR_BACKUP,
        MAIN,
        BACKUP
    }

    public static Map LIZIZ(List list, Map map) {
        Map mapEmptyMap = Collections.emptyMap();
        if (map != null) {
            List listLIZLLL = LIZLLL(map, "Cookie");
            if (listLIZLLL == null || listLIZLLL.isEmpty()) {
                return Collections.singletonMap("Cookie", list);
            }
            return mapEmptyMap;
        }
        return Collections.singletonMap("Cookie", list);
    }

    public static List LIZLLL(Map map, String str) {
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            List list = (List) map.get(str);
            if (list == null || list.isEmpty()) {
                return (List) map.get(str.toLowerCase());
            }
            return list;
        }
        return null;
    }

    public final void LIZ(String str, boolean z) {
        if (z) {
            android.webkit.CookieManager.getInstance().flush();
            Logger.debug();
            return;
        }
        ArrayList<String> arrayList = this.LJ;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it = this.LJ.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    android.webkit.CookieManager.getInstance().flush();
                    Logger.debug();
                    return;
                }
            }
        }
    }

    public final boolean LJ(URI uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            try {
                String lowerCase = uri.getHost().toLowerCase();
                String lowerCase2 = "";
                Matcher matcher = this.LIZJ.matcher(str);
                if (matcher.find()) {
                    lowerCase2 = matcher.group().toLowerCase();
                }
                if (TextUtils.isEmpty(lowerCase2)) {
                    return false;
                }
                if (!lowerCase.endsWith(lowerCase2)) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.ssc", "isdommat", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public final String LJIIIZ(String str, String str2) {
        Matcher matcher;
        String lowerCase;
        String strReplaceFirst = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            matcher = this.LIZJ.matcher(str2);
            if (matcher.find()) {
                lowerCase = matcher.group().toLowerCase();
            } else {
                lowerCase = null;
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.ssc", "shosywebcoo", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(lowerCase)) {
            return str2;
        }
        boolean z = false;
        if (lowerCase.length() >= 2) {
            int i = 0;
            for (int i2 = 1; i2 < lowerCase.length() && (lowerCase.charAt(i2) != '.' || (i = i + 1) < 2); i2++) {
            }
            if (i >= 2) {
                z = true;
            }
        }
        if (z) {
            strReplaceFirst = matcher.replaceFirst(str);
            return strReplaceFirst;
        }
        return strReplaceFirst;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0089 A[EXC_TOP_SPLITTER, PHI: r7
      0x0089: PHI (r7v4 java.util.Map<java.lang.String, java.util.List<java.lang.String>>) = 
      (r7v21 java.util.Map<java.lang.String, java.util.List<java.lang.String>>)
      (r7v22 java.util.Map<java.lang.String, java.util.List<java.lang.String>>)
      (r7v23 java.util.Map<java.lang.String, java.util.List<java.lang.String>>)
     binds: [B:33:0x0083, B:25:0x005d, B:27:0x006b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.Map] */
    @Override // java.net.CookieManager, java.net.CookieHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map get(java.net.URI r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler.get(java.net.URI, java.util.Map):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:460:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.net.CookieManager, java.net.CookieHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void put(java.net.URI r36, java.util.Map r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler.put(java.net.URI, java.util.Map):void");
    }

    public static Map<String, List<String>> LIZJ(boolean z, Map<String, List<String>> map, ReqCookieSource reqCookieSource) {
        if (!z) {
            return map;
        }
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("x-tt-get-cookie-source", Collections.singletonList(String.valueOf(reqCookieSource.ordinal())));
        return linkedHashMap;
    }

    public static void LJFF(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.ssc", "pusecoolv2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void LJI(String str, String str2, Set<String> set) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((HashSet) set).add(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(this.LIZ, str, str2);
            try {
                InterfaceC1270810j48 cookieUpdateListener = NetworkParams.getCookieUpdateListener();
                if (cookieUpdateListener != null) {
                    cookieUpdateListener.LIZIZ(str, str2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.ssc", "putcooman", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIIIZZ(String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (jSONObject != null && this.LIZLLL != null && z) {
            try {
                jSONObject.put("return", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.ssc", "rcoosal", "org/json/JSONException", ProfileManager.VERSION);
            }
            this.LIZLLL.onEvent("TTNET-COOKIE", "put", jSONObject);
        }
    }

    public final void LJII(String str, List<String> list, Set<String> set) {
        if (!TextUtils.isEmpty(str) && !CollectionUtils.isEmpty(list)) {
            ((HashSet) set).add(str);
            boolean zBooleanValue = false;
            if (C1280550jJq.LIZLLL) {
                try {
                    Method declaredMethod = this.LIZ.getClass().getDeclaredMethod("setCookieList", String.class, List.class);
                    declaredMethod.setAccessible(true);
                    zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this.LIZ, new Object[]{str, list})).booleanValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.ssc", "putcooman", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            InterfaceC1270810j48 cookieUpdateListener = NetworkParams.getCookieUpdateListener();
            if (zBooleanValue && cookieUpdateListener == null) {
                return;
            }
            for (String str2 : list) {
                if (!zBooleanValue) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(this.LIZ, str, str2);
                }
                if (cookieUpdateListener != null) {
                    try {
                        cookieUpdateListener.LIZIZ(str, str2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.im.ssc", "putcooman", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public SSCookieHandler(final Context context, int i, android.webkit.CookieManager cookieManager, ArrayList arrayList, C1A5T c1a5t) throws JSONException {
        if (!C1280550jJq.LIZJ) {
            if (i > 0) {
                TTExecutors.getScheduledThreadPool().schedule(new Runnable() { // from class: X.0jJo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZIZ = new C1280570jJs(new C1280630jJy(context));
                    }
                }, i, TimeUnit.SECONDS);
            } else {
                this.LIZIZ = new C1280570jJs(new C1280630jJy(context));
            }
        }
        this.LIZ = cookieManager;
        this.LJ = arrayList;
        this.LIZLLL = c1a5t;
        if (TTNetInit.cookieLogReportEnabled()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", "success");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.ssc", "<i", "org/json/JSONException", ProfileManager.VERSION);
            }
            this.LIZLLL.onEvent("TTNET-COOKIE", "init", jSONObject);
        }
    }
}
