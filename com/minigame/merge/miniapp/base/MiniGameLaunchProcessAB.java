package com.minigame.merge.miniapp.base;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniGameLaunchProcessAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniGameLaunchProcessAB$enable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameLaunchProcessAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_main_process")) != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MiniGameLaunchProcessAB$scenes$2) new Function0<JSONArray>() { // from class: com.minigame.merge.miniapp.base.MiniGameLaunchProcessAB$scenes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONArray invoke() {
            JSONObject settingJson;
            JSONArray jSONArrayOptJSONArray;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("mgl_main_process")) == null || (jSONArrayOptJSONArray = settingJson.optJSONArray(Scene.SCENE_SERVICE)) == null) {
                return new JSONArray();
            }
            return jSONArrayOptJSONArray;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MiniGameLaunchProcessAB$unityEnable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGameLaunchProcessAB$unityEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            boolean zOptBoolean = false;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("unity_game_main_process")) != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MiniGameLaunchProcessAB$unityScene$2) new Function0<JSONArray>() { // from class: com.minigame.merge.miniapp.base.MiniGameLaunchProcessAB$unityScene$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONArray invoke() {
            JSONObject settingJson;
            JSONArray jSONArrayOptJSONArray;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("unity_game_main_process")) == null || (jSONArrayOptJSONArray = settingJson.optJSONArray(Scene.SCENE_SERVICE)) == null) {
                return new JSONArray();
            }
            return jSONArrayOptJSONArray;
        }
    });
}
