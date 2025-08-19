package com.tt.miniapp.permission.contextservice.manager;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneNumberOptimizeAB {
    public static final PhoneNumberOptimizeAB INSTANCE = new PhoneNumberOptimizeAB();
    public static final boolean enablePhoneNumberAuthOpt;

    public final boolean getEnablePhoneNumberAuthOpt() {
        return enablePhoneNumberAuthOpt;
    }

    static {
        boolean zOptBoolean;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_unbind_phone_number");
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("enable");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable: ");
            sb.append(false);
            BdpLogger.i("PhoneNumberOptimizeAB", StringBuilderCache.release(sb));
            zOptBoolean = false;
        }
        enablePhoneNumberAuthOpt = zOptBoolean;
    }
}
