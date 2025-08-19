package com.bytedance.android.shopping.yata.init;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.common.init.IYataSdkConfig;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.shopping.yata.init.YataLoader;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class YataLoader {
    public static Boolean LIZIZ;
    public static Map<String, Integer> LIZJ;
    public static String LIZLLL;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(719));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));

    public static void LIZ() {
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        if (((AtomicBoolean) LIZ.getValue()).getAndSet(true)) {
            return;
        }
        YataSDK.INSTANCE.initConfig(new IYataSdkConfig() { // from class: X.0DTm
            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            public final Map<String, Object> getReportConfig() {
                return ECSettingKeys.getEC_YATA_REPORT_CONFIG();
            }

            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            @Deprecated(message = "只允许YataLog调用", replaceWith = @ReplaceWith(expression = "YataLog", imports = {}))
            public final IYataLogInterface log() {
                Lazy lazy = YataLoader.LIZ;
                return (C343890DTk) YataLoader.LJ.getValue();
            }

            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            public final String getAppVersion() {
                if (YataLoader.LIZLLL == null) {
                    YataLoader.LIZLLL = ECAppInfoService.INSTANCE.getAppVersion();
                }
                String str = YataLoader.LIZLLL;
                if (str == null) {
                    return "";
                }
                return str;
            }

            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            public final boolean isDebugOrLocalTest() {
                if (YataLoader.LIZIZ == null) {
                    YataLoader.LIZIZ = Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
                }
                Boolean bool = YataLoader.LIZIZ;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            public final Map<String, Integer> LIZIZ() {
                Map map;
                Map<String, Integer> map2 = YataLoader.LIZJ;
                if (map2 != null) {
                    return map2;
                }
                Object obj = ECSettingKeys.getEC_YATA_REPORT_CONFIG().get("biz_monitor_percent_config");
                LinkedHashMap linkedHashMap = null;
                if ((obj instanceof Map) && (map = (Map) obj) != null) {
                    linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), Integer.valueOf(((Number) entry.getValue()).intValue()));
                    }
                }
                YataLoader.LIZJ = linkedHashMap;
                if (linkedHashMap == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return linkedHashMap;
            }

            @Override // com.bytedance.android.ec.yata.common.init.IYataSdkConfig
            public final void LIZ(String eventName, JSONObject params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                ECEventService.INSTANCE.logV3(eventName, params);
            }
        });
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
            iDebugShoppingServiceDebugShopping.LJII();
        }
    }
}
