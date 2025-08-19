package com.ss.android.ugc.aweme.lancet.network;

import X.C0VZA;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class CookieLancet {
    public static final String[] MAIN_KEYS = {"sessionid", "sid_tt", "sid_guard", "uid_tt"};

    public static List<String> getHeaderListIgnoreCase(Map<String, List<String>> map, String str) {
        if (map != null && !TextUtils.isEmpty(str)) {
            List<String> list = map.get(str);
            if (list == null || list.isEmpty()) {
                return map.get(str.toLowerCase());
            }
            return list;
        }
        return null;
    }

    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        boolean zIsLogin = CookieMonitor.isLogin();
        Map map2 = (Map) Origin.call();
        if (zIsLogin) {
            try {
                HashMap map3 = new HashMap(map2);
                List<String> headerListIgnoreCase = getHeaderListIgnoreCase(map, "Cookie");
                if (headerListIgnoreCase != null && headerListIgnoreCase.size() > 0) {
                    map3.put("Cookie", headerListIgnoreCase);
                }
                CookieMonitor.checkCookie(uri, map3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.coo5", "g", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return C0VZA.LIZ(uri, map2);
    }

    public void put(URI uri, Map<String, List<String>> map) {
        List<String> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Origin.callVoid();
        AccountProxyService.get().loginService().LJ(uri, System.currentTimeMillis() - jCurrentTimeMillis);
        if (map != null && map.size() > 0 && (list = map.get("Set-Cookie")) != null) {
            int i = 0;
            for (String str : MAIN_KEYS) {
                Iterator<String> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        if (next.startsWith(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key=");
                            sb.append(next);
                            CookieMonitor.cookieCustomLog(StringBuilderCache.release(sb), true);
                            i++;
                            break;
                        }
                    }
                }
            }
            if (i >= MAIN_KEYS.length) {
                CookieMonitor.cookieCustomLog("login sucess", true);
                CookieMonitor.setLogin();
            }
        }
        if (CookieMonitor.isOpen()) {
            CookieManager.getInstance().flush();
        }
    }
}
