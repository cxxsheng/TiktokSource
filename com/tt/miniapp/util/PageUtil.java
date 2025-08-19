package com.tt.miniapp.util;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PageUtil {
    public static String getQuery(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit.length <= 1) {
            return "";
        }
        return strArrSplit[1];
    }

    public static String getCleanPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains(".")) {
            str = str.substring(0, str.indexOf("."));
        }
        if (str.contains("?")) {
            str = str.substring(0, str.indexOf("?"));
        }
        if (str.contains("&")) {
            return str.substring(0, str.indexOf("&"));
        }
        return str;
    }

    public static TreeMap<String, String> getOrderedQuery(Uri uri) {
        Set<String> queryParameterNames;
        TreeMap<String, String> treeMap = new TreeMap<>();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                treeMap.put(str, uri.getQueryParameter(str));
            }
        }
        return treeMap;
    }

    public static String[] getPathAndQuery(String str) {
        String[] strArr = {"", ""};
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String[] strArrSplit = str.split("\\?");
        int i = 0;
        if (strArrSplit.length > 1) {
            strArr[0] = AppConfigParser.cutHtmlSuffix(strArrSplit[0]);
            strArr[1] = strArrSplit[1];
        } else {
            strArr[0] = AppConfigParser.cutHtmlSuffix(strArrSplit[0]);
            strArr[1] = "";
        }
        do {
            if (strArr[i] == null) {
                strArr[i] = "";
            }
            i++;
        } while (i < 2);
        return strArr;
    }

    public static Map<String, String> getQueryMap(String str) {
        HashMap map = new HashMap();
        if (str == null) {
            return map;
        }
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return map;
    }

    public static JSONObject getQueryObject(Uri uri) throws JSONException {
        Set<String> queryParameterNames;
        JSONObject jSONObject = new JSONObject();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                try {
                    jSONObject.put(str, uri.getQueryParameter(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.uti.pag16", "getQueryObject", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
        }
        return jSONObject;
    }

    public static boolean isPageValidate(AppConfig appConfig, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return appConfig.isPagePathValid(AppConfigParser.getPagePath(str));
    }

    public static boolean equalQuery(String str, String str2) {
        try {
            return getOrderedQuery(Uri.parse(O.C("http://", str))).equals(getOrderedQuery(Uri.parse(O.C("http://", str2))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pag16", "equalQuery", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return false;
        }
    }

    public static boolean isTabPage(String str, AppConfig appConfig) {
        if (appConfig == null || appConfig.getTabBar().getTabs().isEmpty() || TextUtils.isEmpty(str)) {
            return false;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        Iterator<TabBar.TabContent> it = appConfig.getTabBar().getTabs().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().pagePath, str)) {
                return true;
            }
        }
        return false;
    }
}
