package com.bytedance.ug.sdk.luckycat.container.inject;

import X.C1155470g46;
import X.C1156380g5Z;
import X.C1157260g6z;
import X.C1159330gAK;
import X.C1160410gC4;
import X.C818870Vxa;
import X.InterfaceC1157170g6q;
import X.InterfaceC1157210g6u;
import X.InterfaceC1157240g6x;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.model.InjectDataRule;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class InjectDataManager implements InterfaceC1157170g6q {
    public volatile CopyOnWriteArrayList<JSONObject> mPrefetchApiDataList = new CopyOnWriteArrayList<>();
    public WeakReference<WebView> webViewWeakReference;

    @Override // com.bytedance.ug.sdk.service.IUgService
    public String name() {
        return "com.bytedance.ug.sdk.luckycat.container.inject.InjectDataManager";
    }

    @Override // X.InterfaceC1157170g6q
    public boolean isEnable() {
        return checkIfNeedInjectForGlobal();
    }

    public boolean checkIfNeedInjectForGlobal() {
        JSONObject config = getConfig();
        if (config == null) {
            return false;
        }
        return config.optBoolean("global_enable_injected", false);
    }

    @Override // X.InterfaceC1157170g6q
    public void clearPrefetchApiData() {
        if (this.mPrefetchApiDataList != null) {
            C1160410gC4.LIZJ("InjectDataManager", "clearPrefetchApiData");
            this.mPrefetchApiDataList.clear();
        }
    }

    public JSONObject getConfig() {
        Object objLJIIJJI = C818870Vxa.LIZ.LJIIJJI("luckycat_inject_config");
        if (objLJIIJJI instanceof JSONObject) {
            return (JSONObject) objLJIIJJI;
        }
        return null;
    }

    @Override // X.InterfaceC1157170g6q
    public boolean checkIfNeedInjectByUrl(String str) {
        return checkIfNeedInject(str);
    }

    public boolean checkIfNeedInjectPrefetchApiData(String str) {
        JSONObject itemRuleByPageUrl = getItemRuleByPageUrl(str);
        if (itemRuleByPageUrl != null) {
            return itemRuleByPageUrl.optBoolean("is_need_prefetch_data", true);
        }
        return false;
    }

    private JSONArray convertListToArray(List<JSONObject> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public boolean checkIfNeedInject(String str) {
        JSONObject itemRuleByPageUrl;
        if (TextUtils.isEmpty(str) || (itemRuleByPageUrl = getItemRuleByPageUrl(str)) == null) {
            return false;
        }
        return itemRuleByPageUrl.optBoolean("enable_injected", false);
    }

    private JSONObject getItemRuleByPageUrl(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject config = getConfig();
        if (config == null || (jSONObjectOptJSONObject = config.optJSONObject("rules")) == null) {
            return null;
        }
        if (!C1155470g46.LJIIIZ(str)) {
            str = C1155470g46.LIZJ(str);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(Uri.parse(str).getPath());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemRuleByPageUrl, itemRule is ");
        sb.append(jSONObjectOptJSONObject2);
        C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb));
        return jSONObjectOptJSONObject2;
    }

    private JSONObject getSettingsDataForInject(String str) throws JSONException {
        Object objLJIIJ;
        JSONObject itemRuleByPageUrl = getItemRuleByPageUrl(str);
        if (itemRuleByPageUrl == null) {
            return new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = itemRuleByPageUrl.optJSONArray("settings_keys");
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (-1 != strOptString.indexOf("sdk_key_LuckyCat")) {
                    strOptString = strOptString.substring(strOptString.indexOf(".") + 1);
                }
                LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                luckyCatSettingsManger.getClass();
                if (strOptString != null && !"".equals(strOptString)) {
                    objLJIIJ = luckyCatSettingsManger.LJIIJ(strOptString.split("\\."));
                } else {
                    objLJIIJ = null;
                }
                if (objLJIIJ == null) {
                    jSONObject.put(strOptString, "");
                } else {
                    jSONObject.put(strOptString, objLJIIJ);
                }
                C1160410gC4.LIZJ("InjectDataManager", "getSettingsDataForInject, item key is  " + strOptString + ", item value is " + objLJIIJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.inject.InjectDataManager", "getSettingsDataForInject", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    private JSONObject getCatInjectData(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (z) {
            try {
                jSONObject.put("SETTINGS_DATA", getSettingsDataForInject(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.inject.InjectDataManager", "getCatInjectData", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getWindowInjectData exception, pageUrl: ");
                sb.append(str);
                sb.append(", error: ");
                sb.append(th.getMessage());
                C1160410gC4.LIZIZ("InjectDataManager", StringBuilderCache.release(sb));
                return jSONObject;
            }
        }
        jSONObject.put("STORAGE_DATA", getStorageDataForInject(str, z));
        return jSONObject;
    }

    private JSONObject getStorageDataForInject(String str, boolean z) throws JSONException {
        JSONObject itemRuleByPageUrl;
        ArrayList arrayList = new ArrayList();
        if (z && (itemRuleByPageUrl = getItemRuleByPageUrl(str)) != null) {
            List list = (List) GsonProtectorUtils.fromJson(new Gson(), itemRuleByPageUrl.optString("storage_keys"), new TypeToken<ArrayList<String>>() { // from class: X.089h
            }.getType());
            if (!list.isEmpty()) {
                arrayList.addAll(list);
            }
        }
        String queryParameter = Uri.parse(str).getQueryParameter("storage_keys");
        if (!TextUtils.isEmpty(queryParameter)) {
            for (String str2 : queryParameter.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            try {
                Object objLIZIZ = ContainerLocalStorage.LIZ().LIZIZ(str3);
                if (objLIZIZ == null) {
                    jSONObject.put(str3, "");
                } else {
                    jSONObject.put(str3, objLIZIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getStorageDataForInject, item key is  ");
                sb.append(str3);
                sb.append(", item value is ");
                sb.append(objLIZIZ);
                C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.inject.InjectDataManager", "getStorageDataForInject", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getStorageDataForInject: url = ");
        sb2.append(str);
        sb2.append(", storage = ");
        sb2.append(jSONObject);
        C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb2));
        return jSONObject;
    }

    @Override // X.InterfaceC1157170g6q
    public void addPrefetchApiData(JSONObject jSONObject, InterfaceC1157210g6u interfaceC1157210g6u) throws JSONException {
        C1160410gC4.LIZJ("InjectDataManager", "addPrefetchApiData");
        this.mPrefetchApiDataList.add(jSONObject);
        WeakReference<WebView> weakReference = this.webViewWeakReference;
        if (weakReference != null && weakReference.get() != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("PREFETCH_DATA", convertListToArray(this.mPrefetchApiDataList));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.inject.InjectDataManager", "addPrefetchApiData", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1160410gC4.LIZJ("InjectDataManager", "injectApiData is " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            if (LuckyCatConfigManager.getInstance().isDebug()) {
                String strOptString = jSONObject.optString("request");
                Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetchAPi数据回来了，分批注入，当前注入的API请求内容为");
                sb.append(strOptString);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appContext, StringBuilderCache.release(sb), 0));
            }
            C1160410gC4.LIZJ("InjectDataManager", "async injectData");
            injectData(this.webViewWeakReference.get(), "INJECTED_API_DATA", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), interfaceC1157210g6u);
        }
    }

    @Override // X.InterfaceC1157170g6q
    public JSONObject getInjectData(String str, boolean z) {
        boolean z2;
        JSONObject catInjectData;
        String strLIZJ;
        JSONObject jSONObjectOptJSONObject;
        boolean zBooleanValue;
        InterfaceC1157170g6q interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
        boolean z3 = true;
        boolean zOptBoolean = false;
        if (interfaceC1157170g6q != null && interfaceC1157170g6q.isEnable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (interfaceC1157170g6q == null || !interfaceC1157170g6q.checkIfNeedInjectByUrl(str)) {
            z3 = false;
        }
        JSONObject jSONObject = null;
        if (!z && !z2) {
            catInjectData = null;
        } else {
            C1160410gC4.LIZJ("InjectDataManager", "enable inject for global $enableInjectGlobal enable inject for url $enableInjectForUrl");
            catInjectData = getCatInjectData(str, z3);
        }
        if (catInjectData == null) {
            catInjectData = new JSONObject();
        }
        try {
            ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
            if (!TextUtils.isEmpty(str) && iLuckyDogService != null) {
                catInjectData.put("DOG_SETTINGS_DATA", iLuckyDogService.getDogInjectSettingsByUrl(str));
                ILuckyDogService iLuckyDogService2 = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
                if (C1155470g46.LJIIIZ(str)) {
                    strLIZJ = str;
                } else {
                    strLIZJ = C1155470g46.LIZJ(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url=");
                sb.append(str);
                sb.append(",originUrl=");
                sb.append(strLIZJ);
                C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(strLIZJ)) {
                    String path = Uri.parse(strLIZJ).getPath();
                    if (iLuckyDogService2 != null && !TextUtils.isEmpty(path)) {
                        Object staticSettingsByKey = iLuckyDogService2.getStaticSettingsByKey("data.common_info.fe_rules.inject_rules.global_enable_injected");
                        if (staticSettingsByKey instanceof Boolean) {
                            zBooleanValue = ((Boolean) staticSettingsByKey).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Object staticSettingsByKey2 = iLuckyDogService2.getStaticSettingsByKey("data.common_info.fe_rules.inject_rules.url2rule_map");
                        if (staticSettingsByKey2 instanceof JSONObject) {
                            jSONObjectOptJSONObject = ((JSONObject) staticSettingsByKey2).optJSONObject(path);
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("url = ");
                        sb2.append(str);
                        sb2.append(", settingsService: ");
                        sb2.append(iLuckyDogService2);
                        sb2.append(", path: ");
                        sb2.append(path);
                        C1160410gC4.LIZIZ("InjectDataManager", StringBuilderCache.release(sb2));
                        jSONObjectOptJSONObject = null;
                        zBooleanValue = false;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable_injected", false);
                    }
                    if (zOptBoolean && zBooleanValue) {
                        jSONObject = jSONObjectOptJSONObject;
                    }
                    Uri uri = Uri.parse(str);
                    catInjectData.put("STATIC_SETTINGS_DATA", iLuckyDogService.getInjectStaticSettingsData(str, getSettingsKeys(jSONObject, "static_settings_keys", "static_settings_keys_decoded", uri)));
                    catInjectData.put("POLLING_SETTINGS_DATA", iLuckyDogService.getInjectPollSettingsData(str, getSettingsKeys(jSONObject, "polling_settings_keys", "polling_settings_keys_decoded", uri)));
                    catInjectData.put("DYNAMIC_SETTINGS_DATA", iLuckyDogService.getInjectDynamicSettingsData(str, getSettingsKeys(jSONObject, "dynamic_settings_keys", "dynamic_settings_keys_decoded", uri)));
                    reportInjectSettings(catInjectData, uri, path);
                }
                catInjectData.put("fallbackConfig", iLuckyDogService.getFallbackConfigData(str));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("url = ");
                sb3.append(str);
                sb3.append(", service = ");
                sb3.append(iLuckyDogService);
                C1160410gC4.LIZIZ("InjectDataManager", StringBuilderCache.release(sb3));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.inject.InjectDataManager", "ginjd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C1160410gC4.LIZIZ("InjectDataManager", Log.getStackTraceString(th));
        }
        if (LuckyCatConfigManager.getInstance().isDebug()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(" inject data = ");
            sb4.append(catInjectData);
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb4));
        }
        return catInjectData;
    }

    @Override // X.InterfaceC1157170g6q
    public void injectDataIntoWebView(WebView webView, String str, InterfaceC1157210g6u interfaceC1157210g6u) throws JSONException {
        C1160410gC4.LIZJ("InjectDataManager", "injectDataIntoWebView");
        this.webViewWeakReference = new WeakReference<>(webView);
        if (checkIfNeedInjectForGlobal() && checkIfNeedInject(str)) {
            injectData(webView, "INJECTED_DATA", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getCatInjectData(str, true)), interfaceC1157210g6u);
            InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
            if (interfaceC1157240g6x != null && interfaceC1157240g6x.isEnable() && checkIfNeedInjectPrefetchApiData(str)) {
                tryInjectApiDataNow(webView, str, interfaceC1157210g6u);
            }
        }
        Map<String, String> webInjectData = LuckyCatConfigManager.getInstance().getWebInjectData(str);
        if (webInjectData != null && webInjectData.size() > 0) {
            for (String str2 : webInjectData.keySet()) {
                injectData(webView, str2, webInjectData.get(str2), null);
            }
        }
    }

    private void reportInjectSettings(JSONObject jSONObject, Uri uri, String str) throws JSONException {
        if (uri != null && jSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new Pair("static_settings_keys", "static"), "STATIC_SETTINGS_DATA");
            linkedHashMap.put(new Pair("static_settings_keys_decoded", "static_decode"), "STATIC_SETTINGS_DATA");
            linkedHashMap.put(new Pair("dynamic_settings_keys", "dynamic"), "DYNAMIC_SETTINGS_DATA");
            linkedHashMap.put(new Pair("dynamic_settings_keys_decoded", "dynamic_decode"), "DYNAMIC_SETTINGS_DATA");
            linkedHashMap.put(new Pair("polling_settings_keys", "polling"), "POLLING_SETTINGS_DATA");
            linkedHashMap.put(new Pair("polling_settings_keys_decoded", "polling_decode"), "POLLING_SETTINGS_DATA");
            StringBuilder sb = new StringBuilder();
            int i = 1;
            boolean z = false;
            for (Pair pair : linkedHashMap.keySet()) {
                String queryParameter = uri.getQueryParameter((String) pair.first);
                if (!TextUtils.isEmpty(queryParameter)) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject((String) linkedHashMap.get(pair));
                    sb.append((String) pair.second);
                    sb.append("(");
                    for (String str2 : queryParameter.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.opt(str2) == null || TextUtils.isEmpty(jSONObjectOptJSONObject.opt(str2).toString())) {
                            sb.append(str2);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            i = 0;
                        }
                    }
                    sb.append(")");
                    z = true;
                }
            }
            if (z) {
                String string = sb.toString();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("fail_keys", string);
                jSONObject2.put("result", i);
                jSONObject2.put("url", uri.toString());
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                C1156380g5Z.onAppLogEvent("luckycat_inject_settings_data_event", jSONObject2);
                return;
            }
            C1160410gC4.LIZJ("InjectDataManager", "no inject settings data");
        }
    }

    private void tryInjectApiDataNow(WebView webView, String str, InterfaceC1157210g6u interfaceC1157210g6u) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
        if (interfaceC1157240g6x != null) {
            this.mPrefetchApiDataList = interfaceC1157240g6x.LJJJJZI(str, interfaceC1157210g6u);
        }
        if (this.mPrefetchApiDataList != null && !this.mPrefetchApiDataList.isEmpty()) {
            try {
                jSONObject.put("PREFETCH_DATA", convertListToArray(this.mPrefetchApiDataList));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetch_data is ");
                sb.append(jSONObject);
                C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb));
                injectData(webView, "INJECTED_API_DATA", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), interfaceC1157210g6u);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.inject.InjectDataManager", "tryInjectApiDataNow", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryInjectApiDataNow exception, pageUrl: ");
                sb2.append(str);
                sb2.append(", error: ");
                sb2.append(e.getMessage());
                C1160410gC4.LIZIZ("InjectDataManager", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getPreFetchApiDataList is null, pageUrl: ");
        sb3.append(str);
        C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb3));
    }

    private List<InjectDataRule> getSettingsKeys(JSONObject jSONObject, String str, String str2, Uri uri) {
        if (jSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSettingsKeys: ruleData=");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb));
        }
        if (uri != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSettingsKeys: uri=");
            sb2.append(uri.toString());
            sb2.append(", settingKey=");
            sb2.append(str);
            sb2.append(", settingsKeyDecoded=");
            sb2.append(str2);
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb2));
        }
        ArrayList arrayList = new ArrayList();
        if (uri == null) {
            return arrayList;
        }
        if (!TextUtils.isEmpty(str)) {
            String queryParameter = uri.getQueryParameter(str);
            if (!TextUtils.isEmpty(queryParameter)) {
                for (String str3 : queryParameter.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    arrayList.add(new InjectDataRule(str3, false));
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            String queryParameter2 = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter2)) {
                for (String str4 : queryParameter2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    arrayList.add(new InjectDataRule(str4, true));
                }
            }
        }
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            List<String> list = (List) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString(str), new TypeToken<ArrayList<String>>() { // from class: X.089i
            }.getType());
            if (!list.isEmpty()) {
                for (String str5 : list) {
                    if (!arrayList.contains(str5)) {
                        arrayList.add(new InjectDataRule(str5, false));
                    }
                }
            }
        }
        return arrayList;
    }

    public void injectData(WebView webView, final String str, String str2, final InterfaceC1157210g6u interfaceC1157210g6u) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectData() called with: webView = [");
        sb.append(webView);
        sb.append("], key = [");
        sb.append(str);
        sb.append("], value = [");
        sb.append(str2);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        C1160410gC4.LIZJ("InjectDataManager", strRelease);
        C1159330gAK.LIZJ("inject_data", strRelease);
        if (webView == null) {
            C1160410gC4.LIZJ("InjectDataManager", "webView is null");
            return;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key = ");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key = ");
            sb3.append(str);
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("value = ");
            sb4.append(str2);
            StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("value = ");
            sb5.append(str2);
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb5));
            String str3 = "javascript:window." + str + "=" + str2;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("java script : ");
            sb6.append(str3);
            StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("java script: ");
            sb7.append(str3);
            C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb7));
            C1157260g6z.LIZ(webView, str3);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("javascript:window.");
            sb8.append(str);
            String strRelease2 = StringBuilderCache.release(sb8);
            ValueCallback<String> valueCallback = new ValueCallback<String>() { // from class: X.0g6v
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str4) throws JSONException {
                    String str5 = str4;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("value= ");
                    sb9.append(str5);
                    StringBuilderCache.release(sb9);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("value= ");
                    sb10.append(str5);
                    C1160410gC4.LIZJ("InjectDataManager", StringBuilderCache.release(sb10));
                    InterfaceC1157210g6u interfaceC1157210g6u2 = interfaceC1157210g6u;
                    if (interfaceC1157210g6u2 != null) {
                        String str6 = str;
                        C1157230g6w c1157230g6w = (C1157230g6w) interfaceC1157210g6u2;
                        WeakReference weakReference = c1157230g6w.LIZ;
                        if (weakReference != null && weakReference.get() != null && c1157230g6w.LIZIZ != null && c1157230g6w.LIZJ.get() != null) {
                            C1157710g7i c1157710g7i = (C1157710g7i) c1157230g6w.LIZ.get();
                            if (!TextUtils.isEmpty(str5) && !"undefined".equals(str5)) {
                                if (c1157710g7i != null) {
                                    c1157710g7i.LJIIZILJ(str6, "success");
                                }
                            } else {
                                if (c1157710g7i == null) {
                                    return;
                                }
                                c1157710g7i.LJIIZILJ(str6, "fail");
                            }
                        }
                    }
                }
            };
            if (strRelease2 != null && strRelease2.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(strRelease2, valueCallback);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.loa15", "checkWindowInsertResult", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            return;
        }
        C1160410gC4.LIZJ("InjectDataManager", "key is empty or value is empty");
    }
}
