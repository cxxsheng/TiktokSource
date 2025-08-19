package com.bytedance.bdp.appbase.settings;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BdpSdkSettingsOptV1AB {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean zOptBoolean;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((BdpSdkSettingsOptV1AB$ab$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB$ab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_sdk_settings_opt_v1");
            }
        });
        LIZ = lazy;
        LIZIZ = LazyKt__LazyJVMKt.lazy((BdpSdkSettingsOptV1AB$delayUpdateMsJo$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB$delayUpdateMsJo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject = (JSONObject) BdpSdkSettingsOptV1AB.LIZ.getValue();
                if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("update_delay_ms")) == null) {
                    return new JSONObject().put("upt_app_from_app_init_on_main", 5000).put("upt_app_from_app_init_on_app", 5000).put("inner_get_settings", 5000).put("inner_opt_key", 5000);
                }
                return jSONObjectOptJSONObject;
            }
        });
        JSONObject jSONObject = (JSONObject) lazy.getValue();
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("remove_inner_game");
        } else {
            zOptBoolean = false;
        }
        LIZJ = zOptBoolean;
    }

    public static long LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        JSONObject jSONObject = (JSONObject) LIZIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optLong(from);
        }
        return 0L;
    }
}
