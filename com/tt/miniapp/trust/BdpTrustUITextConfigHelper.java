package com.tt.miniapp.trust;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.BizCustomXconfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpTrustUITextConfigHelper {
    public static final BdpTrustUITextConfigHelper INSTANCE = new BdpTrustUITextConfigHelper();
    public static final ArrayList<String> applicationType = CollectionsKt__CollectionsKt.arrayListOf("microapp", "order");
    public static JSONObject bdpIndustryConfig;
    public static HashMap<String, HashMap<String, Set<BdpTrustModel>>> industryConfig;
    public static JSONObject industryConfigHelper;
    public static LinkedHashSet<BdpTrustAboutModel> quotaTextConfig;

    public final ArrayList<String> getApplicationType() {
        return applicationType;
    }

    private final JSONObject getBdpIndustryConfig() {
        JSONObject jSONObject = bdpIndustryConfig;
        if (jSONObject == null) {
            return initBdpIndustryConfig();
        }
        return jSONObject;
    }

    private final HashMap<String, HashMap<String, Set<BdpTrustModel>>> getIndustryConfig() {
        HashMap<String, HashMap<String, Set<BdpTrustModel>>> map = industryConfig;
        if (map == null) {
            return initIndustryConfig();
        }
        return map;
    }

    private final JSONObject getIndustryConfigHelper() {
        JSONObject jSONObject = industryConfigHelper;
        if (jSONObject == null) {
            return initIndustryConfigHelper();
        }
        return jSONObject;
    }

    public final LinkedHashSet<BdpTrustAboutModel> getQuotaTextConfig() {
        LinkedHashSet<BdpTrustAboutModel> linkedHashSet = quotaTextConfig;
        if (linkedHashSet == null) {
            return initQuotaTextConfig();
        }
        return linkedHashSet;
    }

    private final JSONObject initIndustryConfigHelper() {
        JSONObject jSONObjectOptJSONObject = getBdpIndustryConfig().optJSONObject("industry_config");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        industryConfigHelper = jSONObjectOptJSONObject;
        return jSONObjectOptJSONObject;
    }

    private final JSONObject initBdpIndustryConfig() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_INDUSTRY_CONFIG);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(ctx, Settings.BDP_INDUSTRY_CONFIG)");
        bdpIndustryConfig = jSONObject;
        return jSONObject;
    }

    private final LinkedHashSet<BdpTrustAboutModel> initQuotaTextConfig() {
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getBdpIndustryConfig().optJSONArray("quota_text_config");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            Object objFromJson = gson.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<Set<? extends BdpTrustAboutModel>>() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigHelper.initQuotaTextConfig.1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson((getBdpInd…stAboutModel>>() {}.type)");
            quotaTextConfig = (LinkedHashSet) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp70", "inquotecon", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quotaTextConfig:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigHelper", StringBuilderCache.release(sb));
        }
        LinkedHashSet<BdpTrustAboutModel> linkedHashSet = quotaTextConfig;
        if (linkedHashSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quotaTextConfig");
            return null;
        }
        return linkedHashSet;
    }

    private final HashMap<String, HashMap<String, Set<BdpTrustModel>>> initIndustryConfig() {
        HashMap<String, HashMap<String, Set<BdpTrustModel>>> map = new HashMap<>();
        try {
            Gson gson = new Gson();
            Iterator<String> itKeys = getIndustryConfigHelper().keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "getIndustryConfigHelper().keys()");
            while (itKeys.hasNext()) {
                String industry = itKeys.next();
                if (!map.containsKey(industry)) {
                    Intrinsics.checkNotNullExpressionValue(industry, "industry");
                    map.put(industry, new HashMap<>());
                }
                JSONObject jSONObjectOptJSONObject = INSTANCE.getIndustryConfigHelper().optJSONObject(industry);
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "oneIndustry.keys()");
                    while (itKeys2.hasNext()) {
                        String trustLevel = itKeys2.next();
                        HashMap<String, Set<BdpTrustModel>> map2 = map.get(industry);
                        Intrinsics.checkNotNull(map2);
                        if (!map2.containsKey(trustLevel)) {
                            AbstractMap abstractMap = map.get(industry);
                            Intrinsics.checkNotNull(abstractMap);
                            Intrinsics.checkNotNullExpressionValue(trustLevel, "trustLevel");
                            Object objFromJson = gson.fromJson(jSONObjectOptJSONObject.optJSONArray(trustLevel).toString(), new TypeToken<Set<? extends BdpTrustModel>>() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigHelper$initIndustryConfig$1$1$1$1
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(oneIndustr…dpTrustModel>>() {}.type)");
                            abstractMap.put(trustLevel, objFromJson);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp70", "inind2con", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("industryConfig:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigHelper", StringBuilderCache.release(sb));
        }
        industryConfig = map;
        return map;
    }

    public final boolean enableRecord(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SettingsDAO.getInt(context, 0, Settings.BDP_BIZ_CUSTOM_XCONFIG_RECORD, Settings.BdpBizCustomXconfigRecord.ENABLE) != 1) {
            return false;
        }
        return true;
    }

    public final void setBdpIndustryConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (bdpIndustryConfig != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config);
            JSONObject jSONObject = bdpIndustryConfig;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdpIndustryConfig");
                jSONObject = null;
            }
            if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                bdpIndustryConfig = config;
                initIndustryConfigHelper();
                initIndustryConfig();
                initQuotaTextConfig();
                BdpLogger.i("BdpTrustUITextConfigHelper", "setBdpIndustryConfig", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config));
            }
        }
    }

    public final void recordBizCustomXConfigInfo(Context context, MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (!enableRecord(context) && !BdpTrustUITextConfigV3Helper.INSTANCE.enableRecord()) {
            BizCustomXconfig.Companion.clearAllRecord(context);
        } else {
            BizCustomXconfig.Companion.recordBizCustomXConfigInfo(context, metaInfo);
        }
    }

    private final ArrayList<String> canShowTrustUIAndGetTextConfig(String str, String str2, DistrustUIType distrustUIType, String str3, String str4) {
        String str5;
        Set<BdpTrustModel> set;
        String str6;
        String str7;
        StringBuilder sb = StringBuilderCache.get();
        if (str3 == null) {
            str5 = "";
        } else {
            str5 = str3;
        }
        sb.append(str5);
        sb.append("--");
        if (str4 == null) {
            str4 = "";
        }
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, Set<BdpTrustModel>> map = getIndustryConfig().get(str);
        if (map != null && (set = map.get(str2)) != null) {
            for (BdpTrustModel bdpTrustModel : set) {
                if (bdpTrustModel.getEnable() && Intrinsics.areEqual(bdpTrustModel.getStyle(), distrustUIType.getType())) {
                    Set<String> scene = bdpTrustModel.getScene();
                    if (scene != null) {
                        if (!scene.contains("")) {
                            if (str3 == null) {
                                str6 = "";
                            } else {
                                str6 = str3;
                            }
                            if (scene.contains(str6) || scene.contains(strRelease)) {
                            }
                        }
                        return bdpTrustModel.getTextConfig();
                    }
                    Set<String> excludeScene = bdpTrustModel.getExcludeScene();
                    if (excludeScene != null && !excludeScene.contains("")) {
                        if (str3 == null) {
                            str7 = "";
                        } else {
                            str7 = str3;
                        }
                        if (!excludeScene.contains(str7) && !excludeScene.contains(strRelease)) {
                            return bdpTrustModel.getTextConfig();
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    public final ArrayList<String> getTextConfigIfCanShowTrustUI(String industry, Integer num, Integer num2, DistrustUIType style, String str, String str2) {
        Intrinsics.checkNotNullParameter(industry, "industry");
        Intrinsics.checkNotNullParameter(style, "style");
        ArrayList<String> arrayListCanShowTrustUIAndGetTextConfig = null;
        if (TextUtils.isEmpty(industry)) {
            return null;
        }
        if (num2 != null && num2.intValue() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num2);
            sb.append('-');
            sb.append(applicationType.get(1));
            arrayListCanShowTrustUIAndGetTextConfig = canShowTrustUIAndGetTextConfig(industry, StringBuilderCache.release(sb), style, str, str2);
            if (arrayListCanShowTrustUIAndGetTextConfig != null) {
                return arrayListCanShowTrustUIAndGetTextConfig;
            }
        }
        if (num != null && num.intValue() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(num);
            sb2.append('-');
            sb2.append(applicationType.get(0));
            return canShowTrustUIAndGetTextConfig(industry, StringBuilderCache.release(sb2), style, str, str2);
        }
        return arrayListCanShowTrustUIAndGetTextConfig;
    }
}
