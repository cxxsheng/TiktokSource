package com.minigame.merge.miniapp.base;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MiniGamePredefineAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MiniGamePredefineAB$predefineEnable$2) new Function0<Boolean>() { // from class: com.minigame.merge.miniapp.base.MiniGamePredefineAB$predefineEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson;
            JSONObject settingJson2;
            boolean zOptBoolean = false;
            if (DebugUtil.DEBUG) {
                BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
                if (bdpHostSettingService != null && (settingJson2 = bdpHostSettingService.getSettingJson("mgl_predefine_enable_ab")) != null && settingJson2.length() > 0) {
                    return Boolean.valueOf(settingJson2.optBoolean("enable", false));
                }
                return Boolean.FALSE;
            }
            BdpHostSettingService bdpHostSettingService2 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService2 != null && (settingJson = bdpHostSettingService2.getSettingJson("mgl_predefine_enable_ab")) != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MiniGamePredefineAB$jscCountLimit$2) new Function0<Integer>() { // from class: com.minigame.merge.miniapp.base.MiniGamePredefineAB$jscCountLimit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settingJson;
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            int iOptInt = 2;
            if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("mgl_predefine_enable_ab")) != null) {
                iOptInt = settingJson.optInt("count_limit", 2);
            }
            return Integer.valueOf(RangesKt___RangesKt.coerceAtMost(5, RangesKt___RangesKt.coerceAtLeast(0, iOptInt)));
        }
    });
}
