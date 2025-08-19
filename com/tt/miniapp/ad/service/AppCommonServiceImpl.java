package com.tt.miniapp.ad.service;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.serviceapi.defaults.log.AppCommonService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppCommonServiceImpl implements AppCommonService {
    @Override // com.bytedance.bdp.serviceapi.defaults.log.AppCommonService
    public Object appContext(String str) {
        return AppContextManager.getAppContextByAppId(str);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.AppCommonService
    public JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return MiniAppSettingsHelper.getSettings(key);
    }
}
