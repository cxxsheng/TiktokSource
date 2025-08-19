package com.ss.android.ugc.aweme.dpf.scenario;

import X.C1268490j0O;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PowerBridge implements IPowerBridge {
    public static volatile PowerBridge LIZ;

    public static PowerBridge LIZJ() {
        if (LIZ == null) {
            synchronized (PowerBridge.class) {
                if (LIZ == null) {
                    LIZ = new PowerBridge();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dpf.scenario.IPowerBridge
    public final void LIZIZ(int i, boolean z) {
        C1268490j0O c1268490j0O = C1268490j0O.LIZ;
        c1268490j0O.getClass();
        ScenarioAndActionContext scenarioAndActionContext = C1268490j0O.LIZIZ;
        if (!Intrinsics.areEqual(scenarioAndActionContext.LIZJ(null, "battery_level"), Integer.valueOf(i))) {
            scenarioAndActionContext.LJFF(Integer.valueOf(i), "battery_level");
            scenarioAndActionContext.LJ("on_battery_level_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("battery_level", Integer.valueOf(i))));
        }
        if (!Intrinsics.areEqual(scenarioAndActionContext.LIZJ(null, "is_charging"), Boolean.valueOf(z))) {
            scenarioAndActionContext.LJFF(Boolean.valueOf(z), "is_charging");
            scenarioAndActionContext.LJ("on_charge_state_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_charging", Boolean.valueOf(z))));
        }
        c1268490j0O.onEvent("PowerAbnormalScenario", 0, "on_battery_level_change", MapsKt__MapsKt.mapOf(TuplesKt.to("battery_level", Integer.valueOf(i)), TuplesKt.to("is_charging", Boolean.valueOf(z))));
    }

    @Override // com.ss.android.ugc.aweme.dpf.scenario.IPowerBridge
    public final void LIZ(int i, boolean z, boolean z2) {
        int i2;
        int i3 = i * 100;
        if (z) {
            i2 = 10;
        } else {
            i2 = z2 ? 1 : 0;
        }
        int i4 = i3 + i2;
        C1268490j0O c1268490j0O = C1268490j0O.LIZ;
        c1268490j0O.getClass();
        ScenarioAndActionContext scenarioAndActionContext = C1268490j0O.LIZIZ;
        scenarioAndActionContext.LJFF(Integer.valueOf(i4), "power_state");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("state", Integer.valueOf(i4)), TuplesKt.to("power_mode", Integer.valueOf(i)), TuplesKt.to("is_oem_saving", Boolean.valueOf(z)), TuplesKt.to("is_pythia_saving", Boolean.valueOf(z2)));
        c1268490j0O.getClass();
        scenarioAndActionContext.LJ("on_power_mode_change", mapMapOf);
        c1268490j0O.onEvent("PowerAbnormalScenario", 0, "on_power_mode_change", mapMapOf);
    }
}
