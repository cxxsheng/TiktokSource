package com.ss.android.ugc.aweme.privacy.experminent;

import X.C2255851DBc;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("mate_permission_panel_config")
/* loaded from: classes44.dex */
public final class MatePermissionPanelSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(484));
    public static final C2255851DBc LIZIZ = new C2255851DBc();

    public static C2255851DBc LIZ() {
        C2255851DBc c2255851DBc = (C2255851DBc) LIZ.getValue();
        if (c2255851DBc == null) {
            return LIZIZ;
        }
        return c2255851DBc;
    }
}
