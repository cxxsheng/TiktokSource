package com.bytedance.bdp.app.miniapp.base.helper;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniAppLaunchProcessAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniAppLaunchProcessAB$enable$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppLaunchProcessAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_host_process_ab");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MiniAppLaunchProcessAB$scenes$2) new Function0<JSONArray>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppLaunchProcessAB$scenes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONArray invoke() {
            JSONArray jSONArrayOptJSONArray;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_host_process_ab");
            if (settingJson == null || (jSONArrayOptJSONArray = settingJson.optJSONArray(Scene.SCENE_SERVICE)) == null) {
                return new JSONArray();
            }
            return jSONArrayOptJSONArray;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MiniAppLaunchProcessAB$locations$2) new Function0<JSONArray>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppLaunchProcessAB$locations$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONArray invoke() {
            JSONArray jSONArrayOptJSONArray;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_host_process_ab");
            if (settingJson == null || (jSONArrayOptJSONArray = settingJson.optJSONArray("location")) == null) {
                return new JSONArray();
            }
            return jSONArrayOptJSONArray;
        }
    });
}
