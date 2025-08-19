package com.bytedance.android.shopping.store.hybrid.csp;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.hybrid.ECHybridCspHelper;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreCspHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IECLiveHybridComponent hybridComponent, String str) {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        Lazy lazy = ECStoreSettings.LIZ;
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_scc_interceptor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_scc_interceptor_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_scc_interceptor_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3sccint30ena1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!((Boolean) shopSetting).booleanValue()) {
            return;
        }
        ECHybridCspHelper.INSTANCE.setEnable(hybridComponent, true);
        ECHybridCspHelper.INSTANCE.setInterceptListener(hybridComponent, new ALambdaS65S1000000_14(str, 5));
    }
}
