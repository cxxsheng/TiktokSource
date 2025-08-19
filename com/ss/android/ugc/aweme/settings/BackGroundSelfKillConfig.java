package com.ss.android.ugc.aweme.settings;

import X.C670802cp;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("back_ground_self_kill_config")
/* loaded from: classes.dex */
public final class BackGroundSelfKillConfig {

    @Group(isDefault = true)
    public static final C670802cp LIZ = new C670802cp(0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BackGroundSelfKillConfig$config$2) new Function0<C670802cp>() { // from class: com.ss.android.ugc.aweme.settings.BackGroundSelfKillConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C670802cp invoke() {
            C670802cp c670802cp = (C670802cp) SettingsManager.getInstance().getValueSafely("back_ground_self_kill_config", C670802cp.class, BackGroundSelfKillConfig.LIZ);
            if (c670802cp == null) {
                return new C670802cp(0, 0);
            }
            return c670802cp;
        }
    });
}
