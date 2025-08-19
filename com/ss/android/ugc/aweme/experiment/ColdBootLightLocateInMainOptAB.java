package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_cold_boot_get_light_location_in_main")
/* loaded from: classes.dex */
public final class ColdBootLightLocateInMainOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ColdBootLightLocateInMainOptAB$needInMain$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ColdBootLightLocateInMainOptAB$needInMain$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("cold_boot_get_light_location_in_main", false));
        }
    });

    public static void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("cold_boot_get_light_location_in_main", C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_cold_boot_get_light_location_in_main", "com/ss/android/ugc/aweme/experiment/ColdBootLightLocateInMainOptAB", "default", false));
    }
}
