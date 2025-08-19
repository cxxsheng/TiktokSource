package com.bytedance.ug.sdk.luckycat.impl.utils;

import X.C1144150flq;
import X.C1155470g46;
import X.C1156380g5Z;
import X.C1158560g95;
import X.C1160410gC4;
import X.C5771026s;
import X.C818870Vxa;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatUtils {
    public static final List<String> LIZ = new ArrayList<String>() { // from class: com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils.1
        {
            add("snssdk.com");
            add("polaris");
        }
    };

    public static C1144150flq LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("reward_amount", 0);
        String strOptString = jSONObject.optString("reward_type");
        if (iOptInt <= 0) {
            iOptInt = jSONObject.optInt("amount");
        }
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jSONObject.optString("amount_type");
        }
        LIZ(strOptString);
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_CONTENT);
        C1144150flq c1144150flq = new C1144150flq();
        c1144150flq.LIZ = iOptInt;
        c1144150flq.LIZIZ = strOptString2;
        c1144150flq.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        return c1144150flq;
    }

    public static boolean LIZLLL(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("loading_manual_finished");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                if (Integer.parseInt(queryParameter) > 0) {
                    return true;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.LuckyCatUtils", "isEnableLoadingManualFinished", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str.hashCode()) {
            case 113031:
                if (!str.equals("rmb")) {
                }
                break;
            case 3046195:
                if (!str.equals("cash")) {
                }
                break;
            case 3178592:
                if (!str.equals("gold")) {
                }
                break;
            case 109264530:
                if (!str.equals("score")) {
                }
                break;
        }
    }

    public static boolean LJ(String str) {
        String strSubstring;
        boolean zMatches;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int iIndexOf = str.indexOf("[");
        int iIndexOf2 = str.indexOf("]");
        if (iIndexOf != -1 && iIndexOf2 != -1 && iIndexOf < iIndexOf2) {
            int i = iIndexOf + 1;
            if (i < str.length() && iIndexOf2 < str.length()) {
                strSubstring = str.substring(i, iIndexOf2);
            } else {
                strSubstring = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isIPV6, host=");
            sb.append(strSubstring);
            C1160410gC4.LIZJ("LuckyCatUtils", StringBuilderCache.release(sb));
            boolean zMatches2 = Pattern.matches("(([0-9a-fA-F]{1,4}:){7,7}[0-9a-fA-F]{1,4}|([0-9a-fA-F]{1,4}:){1,7}:|([0-9a-fA-F]{1,4}:){1,6}:[0-9a-fA-F]{1,4}|([0-9a-fA-F]{1,4}:){1,5}(:[0-9a-fA-F]{1,4}){1,2}|([0-9a-fA-F]{1,4}:){1,4}(:[0-9a-fA-F]{1,4}){1,3}|([0-9a-fA-F]{1,4}:){1,3}(:[0-9a-fA-F]{1,4}){1,4}|([0-9a-fA-F]{1,4}:){1,2}(:[0-9a-fA-F]{1,4}){1,5}|[0-9a-fA-F]{1,4}:((:[0-9a-fA-F]{1,4}){1,6})|:((:[0-9a-fA-F]{1,4}){1,7}|:)|fe80:(:[0-9a-fA-F]{0,4}){0,4}%[0-9a-zA-Z]{1,}|::(ffff(:0{1,4}){0,1}:){0,1}((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.){3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])|([0-9a-fA-F]{1,4}:){1,4}:((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.){3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9]))", strSubstring);
            int i2 = iIndexOf2 + 2;
            if (i2 < str.length()) {
                String strSubstring2 = str.substring(i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isIPV6, port=");
                sb2.append(strSubstring);
                C1160410gC4.LIZJ("LuckyCatUtils", StringBuilderCache.release(sb2));
                zMatches = Pattern.matches("([0-9]|[1-9]\\d{1,3}|[1-5]\\d{4}|6[0-4]\\d{3}|65[0-4]\\d{2}|655[0-2]\\d|6553[0-5])", strSubstring2);
            } else {
                zMatches = true;
            }
            if (!zMatches2 || !zMatches) {
                return false;
            }
            return true;
        }
        return Pattern.matches("(([0-9a-fA-F]{1,4}:){7,7}[0-9a-fA-F]{1,4}|([0-9a-fA-F]{1,4}:){1,7}:|([0-9a-fA-F]{1,4}:){1,6}:[0-9a-fA-F]{1,4}|([0-9a-fA-F]{1,4}:){1,5}(:[0-9a-fA-F]{1,4}){1,2}|([0-9a-fA-F]{1,4}:){1,4}(:[0-9a-fA-F]{1,4}){1,3}|([0-9a-fA-F]{1,4}:){1,3}(:[0-9a-fA-F]{1,4}){1,4}|([0-9a-fA-F]{1,4}:){1,2}(:[0-9a-fA-F]{1,4}){1,5}|[0-9a-fA-F]{1,4}:((:[0-9a-fA-F]{1,4}){1,6})|:((:[0-9a-fA-F]{1,4}){1,7}|:)|fe80:(:[0-9a-fA-F]{0,4}){0,4}%[0-9a-zA-Z]{1,}|::(ffff(:0{1,4}){0,1}:){0,1}((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.){3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])|([0-9a-fA-F]{1,4}:){1,4}:((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.){3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9]))", str);
    }

    public static boolean LJFF(String str) {
        String host;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zLJIIIZ = C1155470g46.LJIIIZ(str);
        if (!zLJIIIZ && !C1155470g46.LJIILIIL(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!zLJIIIZ) {
            str = C1155470g46.LIZLLL(uri);
        }
        if (TextUtils.isEmpty(str) || (host = Uri.parse(str).getHost()) == null) {
            return false;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            if (LJII(host, (String) it.next())) {
                return true;
            }
        }
        List<String> safeHostList = LuckyCatConfigManager.getInstance().getSafeHostList();
        if (safeHostList != null) {
            Iterator<String> it2 = safeHostList.iterator();
            while (it2.hasNext()) {
                if (LJII(host, it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        String strLIZJ;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zLJIIIZ = C1155470g46.LJIIIZ(str);
        if (!zLJIIIZ) {
            if (!C1155470g46.LJIILIIL(str)) {
                return false;
            }
            strLIZJ = C1155470g46.LIZJ(str);
        } else {
            strLIZJ = str;
        }
        if (C1155470g46.LJII(str)) {
            if (!zLJIIIZ) {
                str = C1155470g46.LIZLLL(Uri.parse(str));
            }
            strLIZJ = str;
        }
        if (TextUtils.isEmpty(strLIZJ) || TextUtils.isEmpty(strLIZJ)) {
            return false;
        }
        Uri uri = Uri.parse(strLIZJ);
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        if (LuckyCatConfigManager.getInstance().isDebug() && ((!TextUtils.isEmpty(host) && Pattern.matches("(((25[0-5]|2[0-4]d|((1\\d{2})|([1-9]?\\d)))\\.){3}(25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d))))(\\:([0-9]|[1-9]\\d{1,3}|[1-5]\\d{4}|6[0-4]\\d{4}|65[0-4]\\d{2}|655[0-2]\\d|6553[0-5]))?", host)) || LJ(host))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldIntercept, Pattern authority:");
            sb.append(host);
            C1160410gC4.LIZJ("LuckyCatUtils", StringBuilderCache.release(sb));
            return true;
        }
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService == null) {
            C1160410gC4.LIZJ("LuckyCatUtils", "isAllowDomain, luckyDogService == null");
            return true;
        }
        boolean z = !iLuckyDogService.firstStaticSettingHasRequestBack();
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_hostwhite_not_depend_static_settings");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue()) {
            z = false;
        }
        if (iLuckyDogService.enableStaticSettingService() && !z && !iLuckyDogService.isDowngradeScheme()) {
            Object staticSettingsByKey = iLuckyDogService.getStaticSettingsByKey("data.common_info.extra.container.enable_domain_allowlist");
            if (!(staticSettingsByKey instanceof Boolean) || !((Boolean) staticSettingsByKey).booleanValue()) {
                return true;
            }
            Object staticSettingsByKey2 = iLuckyDogService.getStaticSettingsByKey("data.common_info.extra.container.domain_allowlist");
            if (!(staticSettingsByKey2 instanceof JSONArray)) {
                return false;
            }
            JSONArray jSONArray = (JSONArray) staticSettingsByKey2;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("safeList: ");
            sb2.append(arrayList.toString());
            C1160410gC4.LIZ("LuckyCatUtils", StringBuilderCache.release(sb2));
            return C5771026s.LIZ(uri, arrayList);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isAllowDomain, enableStaticSettingService == ");
        sb3.append(iLuckyDogService.enableStaticSettingService());
        sb3.append(", noFirstRequestStaticSetting= ");
        sb3.append(z);
        sb3.append(", isDowngradeScheme=");
        sb3.append(iLuckyDogService.isDowngradeScheme());
        C1160410gC4.LIZJ("LuckyCatUtils", StringBuilderCache.release(sb3));
        return true;
    }

    public static boolean LJII(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.equals(str, str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(str2);
            if (!str.endsWith(StringBuilderCache.release(sb))) {
                return false;
            }
        }
        return true;
    }

    public static void LJI(WebView webView, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("report_type");
            String strOptString2 = jSONObject.optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (strOptString.equals("slardar")) {
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                String strOptString3 = jSONObject2.optString("service_name");
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("metric");
                C1158560g95.onMonitorEvent(strOptString3, JSONObjectProtectorUtils.getInt(jSONObject2, "status"), jSONObject2.optJSONObject("duration"), jSONObject2.optJSONObject("category"), jSONObjectOptJSONObject2, jSONObject2.optJSONObject("extra_value"));
                return;
            }
            if (strOptString.equals("tea")) {
                JSONObject jSONObject3 = new JSONObject(strOptString2);
                C1156380g5Z.onAppLogEvent(JSONObjectProtectorUtils.getString(jSONObject3, "service_name"), jSONObject3);
                return;
            }
            if (!strOptString.equals("hybird") && !strOptString.equals("hybrid")) {
                if (strOptString.equals("alog") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    C1160410gC4.LIZJ(jSONObjectOptJSONObject.optString("tag", "luckycat_fe_alog_tag"), jSONObjectOptJSONObject.optString("value"));
                    return;
                }
                return;
            }
            JSONObject jSONObject4 = new JSONObject(strOptString2);
            String strOptString4 = jSONObject4.optString("service_name");
            JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("category");
            JSONObject jSONObjectOptJSONObject4 = jSONObject4.optJSONObject("metric");
            JSONObject jSONObjectOptJSONObject5 = jSONObject4.optJSONObject("extra_value");
            String strOptString5 = jSONObject4.optString("url");
            jSONObject4.optString("type");
            C1158560g95.LIZIZ(webView, strOptString5, strOptString4, jSONObjectOptJSONObject3, jSONObjectOptJSONObject4, jSONObjectOptJSONObject5, jSONObject4.optInt("may_sample"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.LuckyCatUtils", "re", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
