package com.bytedance.ug.sdk.luckydog.api.network;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyDogActCommonInterceptor implements Interceptor {
    public static CopyOnWriteArrayList<String> paths = new CopyOnWriteArrayList<>();

    public static void setPaths(List<String> list) {
        paths.clear();
        paths.addAll(list);
    }

    public static boolean checkIsPathInWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = paths;
        if (copyOnWriteArrayList != null) {
            boolean zContains = copyOnWriteArrayList.contains(str);
            if (zContains) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkIsPathInWhiteList called, path is ");
                sb.append(str);
                sb.append(" , result is ");
                sb.append(zContains);
                LuckyDogLogger.i("LuckyDogActCommonInterceptor", StringBuilderCache.release(sb));
            }
            return zContains;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkIsPathInWhiteList called, path is ");
        sb2.append(str);
        sb2.append(" , result is  false");
        LuckyDogLogger.i("LuckyDogActCommonInterceptor", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws JSONException {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(null);
        }
        String path = request.getPath();
        if (!checkIsPathInWhiteList(path)) {
            return chain.proceed(request);
        }
        SsResponse ssResponseProceed = chain.proceed(request);
        parseActCommonInHeader(path, ssResponseProceed);
        return ssResponseProceed;
    }

    public static void updateSetting(JSONObject jSONObject) throws JSONException {
        LuckyDogLogger.i("LuckyDogActCommonInterceptor", "updateSetting invoke");
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(jSONObject.optJSONObject("sdk_key_LuckyDog"), "luckydog_intercept_header_probe"), "path_prefix_list");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof String) {
                    arrayList.add((String) obj);
                }
            }
            setPaths(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.LuckyDogActCommonInterceptor", "uset", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogActCommonInterceptor", O.C("updateSetting error:", e.getLocalizedMessage()));
        }
    }

    private void parseActCommonInHeader(String str, SsResponse ssResponse) throws JSONException {
        JSONObject jSONObject;
        try {
            List<Header> listHeaders = ssResponse.headers();
            String value = "";
            long j = -1;
            long j2 = -1;
            String value2 = "";
            for (int i = 0; i < listHeaders.size(); i++) {
                Header header = listHeaders.get(i);
                if ("luckydog_static_settings_version".equals(header.getName())) {
                    j = Integer.parseInt(header.getValue());
                } else if ("luckydog_dynamic_settings_version".equals(header.getName())) {
                    j2 = Integer.parseInt(header.getValue());
                } else if ("luckydog_base".equals(header.getName())) {
                    value = header.getValue();
                } else if ("luckydog_data".equals(header.getName())) {
                    value2 = header.getValue();
                }
            }
            parseSettingsVersion(j, j2, str);
            String str2 = TokenUnionHelper.getInstance().LIZJ;
            if (TextUtils.isEmpty(str2)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str2);
            }
            jSONObject.put("act_base", value);
            jSONObject.put("act_data", value2);
            if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseActCommonInHeader, jsonObject=");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                LuckyDogLogger.i("LuckyDogActCommonInterceptor", StringBuilderCache.release(sb));
            }
            TokenUnionHelper.getInstance().LIZLLL(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.LuckyDogActCommonInterceptor", "parseActCommonInHeader", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogActCommonInterceptor", e.getLocalizedMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean parseSettingsVersion(long r18, long r20, java.lang.String r22) throws org.json.JSONException {
        /*
            r17 = this;
            com.bytedance.ug.sdk.luckydog.api.network.NetworkManager r0 = com.bytedance.ug.sdk.luckydog.api.network.NetworkManager.getInstance()
            r0.getClass()
            X.151U r0 = X.C151N.LIZ
            com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService$Channel r4 = com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService.Channel.STATIC
            int r0 = X.C151N.LIZJ(r4)
            long r6 = (long) r0
            com.bytedance.ug.sdk.luckydog.api.network.NetworkManager r0 = com.bytedance.ug.sdk.luckydog.api.network.NetworkManager.getInstance()
            r0.getClass()
            com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService$Channel r2 = com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService.Channel.DYNAMIC
            int r0 = X.C151N.LIZJ(r2)
            long r12 = (long) r0
            r8 = r18
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r11 = 1
            java.lang.String r1 = "needle"
            java.lang.String r3 = "LuckyDogActCommonInterceptor"
            r10 = r22
            if (r0 >= 0) goto L9d
            java.lang.String r0 = "/luckycat/activity/settings/get_static_settings/"
            boolean r0 = r0.equals(r10)
            if (r0 != 0) goto L9d
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleSettingsVersion() 触发static 静态settings探针，localStaticVersion = "
            r5.append(r0)
            r5.append(r6)
            java.lang.String r0 = ", staticVersion = "
            r5.append(r0)
            r5.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r3, r0)
            java.lang.Class<com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService> r0 = com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService.class
            com.bytedance.ug.sdk.luckydog.api.ab.IABService r0 = com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager.get(r0)
            com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService r0 = (com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService) r0
            if (r0 == 0) goto L9d
            r0.updateSettingIfNeededFromScene(r4, r1)
            r5 = 0
            com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper.LJFF(r5, r6, r8, r10)
            r5 = 1
        L60:
            r14 = r20
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 >= 0) goto L9c
            java.lang.String r0 = "/luckycat/activity/settings/get_dynamic_settings/"
            boolean r0 = r0.equals(r10)
            if (r0 != 0) goto L9c
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleSettingsVersion() 触发dynamic 动态settings探针，localDynamicVersion = "
            r4.append(r0)
            r4.append(r12)
            java.lang.String r0 = ", dynamicVersion = "
            r4.append(r0)
            r4.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r3, r0)
            java.lang.Class<com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService> r0 = com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService.class
            com.bytedance.ug.sdk.luckydog.api.ab.IABService r0 = com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager.get(r0)
            com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService r0 = (com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService) r0
            if (r0 == 0) goto L9c
            r0.updateSettingIfNeededFromScene(r2, r1)
            r5 = 1
            r16 = r10
            com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper.LJFF(r11, r12, r14, r16)
        L9c:
            return r5
        L9d:
            r5 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.network.LuckyDogActCommonInterceptor.parseSettingsVersion(long, long, java.lang.String):boolean");
    }
}
