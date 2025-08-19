package com.bytedance.android.shopping.store.router;

import X.C598430NSk;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShopSchemaChecker {
    public static JSONObject LIZ;

    static {
        Observable observableIo2main;
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null) {
            Lazy lazy = ECStoreSettings.LIZ;
            Object shopSetting = "https://lf3-static.bytednsdoc.com/obj/eden-cn/hahk_wvoz_tvjl/ljhwZthlaukjlkulzlp/shop_entrance_locations.json";
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_shop_entrance_location_config", String.class, "https://lf3-static.bytednsdoc.com/obj/eden-cn/hahk_wvoz_tvjl/ljhwZthlaukjlkulzlp/shop_entrance_locations.json", Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_shop_entrance_location_config", obj, "https://lf3-static.bytednsdoc.com/obj/eden-cn/hahk_wvoz_tvjl/ljhwZthlaukjlkulzlp/shop_entrance_locations.json");
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_entrance_location_config", String.class, "https://lf3-static.bytednsdoc.com/obj/eden-cn/hahk_wvoz_tvjl/ljhwZthlaukjlkulzlp/shop_entrance_locations.json", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3ent7loc11con7", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Observable<String> entranceLocations = eCStoreApi.getEntranceLocations((String) shopSetting);
            if (entranceLocations != null && (observableIo2main = SchedulerUtilKt.io2main(entranceLocations)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(170), 70));
            }
        }
    }

    public static void LIZIZ(Context context, String desc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intent intent = new Intent(context, (Class<?>) ShopEntranceCheckActivity.class);
        intent.putExtra("desc", desc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void LIZ(Context context, String str) {
        String localClassName;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("store_type", "shop");
        pairArr[1] = TuplesKt.to("error", str);
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        String simpleName = null;
        if (activityFindActivity != null) {
            localClassName = activityFindActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        pairArr[2] = TuplesKt.to("entrance_local_class_name", localClassName);
        Activity activityFindActivity2 = ECUIExtensionsKt.findActivity(context);
        if (activityFindActivity2 != null) {
            simpleName = activityFindActivity2.getClass().getSimpleName();
        }
        pairArr[3] = TuplesKt.to("entrance_class_simple_name", simpleName);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        ECEventService eCEventService = ECEventService.INSTANCE;
        if (!(mapMutableMapOf instanceof Map) || mapMutableMapOf == null) {
            mapMutableMapOf = MapsKt__MapsKt.emptyMap();
        }
        eCEventService.logV3("shop_entrance_checker", new JSONObject(mapMutableMapOf));
    }
}
