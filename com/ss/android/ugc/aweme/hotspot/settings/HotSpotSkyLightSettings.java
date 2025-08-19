package com.ss.android.ugc.aweme.hotspot.settings;

import X.C02IA;
import X.C02M1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("hotspot_tab_preload_config")
/* loaded from: classes.dex */
public final class HotSpotSkyLightSettings {

    @Group(isDefault = true)
    public static final C02M1 LIZ = new C02M1(CollectionsKt__CollectionsKt.listOf((Object[]) new C02IA[]{new C02IA("hot_list", "https://api.amemv.com/aweme/v1/hot/search/list/", "GET", MapsKt__MapsKt.mapOf(TuplesKt.to("source", "4"), TuplesKt.to("detail_list", ProfileManager.VERSION))), new C02IA("topic_module", "https://api.amemv.com/aweme/v1/topic/module/info/module/", "GET", MapsKt__MapsKt.mapOf(TuplesKt.to("suffix", "CN"), TuplesKt.to("offset", "0"), TuplesKt.to("count", "5"), TuplesKt.to("topic_type", ProfileManager.VERSION), TuplesKt.to("module_id", "7016866839561570340")))}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HotSpotSkyLightSettings$config$2) new Function0<C02M1>() { // from class: com.ss.android.ugc.aweme.hotspot.settings.HotSpotSkyLightSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02M1 invoke() {
            Object objCreateFailure;
            C02M1 c02m1 = HotSpotSkyLightSettings.LIZ;
            try {
                objCreateFailure = (C02M1) SettingsManager.getInstance().getValueSafely("hotspot_tab_preload_config", C02M1.class, HotSpotSkyLightSettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.set1.HotSpotSkyLightSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            C02M1 c02m12 = HotSpotSkyLightSettings.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = c02m12;
            }
            C02M1 c02m13 = (C02M1) objCreateFailure;
            if (c02m13 != null) {
                return c02m13;
            }
            return c02m12;
        }
    });
}
