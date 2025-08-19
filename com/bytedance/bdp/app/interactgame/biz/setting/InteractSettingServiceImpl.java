package com.bytedance.bdp.app.interactgame.biz.setting;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractSettingServiceImpl extends SettingService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getSDKRootSetting() {
        return MiniAppSettingsHelper.getSettings();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractSettingServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getSDKRootSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return MiniAppSettingsHelper.getSettings(key);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getHostSDKRootSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(key);
    }
}
