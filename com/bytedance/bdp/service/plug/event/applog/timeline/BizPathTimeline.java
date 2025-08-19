package com.bytedance.bdp.service.plug.event.applog.timeline;

import X.C02FM;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BizPathTimeline {
    public static final BizPathTimeline LIZ = new BizPathTimeline();
    public static final HashMap<String, C02FM> LIZIZ = new HashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BizPathTimeline$abEnable$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.service.plug.event.applog.timeline.BizPathTimeline$abEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_biz_paths_config_ab");
            boolean z = false;
            if (settingJson != null && settingJson.optInt("enable", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
