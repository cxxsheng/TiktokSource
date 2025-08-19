package com.bytedance.bdp.app.miniapp.base.helper;

import android.app.Application;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniAppStartUpABHelper {
    public static final MiniAppStartUpABHelper INSTANCE = new MiniAppStartUpABHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniAppStartUpABHelper$checkOatType$2) new Function0<Integer>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppStartUpABHelper$checkOatType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_launch_process_ab");
            int iOptInt = 0;
            if (settingJson != null) {
                iOptInt = settingJson.optInt("check_oat", 0);
            }
            return Integer.valueOf(iOptInt);
        }
    });
    public static int LIZIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MiniAppStartUpABHelper$application$2) new Function0<Application>() { // from class: com.bytedance.bdp.app.miniapp.base.helper.MiniAppStartUpABHelper$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
