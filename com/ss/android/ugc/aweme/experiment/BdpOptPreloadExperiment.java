package com.ss.android.ugc.aweme.experiment;

import X.C02EM;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

@ABKey("bdp_opt_preload_experiment")
/* loaded from: classes.dex */
public final class BdpOptPreloadExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BdpOptPreloadExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BdpOptPreloadExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            String string;
            JsonElement jsonElementLJ;
            JsonElement jsonElement;
            Lazy lazy = BdpOptPreloadExperiment.LIZ;
            boolean zOptBoolean = false;
            try {
                jsonElement = (JsonElement) ConfigCenter.getInstance().getValue("bdp_opt_preload_experiment", false, true, JsonElement.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.bdp51", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BdpOptPreloadExperiment", th);
            }
            if (jsonElement != null) {
                string = jsonElement.toString();
            } else {
                try {
                    jsonElementLJ = C02EM.LJ.LJ("bdp_opt_preload_experiment");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.bdp51", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("BdpOptPreloadExperiment", th2);
                }
                if (jsonElementLJ != null) {
                    string = jsonElementLJ.toString();
                } else {
                    string = null;
                }
            }
            if (string != null) {
                try {
                    zOptBoolean = new JSONObject(string).optBoolean("enable", false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.BdpOptPreloadExperiment$isEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
}
