package com.bytedance.android.shopping.new_cart.widgets.gul;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECMallFeedConfigGenerator {
    public final HashMap<String, Object> LIZ;
    public final Lazy LIZIZ;
    public final boolean LIZJ;

    public ECMallFeedConfigGenerator(boolean z) {
        Object shopSetting;
        Object value;
        Object value2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("api_cache_valid_period", null);
        map.putAll(ECMallFeedService.LIZJ().optServiceForFirstScreen().defaultImagePreloadConfig());
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_cart_gul_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_cart_gul_config", obj, map);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_cart_gul_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.wid.gul.ecm51", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = map;
        }
        this.LIZ = (HashMap) shopSetting;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((ECMallFeedConfigGenerator$preloadThreshold$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.new_cart.widgets.gul.ECMallFeedConfigGenerator$preloadThreshold$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value3;
                Object value4;
                Object hostSettings = 3;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value4 = iShoppingPerfOptService.getValue("ec_cart_gul_preload_threshold", hostSettings, true)) == null) {
                        value4 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_cart_gul_preload_threshold", value4, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value3 = iShoppingPerfOptService2.getValue("ec_cart_gul_preload_threshold", hostSettings, true)) != null) {
                        hostSettings = value3;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            hostSettings = OptSettingManager.getHostSettings("ec_cart_gul_image_prefetch_enable", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_cart_gul_image_prefetch_enable", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_cart_gul_image_prefetch_enable", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        this.LIZJ = ((Boolean) hostSettings).booleanValue();
    }
}
