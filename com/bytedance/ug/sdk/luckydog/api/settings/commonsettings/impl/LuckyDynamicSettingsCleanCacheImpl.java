package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl;

import X.C151N;
import X.C151S;
import X.C151U;
import X.C204953151o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDynamicSettingsCleanCacheImpl implements ILuckyCleanCacheService {
    public final String TAG = "LuckyDynamicSettingsCleanCacheImpl";

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public String modelName() {
        return "dynamic_settings";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService
    public void onClean() {
        LuckyDogLogger.i(this.TAG, "onClean");
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null) {
                localSettings.setDynamicSettings("");
            }
            C151U c151u = C151N.LIZ;
            C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
            if (c151sLIZIZ != null) {
                c151sLIZIZ.LJIL(new JSONObject());
                new C204953151o().observer(c151sLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.im.LuckyDynamicSettingsCleanCacheImpl", "onClean", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(this.TAG, "onClean", e);
        }
        LuckyDogLogger.i(this.TAG, "onClean finished");
    }
}
