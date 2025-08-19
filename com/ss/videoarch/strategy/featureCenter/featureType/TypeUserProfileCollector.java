package com.ss.videoarch.strategy.featureCenter.featureType;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.ConfigTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.DataWarehouse;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.ConfigCacheInfo;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypeUserProfileCollector extends BaseTypeFeaturesCollector {
    public static volatile TypeUserProfileCollector sInstance;
    public final String TAG = "UserProfileCollector";
    public JSONObject mOfflineFeatures;
    public JSONObject mUserProfileFeature;

    public TypeUserProfileCollector() {
        this.mTypeKey = "TypeUserProfileFeature";
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.mFeatureTypeName = "TypeUserProfileFeature";
        }
    }

    public static TypeUserProfileCollector inst() {
        if (sInstance == null) {
            synchronized (TypeUserProfileCollector.class) {
                if (sInstance == null) {
                    sInstance = new TypeUserProfileCollector();
                }
            }
        }
        return sInstance;
    }

    public void updateOfflineFeatures() {
        String offlineFeatures = DataWarehouse.getOfflineFeatures();
        if (!offlineFeatures.isEmpty()) {
            try {
                this.mOfflineFeatures = new JSONObject(offlineFeatures);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypeUserProfileCollector", "updateOfflineFeatures", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private Number convertStringToNumber(String str) {
        try {
            if (str.contains(".")) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypeUserProfileCollector", "convertStringToNumber", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public void updateUserProfile(JSONObject jSONObject) {
        this.mUserProfileFeature = jSONObject;
        if (jSONObject != null && LSSettings.inst().mPersistenceConfigInfo.mConfigTableEnable == 1) {
            ArrayList arrayList = new ArrayList();
            ConfigCacheInfo configCacheInfo = new ConfigCacheInfo();
            configCacheInfo.mSettingsName = "UserProfile";
            configCacheInfo.mSettingsValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mUserProfileFeature);
            arrayList.add(configCacheInfo);
            ConfigTableOperate.addSettingsConfigToDB(arrayList);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027f A[Catch: JSONException -> 0x02ce, TRY_ENTER, TryCatch #12 {JSONException -> 0x02ce, blocks: (B:31:0x00c6, B:112:0x027f), top: B:165:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject fillInputFeatures(org.json.JSONObject r28, org.json.JSONArray r29, java.lang.String r30, java.lang.String r31, org.json.JSONObject r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.featureCenter.featureType.TypeUserProfileCollector.fillInputFeatures(org.json.JSONObject, org.json.JSONArray, java.lang.String, java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }
}
