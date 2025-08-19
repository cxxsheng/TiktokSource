package com.bytedance.ies.security.settings;

import X.C1236050iA4;
import X.C1236060iA5;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("squirtle_sec_unified_event")
/* loaded from: classes21.dex */
public final class SquirtleUnitConfig {
    public static final C1236060iA5 LIZ;
    public static final Lazy LIZIZ;

    static {
        C1236060iA5 c1236060iA5 = new C1236060iA5(new C1236050iA4(true, true, true), new C1236050iA4(false, false, false), false);
        C1236060iA5 c1236060iA52 = (C1236060iA5) SettingsManager.getInstance().getValueSafely("squirtle_sec_unified_event", C1236060iA5.class, c1236060iA5);
        if (c1236060iA52 != null) {
            c1236060iA5 = c1236060iA52;
        }
        LIZ = c1236060iA5;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(57));
    }

    public static boolean LIZ(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1236060iA5 c1236060iA5 = LIZ;
        if (z) {
            int iHashCode = scene.hashCode();
            if (iHashCode != -1705609098) {
                if (iHashCode != 1239745267) {
                    if (iHashCode == 1664502704 && scene.equals("appjump_security")) {
                        return c1236060iA5.LIZ().LIZ();
                    }
                    return false;
                }
                if (scene.equals("exported_mgr_security")) {
                    return c1236060iA5.LIZ().LIZIZ();
                }
                return false;
            }
            if (scene.equals("route_security")) {
                return c1236060iA5.LIZ().LIZLLL();
            }
            return false;
        }
        int iHashCode2 = scene.hashCode();
        if (iHashCode2 != -1705609098) {
            if (iHashCode2 != 1239745267) {
                if (iHashCode2 == 1664502704 && scene.equals("appjump_security")) {
                    return c1236060iA5.LIZLLL().LIZ();
                }
                return false;
            }
            if (scene.equals("exported_mgr_security")) {
                return c1236060iA5.LIZLLL().LIZIZ();
            }
            return false;
        }
        if (scene.equals("route_security")) {
            return c1236060iA5.LIZLLL().LIZLLL();
        }
        return false;
    }
}
