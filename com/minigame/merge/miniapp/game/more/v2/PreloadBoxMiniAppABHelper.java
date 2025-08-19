package com.minigame.merge.miniapp.game.more.v2;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PreloadBoxMiniAppABHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PreloadBoxMiniAppABHelper$config$2) new Function0<JSONObject>() { // from class: com.minigame.merge.miniapp.game.more.v2.PreloadBoxMiniAppABHelper$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_in_mp_preload_config");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PreloadBoxMiniAppABHelper$enable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.game.more.v2.PreloadBoxMiniAppABHelper$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject jSONObject = (JSONObject) PreloadBoxMiniAppABHelper.LIZ.getValue();
            boolean zOptBoolean = false;
            if (jSONObject != null) {
                zOptBoolean = jSONObject.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PreloadBoxMiniAppABHelper$dayUsed$2) new Function0<Integer>() { // from class: com.minigame.merge.miniapp.game.more.v2.PreloadBoxMiniAppABHelper$dayUsed$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject jSONObject = (JSONObject) PreloadBoxMiniAppABHelper.LIZ.getValue();
            int iOptInt = 0;
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("dayUsed", 0);
            }
            return Integer.valueOf(iOptInt);
        }
    });
}
