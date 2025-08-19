package com.bytedance.timon_monitor_impl.settings;

import X.C1243460iM1;
import X.C1243720iMR;
import X.C1248410iU0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMEnv;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class HeliosSettings {
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(352));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(351));
    public C1248410iU0 LIZ;

    public HeliosSettings() throws Exception {
        LIZ();
    }

    public final void LIZ() throws Exception {
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("monitor");
        if (jsonObjectLIZ != null) {
            C1243720iMR.LIZIZ("HeliosSettings", "helios-config:", jsonObjectLIZ);
            try {
                C1248410iU0 modelV1 = ((HeliosSettingsModelV2) new Gson().fromJson((JsonElement) jsonObjectLIZ, HeliosSettingsModelV2.class)).toModelV1();
                this.LIZ = modelV1;
                Object[] objArr = new Object[1];
                if (modelV1 == null) {
                    modelV1 = (C1248410iU0) LIZJ.getValue();
                }
                objArr[0] = modelV1;
                C1243720iMR.LIZIZ("HeliosSettings", "settingmodel:", objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.timon_monitor_impl.set1.HeliosSettings", "updateConfigs", "java/lang/Exception", ProfileManager.VERSION);
                if (TMEnv.LIZ) {
                    throw e;
                }
            }
        }
    }
}
