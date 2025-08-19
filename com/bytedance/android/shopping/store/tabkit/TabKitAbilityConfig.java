package com.bytedance.android.shopping.store.tabkit;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TabKitAbilityConfig {
    public static final HashMap<String, Map<String, Object>> LJFF = new HashMap<>();
    public final TabKitRouterParams LIZ;
    public final ArrayList<String> LIZIZ;
    public final Lazy LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;

    public final boolean LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZ(name) > 0) {
            return true;
        }
        return false;
    }

    public TabKitAbilityConfig(TabKitRouterParams tabKitRouterParams) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(tabKitRouterParams, "tabKitRouterParams");
        this.LIZ = tabKitRouterParams;
        this.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("na_prefetch_opt", "web_landing_opt", "web_nested_scroll", "btm_custom_page", "enable_anniex_async_create", "disable_anniex_container", "disable_new_top_bar", "na_prefetch_sync_update", "na_prefetch_thread_opt", "tabkit_lite_page", "tabkit_anniex_force");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 529));
        Object shopSetting = "{}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tabkit_ability_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_tabkit_ability_config", obj, "{}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tabkit_ability_config", String.class, "{}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab48", "get34abi3con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) shopSetting);
        this.LIZLLL = jSONObjectOrNull;
        if (jSONObjectOrNull != null) {
            jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("global");
        } else {
            jSONObjectOptJSONObject = null;
        }
        this.LJ = jSONObjectOptJSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams r0 = r3.LIZ
            java.util.HashMap r0 = r0.getParamsMap()
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L1e
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L1e
        L19:
            int r0 = r0.intValue()
            return r0
        L1e:
            kotlin.Lazy r0 = r3.LIZJ
            java.lang.Object r2 = r0.getValue()
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L54
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams r0 = r3.LIZ
            java.lang.String r0 = r0.getBizTag()
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L54
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L54
            goto L19
        L54:
            org.json.JSONObject r1 = r3.LIZLLL
            if (r1 == 0) goto L77
            com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams r0 = r3.LIZ
            java.lang.String r0 = r0.getBizTag()
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.opt(r4)
            if (r0 == 0) goto L77
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L77
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L77
            goto L19
        L77:
            org.json.JSONObject r0 = r3.LJ
            if (r0 == 0) goto L92
            java.lang.Object r0 = r0.opt(r4)
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L92
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L92
            int r0 = r0.intValue()
            return r0
        L92:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig.LIZ(java.lang.String):int");
    }
}
