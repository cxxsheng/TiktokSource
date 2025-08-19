package com.minigame.merge.miniapp.base;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniGameNextProcessOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniGameNextProcessOptAB$enable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_preload_next_process_opt")) != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MiniGameNextProcessOptAB$triggerFp$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB$triggerFp$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_preload_next_process_opt")) != null) {
                zOptBoolean = settingJson.optBoolean("scene_trigger_fp", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MiniGameNextProcessOptAB$gameClose$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB$gameClose$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_preload_next_process_opt")) != null) {
                zOptBoolean = settingJson.optBoolean("scene_game_close", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MiniGameNextProcessOptAB$delayMillis$2) new Function0<Integer>() { // from class: com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB$delayMillis$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            int iOptInt = 12000;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_preload_next_process_opt")) != null) {
                iOptInt = settingJson.optInt("common_delay_millis", 12000);
            }
            return Integer.valueOf(iOptInt);
        }
    });
}
