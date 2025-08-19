package com.bytedance.bdp.app.miniapp.base.helper;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniAppSwitchToHostAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniAppSwitchToHostAB$enable$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppSwitchToHostAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_switch_to_host_ab");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MiniAppSwitchToHostAB$duration$2) new Function0<Long>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppSwitchToHostAB$duration$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_switch_to_host_ab");
            long jOptLong = 0;
            if (settingJson != null) {
                jOptLong = settingJson.optLong("duration", 0L);
            }
            return Long.valueOf(jOptLong);
        }
    });
}
