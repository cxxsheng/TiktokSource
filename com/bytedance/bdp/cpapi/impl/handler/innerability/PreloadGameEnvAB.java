package com.bytedance.bdp.cpapi.impl.handler.innerability;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PreloadGameEnvAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PreloadGameEnvAB$preloadUnityEnable$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.cpapi.impl.handler.innerability.PreloadGameEnvAB$preloadUnityEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("bdp_unity_game_preload_env")) != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
}
