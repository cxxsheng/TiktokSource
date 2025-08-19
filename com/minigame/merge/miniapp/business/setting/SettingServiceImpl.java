package com.minigame.merge.miniapp.business.setting;

import X.C485420Iu1;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingServiceImpl extends SettingService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getSDKRootSetting() {
        if (HostAppInfoUtil.getHostApplication() == null) {
            return null;
        }
        return C485420Iu1.LJIIIIZZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getHostSDKRootSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(key);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.setting.SettingService
    public JSONObject getSDKRootSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (HostAppInfoUtil.getHostApplication() == null) {
            return null;
        }
        return C485420Iu1.LJIIIIZZ().optJSONObject(key);
    }
}
