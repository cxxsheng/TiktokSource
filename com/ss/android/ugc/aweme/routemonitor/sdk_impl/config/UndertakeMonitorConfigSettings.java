package com.ss.android.ugc.aweme.routemonitor.sdk_impl.config;

import X.C037R;
import X.C1255350ifC;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("undertake_monitor_config")
/* loaded from: classes21.dex */
public final class UndertakeMonitorConfigSettings {

    @Group(isDefault = true, value = "默认数据")
    public static final C1255350ifC LIZ = new C1255350ifC(CollectionsKt__CollectionsJVMKt.listOf("fdslh"), 15000, MapsKt__MapsKt.mapOf(TuplesKt.to("feed", CollectionsKt__CollectionsJVMKt.listOf(new C037R("video_play", null, null))), TuplesKt.to("aweme/push_detail", CollectionsKt__CollectionsJVMKt.listOf(new C037R("video_play", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_id", "$gids"), TuplesKt.to("enter_from", "homepage_hot")), null))), TuplesKt.to("playlet", CollectionsKt__CollectionsJVMKt.listOf(new C037R("selection_panel_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playlet_id", "$playlet_id")), null))), TuplesKt.to("mall/xtab", CollectionsKt__CollectionsJVMKt.listOf(new C037R("enter_product_detail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_id", "$delivery_value")), null))), TuplesKt.to("polaris/lynxview_popup", CollectionsKt__CollectionsJVMKt.listOf(new C037R("adlog_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gd_label", "$gd_label")), null))), TuplesKt.to("polaris/lynx_popup", CollectionsKt__CollectionsJVMKt.listOf(new C037R("adlog_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gd_label", "$gd_label")), null)))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((UndertakeMonitorConfigSettings$config$2) new Function0<C1255350ifC>() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UndertakeMonitorConfigSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1255350ifC invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C1255350ifC c1255350ifC = UndertakeMonitorConfigSettings.LIZ;
            C1255350ifC c1255350ifC2 = (C1255350ifC) c385001UvLJ.LJII("undertake_monitor_config", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/config/UndertakeMonitorConfigSettings", C1255350ifC.class, c1255350ifC, "ExpGroup1");
            if (c1255350ifC2 == null) {
                C1255350ifC c1255350ifC3 = UndertakeMonitorConfigSettings.LIZ;
                return c1255350ifC;
            }
            return c1255350ifC2;
        }
    });
}
