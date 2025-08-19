package com.ss.android.ugc.aweme.map;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_map_boot_init_task")
/* loaded from: classes.dex */
public final class MapInitializerConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MapInitializerConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.map.MapInitializerConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = MapInitializerConfig.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_map_boot_init_task", "com/ss/android/ugc/aweme/map/MapInitializerConfig", "default", true));
        }
    });
}
