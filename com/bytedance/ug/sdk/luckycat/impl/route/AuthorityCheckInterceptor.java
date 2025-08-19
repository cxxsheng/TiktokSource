package com.bytedance.ug.sdk.luckycat.impl.route;

import X.C0WOD;
import X.C1155510g4A;
import X.C1160410gC4;
import X.C5771026s;
import X.C818870Vxa;
import X.C823180WAv;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class AuthorityCheckInterceptor implements LuckyRouteInterceptor {
    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    public static boolean isEnableH5SafeAuthority() {
        JSONObject jSONObjectOptJSONObject;
        C1155510g4A c1155510g4A = C818870Vxa.LIZ.LIZ;
        c1155510g4A.LIZ();
        JSONObject jSONObject = c1155510g4A.c;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("domain_safe")) == null || jSONObjectOptJSONObject.optInt("enable_safe_check", -1) != 1 || jSONObjectOptJSONObject.optInt("enable_h5_safe_check", -1) != 1) {
            return false;
        }
        return true;
    }

    public static boolean isH5SafeAuthority(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        sb.append(" isLuckyCatH5Url");
        boolean zShouldInterceptSafe = true;
        if (isEnableH5SafeAuthority()) {
            zShouldInterceptSafe = true ^ shouldInterceptSafe(str, sb);
        } else {
            shouldInterceptSafe(str, sb);
        }
        sb.append(" isSafeAuthority=");
        sb.append(zShouldInterceptSafe);
        C1160410gC4.LIZJ("AuthorityCheckInterceptor", sb.toString());
        return zShouldInterceptSafe;
    }

    public static Pair<Boolean, JSONObject> isEnableSafeAuthority(StringBuilder sb) {
        Pair<Boolean, JSONObject> pair = new Pair<>(Boolean.FALSE, new JSONObject());
        C1155510g4A c1155510g4A = C818870Vxa.LIZ.LIZ;
        c1155510g4A.LIZ();
        JSONObject jSONObject = c1155510g4A.c;
        if (jSONObject == null) {
            sb.append(" luckyCatSettingsNull");
            return pair;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domain_safe");
        if (jSONObjectOptJSONObject == null) {
            sb.append(" domainSafeNull");
            return pair;
        }
        Pair<Boolean, JSONObject> pair2 = new Pair<>(pair.first, jSONObjectOptJSONObject);
        if (jSONObjectOptJSONObject.optInt("enable_safe_check", -1) != 1) {
            sb.append(" safeCheckDisable");
            return pair2;
        }
        return new Pair<>(Boolean.TRUE, pair2.second);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean intercept(com.bytedance.ug.sdk.route.LuckyRouteRequest r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r10.getUrl()
            r8 = 0
            if (r4 == 0) goto L6c
            boolean r0 = X.C1155470g46.LJIIL(r4)
            if (r0 == 0) goto L6c
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            boolean r0 = r0.enableBulletContainer(r4)
            if (r0 != 0) goto L6c
            java.lang.String r0 = " isLuckyCatLynxUrl"
            r1.append(r0)
            boolean r5 = shouldInterceptSafe(r4, r1)
        L25:
            boolean r0 = X.C1155470g46.LJIIJJI(r4)
            if (r0 == 0) goto L34
            java.lang.String r0 = " isLuckyCatLynxPopupUrl"
            r1.append(r0)
            boolean r5 = shouldInterceptSafe(r4, r1)
        L34:
            boolean r0 = X.C1155470g46.LJIIJ(r4)
            if (r0 == 0) goto L49
            java.lang.String r0 = " isLuckyCatH5Url"
            r1.append(r0)
            boolean r0 = isEnableH5SafeAuthority()
            if (r0 == 0) goto L68
            boolean r5 = shouldInterceptSafe(r4, r1)
        L49:
            int r0 = r1.length()
            java.lang.String r6 = "AuthorityCheckInterceptor"
            if (r0 <= 0) goto L60
            java.lang.String r0 = " intercepted="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            X.C1160410gC4.LIZJ(r6, r0)
        L60:
            if (r5 == 0) goto Ld1
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            goto L70
        L68:
            shouldInterceptSafe(r4, r1)
            goto L49
        L6c:
            r5 = 0
            if (r4 == 0) goto L34
            goto L25
        L70:
            java.lang.String r0 = "schema"
            r7.put(r0, r4)     // Catch: org.json.JSONException -> La2
            java.lang.String r1 = "intercept_settings"
            java.lang.String r0 = "app_settings"
            r7.put(r1, r0)     // Catch: org.json.JSONException -> La2
            java.lang.String r3 = X.C1155470g46.LJFF(r4)     // Catch: org.json.JSONException -> La2
            if (r3 == 0) goto L98
            java.lang.String r0 = "?"
            int r2 = r3.indexOf(r0)     // Catch: org.json.JSONException -> La2
            r0 = -1
            java.lang.String r1 = "open_url"
            if (r2 != r0) goto L91
            r7.put(r1, r3)     // Catch: org.json.JSONException -> La2
            goto L98
        L91:
            java.lang.String r0 = r3.substring(r8, r2)     // Catch: org.json.JSONException -> La2
            r7.put(r1, r0)     // Catch: org.json.JSONException -> La2
        L98:
            java.lang.String r1 = "is_popup"
            boolean r0 = X.C1155470g46.LJIIJJI(r4)     // Catch: org.json.JSONException -> La2
            r7.put(r1, r0)     // Catch: org.json.JSONException -> La2
            goto Lb1
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.lu.im.rou.aut5"
            java.lang.String r2 = "int"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lb1:
            java.lang.String r0 = "lucky_Intercept_no_safe_host_schema"
            X.C1156380g5Z.onAppLogEvent(r0, r7)
            com.bytedance.ug.sdk.route.IRouteRequestCallback r1 = r10.routeRequestCallback
            java.lang.String r0 = "authority fail"
            r1.onFail(r0)
            java.lang.Class<com.bytedance.ug.sdk.luckydog.service.ILuckyDogService> r0 = com.bytedance.ug.sdk.luckydog.service.ILuckyDogService.class
            com.bytedance.ug.sdk.service.IUgService r1 = com.bytedance.ug.sdk.service.UgServiceMgr.get(r0)
            com.bytedance.ug.sdk.luckydog.service.ILuckyDogService r1 = (com.bytedance.ug.sdk.luckydog.service.ILuckyDogService) r1
            if (r1 == 0) goto Ld2
            java.lang.String r0 = "AuthorityCheckInterceptor.intercept"
            r1.LJJLIIIJL(r0)
        Lcc:
            java.lang.String r0 = "UG容器域名白名单拦截(appSettings)"
            X.C823180WAv.LIZ(r0)
        Ld1:
            return r5
        Ld2:
            java.lang.String r0 = "intercepted, luckyDogServiceImpl is null"
            X.C1160410gC4.LIZJ(r6, r0)
            goto Lcc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.route.AuthorityCheckInterceptor.intercept(com.bytedance.ug.sdk.route.LuckyRouteRequest):boolean");
    }

    public static Pair<String, String> parseUrl(String str, StringBuilder sb) {
        try {
            Uri uri = Uri.parse(C0WOD.LIZ(str));
            String scheme = uri.getScheme();
            String authority = uri.getAuthority();
            if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(authority)) {
                return new Pair<>(scheme, authority);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.rou.aut5", "paur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(" parseAuthorityError=");
            sb.append(e.getMessage());
            return null;
        }
    }

    public static boolean verifyHost(String str, String str2) {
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

    public static boolean isInSafeAuthorityList(String str, String str2) {
        Boolean bool = (Boolean) isEnableSafeAuthority(new StringBuilder()).first;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Service: isInSafeAuthorityList, enable = ");
        sb.append(bool);
        sb.append(", scheme = ");
        sb.append(str);
        sb.append(", authority = ");
        sb.append(str2);
        C1160410gC4.LIZJ("AuthorityCheckInterceptor", StringBuilderCache.release(sb));
        if (!bool.booleanValue()) {
            return true;
        }
        return !shouldIntercept(str, str2, r3);
    }

    public static boolean shouldInterceptSafe(String str, StringBuilder sb) {
        JSONArray jSONArray;
        String strLIZ = C0WOD.LIZ(str);
        if (TextUtils.isEmpty(strLIZ)) {
            C1160410gC4.LIZJ("AuthorityCheckInterceptor", "shouldInterceptSafe url is null");
            return true;
        }
        if (LuckyCatConfigManager.getInstance().isDebug()) {
            String host = Uri.parse(strLIZ).getHost();
            C1160410gC4.LIZJ("AuthorityCheckInterceptor", "shouldIntercept, patter: host:" + host);
            if (!TextUtils.isEmpty(host) && ((!TextUtils.isEmpty(host) && Pattern.matches("(((25[0-5]|2[0-4]d|((1\\d{2})|([1-9]?\\d)))\\.){3}(25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d))))(\\:([0-9]|[1-9]\\d{1,3}|[1-5]\\d{4}|6[0-4]\\d{4}|65[0-4]\\d{2}|655[0-2]\\d|6553[0-5]))?", host)) || LuckyCatUtils.LJ(host))) {
                C1160410gC4.LIZJ("AuthorityCheckInterceptor", "shouldIntercept, patter: true, host:" + host);
                return false;
            }
        }
        if (!"https".equals(Uri.parse(strLIZ).getScheme())) {
            C1160410gC4.LIZJ("AuthorityCheckInterceptor", "shouldInterceptSafe url is not https");
            return true;
        }
        try {
            Pair<Boolean, JSONObject> pairIsEnableSafeAuthority = isEnableSafeAuthority(sb);
            Boolean bool = (Boolean) pairIsEnableSafeAuthority.first;
            if (!bool.booleanValue()) {
                C1160410gC4.LIZJ("AuthorityCheckInterceptor", "shouldIntercept enableSafeAuthority = false");
                return false;
            }
            JSONObject jSONObject = (JSONObject) pairIsEnableSafeAuthority.second;
            if (jSONObject == null || (jSONArray = jSONObject.optJSONArray("safe_domain_list")) == null) {
                jSONArray = new JSONArray();
            }
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_default_domain");
            if (!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) {
                jSONArray.put("bytegecko.com");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            Uri uri = Uri.parse(strLIZ);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(uri)");
            boolean z = !C5771026s.LIZ(uri, arrayList);
            sb.append("enableSafeAuthority=" + bool);
            sb.append(", schema host=" + Uri.parse(strLIZ).getHost());
            sb.append(", safe_domain_list" + arrayList.toString());
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.rou.aut5", "shointsaf", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("AuthorityCheckInterceptor", "Exception:" + e.getMessage());
            return false;
        }
    }

    public static boolean isInSafeAuthorityList(JSONObject jSONObject, String str, StringBuilder sb) {
        JSONArray jSONArray;
        if (jSONObject == null || (jSONArray = jSONObject.optJSONArray("safe_domain_list")) == null) {
            jSONArray = new JSONArray();
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_default_domain");
        boolean z = true;
        if (!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) {
            jSONArray.put("bytegecko.com");
        }
        if (str != null && jSONArray.length() > 0) {
            int length = jSONArray.length();
            sb.append(" safeDomainListLength=");
            sb.append(length);
            sb.append(" ,safeDomainList=");
            sb.append(jSONArray.toString());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            for (int i = 0; i < length; i++) {
                if (verifyHost(str, jSONArray.optString(i))) {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        sb.append(" isSafeAuthority=");
        sb.append(z);
        return z;
    }

    public static boolean shouldIntercept(String str, String str2, StringBuilder sb) {
        if (LuckyCatConfigManager.getInstance().isDebug() && !TextUtils.isEmpty(str2) && ((!TextUtils.isEmpty(str2) && Pattern.matches("(((25[0-5]|2[0-4]d|((1\\d{2})|([1-9]?\\d)))\\.){3}(25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d))))(\\:([0-9]|[1-9]\\d{1,3}|[1-5]\\d{4}|6[0-4]\\d{4}|65[0-4]\\d{2}|655[0-2]\\d|6553[0-5]))?", str2)) || LuckyCatUtils.LJ(str2))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldIntercept, patter: true, authority:");
            sb2.append(str2);
            C1160410gC4.LIZJ("AuthorityCheckInterceptor", StringBuilderCache.release(sb2));
            return false;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_intercept_host_is_null");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue() && (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shouldIntercept, authority=");
            sb3.append(str2);
            sb3.append(", schema=");
            sb3.append(str);
            C1160410gC4.LIZJ("AuthorityCheckInterceptor", StringBuilderCache.release(sb3));
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        Pair<Boolean, JSONObject> pairIsEnableSafeAuthority = isEnableSafeAuthority(sb);
        Boolean bool = (Boolean) pairIsEnableSafeAuthority.first;
        sb.append(" enableSafeAuthority=");
        sb.append(bool);
        if (bool.booleanValue()) {
            JSONObject jSONObject = (JSONObject) pairIsEnableSafeAuthority.second;
            if ("https".equals(str) && isInSafeAuthorityList(jSONObject, str2, sb)) {
                return false;
            }
            return true;
        }
        if (!LuckyCatConfigManager.getInstance().isDebug()) {
            return false;
        }
        JSONObject jSONObject2 = (JSONObject) pairIsEnableSafeAuthority.second;
        if ("https".equals(str) && isInSafeAuthorityList(jSONObject2, str2, sb)) {
            return false;
        }
        C823180WAv.LIZ("schema域名没有appSettings白名单内");
        return false;
    }
}
