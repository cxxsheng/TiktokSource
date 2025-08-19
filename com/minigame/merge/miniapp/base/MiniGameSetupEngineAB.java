package com.minigame.merge.miniapp.base;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniGameSetupEngineAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniGameSetupEngineAB$preloadEnable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameSetupEngineAB$preloadEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_setup_engine_ab")) != null) {
                zOptBoolean = settingJson.optBoolean("value", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
}
