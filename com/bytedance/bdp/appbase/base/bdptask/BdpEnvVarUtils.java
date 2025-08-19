package com.bytedance.bdp.appbase.base.bdptask;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpEnvVarUtils {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static final boolean isInjectOpt() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static final boolean isSpToFile() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    static {
        new BdpEnvVarUtils();
        LIZ = LazyKt__LazyJVMKt.lazy((BdpEnvVarUtils$settingsJo$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils$settingsJo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
                if (bdpHostSettingService != null) {
                    return bdpHostSettingService.getSettingJson("bdp_env_var_opt");
                }
                return null;
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(177));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(178));
    }
}
