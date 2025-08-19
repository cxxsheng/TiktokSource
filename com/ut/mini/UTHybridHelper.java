package com.ut.mini;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ut.mini.base.UTMIVariables;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTHybridHelper {
    public static UTHybridHelper a = new UTHybridHelper();

    private void a(Date date, Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        String strB = b(map.get("urlpagename"), map.get("url"));
        if (strB == null || TextUtils.isEmpty(strB)) {
            i.a("h5Ctrl", "pageName is null,return");
            return;
        }
        String str = map.get("logkey");
        if (str == null || TextUtils.isEmpty(str)) {
            i.a("h5Ctrl", "logkey is null,return");
            return;
        }
        String str2 = map.get("utjstype");
        map.remove("utjstype");
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strB, 2101, str, null, null, (str2 == null || str2.equals("0")) ? e(map) : str2.equals(ProfileManager.VERSION) ? f(map) : null);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            i.a("h5Ctrl event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
    }

    private void a(Date date, Map<String, String> map, Object obj) {
        if (map == null || map.size() == 0) {
            return;
        }
        String strB = b(map.get("urlpagename"), map.get("url"));
        if (strB == null || TextUtils.isEmpty(strB)) {
            i.a("h5Page", "pageName is null,return");
            return;
        }
        String refPage = UTMIVariables.getInstance().getRefPage();
        String str = map.get("utjstype");
        map.remove("utjstype");
        Map<String, String> mapC = (str == null || str.equals("0")) ? c(map) : str.equals(ProfileManager.VERSION) ? d(map) : null;
        int i = UTPageHitHelper.getInstance().m1106a(obj) ? 2001 : 2006;
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strB, i, refPage, null, null, mapC);
        if (2001 == i) {
            UTMIVariables.getInstance().setRefPage(strB);
        }
        Map<String, String> mapC2 = UTPageHitHelper.getInstance().c();
        if (mapC2 != null && mapC2.size() > 0) {
            uTOriginalCustomHitBuilder.setProperties(mapC2);
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            i.a("h5Page event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
        UTPageHitHelper.getInstance().m1105a(obj);
    }

    private String b(String str, String str2) {
        if (str != null && !TextUtils.isEmpty(str)) {
            return str;
        }
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        int iIndexOf = str2.indexOf("?");
        return iIndexOf == -1 ? str2 : str2.substring(0, iIndexOf);
    }

    private Map<String, String> c(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        map2.put("_h5url", str == null ? "" : str);
        if (str != null) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("spm");
            if (queryParameter == null || TextUtils.isEmpty(queryParameter)) {
                map2.put("spm", "0.0.0.0");
            } else {
                map2.put("spm", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("scm");
            if (queryParameter2 != null && !TextUtils.isEmpty(queryParameter2)) {
                map2.put("scm", queryParameter2);
            }
        } else {
            map2.put("spm", "0.0.0.0");
        }
        String str2 = map.get("spmcnt");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_spmcnt", str2);
        String str3 = map.get("spmpre");
        if (str3 == null) {
            str3 = "";
        }
        map2.put("_spmpre", str3);
        String str4 = map.get("lzsid");
        if (str4 == null) {
            str4 = "";
        }
        map2.put("_lzsid", str4);
        String str5 = map.get("extendargs");
        if (str5 == null) {
            str5 = "";
        }
        map2.put("_h5ea", str5);
        String str6 = map.get("cna");
        map2.put("_cna", str6 != null ? str6 : "");
        map2.put("_ish5", ProfileManager.VERSION);
        return map2;
    }

    private Map<String, String> d(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        if (str == null) {
            str = "";
        }
        map2.put("_h5url", str);
        String str2 = map.get("extendargs");
        map2.put("_h5ea", str2 != null ? str2 : "");
        map2.put("_ish5", ProfileManager.VERSION);
        return map2;
    }

    private Map<String, String> e(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("logkeyargs");
        if (str == null) {
            str = "";
        }
        map2.put("_lka", str);
        String str2 = map.get("cna");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_cna", str2);
        String str3 = map.get("extendargs");
        map2.put("_h5ea", str3 != null ? str3 : "");
        map2.put("_ish5", ProfileManager.VERSION);
        return map2;
    }

    private Map<String, String> f(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("extendargs");
        if (str == null) {
            str = "";
        }
        map2.put("_h5ea", str);
        map2.put("_ish5", ProfileManager.VERSION);
        return map2;
    }

    public static UTHybridHelper getInstance() {
        return a;
    }

    public void h5UT(Map<String, String> map, Object obj) {
        String str;
        if (map == null || map.size() == 0) {
            str = "dataMap is empty";
        } else {
            String str2 = map.get("functype");
            if (str2 == null) {
                str = "funcType is null";
            } else {
                String str3 = map.get("utjstype");
                if (str3 == null || str3.equals("0") || str3.equals(ProfileManager.VERSION)) {
                    map.remove("functype");
                    Date date = new Date();
                    if (str2.equals("2001")) {
                        a(date, map, obj);
                        return;
                    } else {
                        if (str2.equals("2101")) {
                            a(date, map);
                            return;
                        }
                        return;
                    }
                }
                str = "utjstype should be 1 or 0 or null";
            }
        }
        i.a("h5UT", str);
    }

    public void setH5Url(String str) {
        if (str != null) {
            UTMIVariables.getInstance().setH5Url(str);
        }
    }
}
