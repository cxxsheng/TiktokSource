package com.bytedance.timon_monitor_impl.pipeline;

import X.C0ITF;
import X.C0ITG;
import X.C0XNR;
import X.C1244540iNl;
import X.C1245800iPn;
import X.C837850Wn6;
import com.bytedance.helios.api.consumer.ControlExtra;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ApmReportSystem implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ApmReportSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) throws JSONException {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C837850Wn6.class);
        if (c0itfLIZLLL != null) {
            C837850Wn6 c837850Wn6 = (C837850Wn6) c0itfLIZLLL;
            long jOptLong = c837850Wn6.optLong("pipeline_pre_start_time");
            if (jOptLong > 0) {
                c837850Wn6.put("pre_invoke_cost", (System.nanoTime() - jOptLong) / 1000);
            }
            c837850Wn6.put("method_name", "preInvoke");
            c837850Wn6.put("entity_opt", C1244540iNl.LIZIZ);
            if (C1244540iNl.LIZ && Intrinsics.areEqual(c837850Wn6.opt("source"), C1245800iPn.LIZ.name())) {
                C0ITG.LIZ(timonEntity, new ALambdaS858S0100000_27(C0XNR.LIZ(c837850Wn6), BuildConfig.VERSION_CODE));
                return true;
            }
            TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", c837850Wn6, false, null);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.pipeline.ApmParams");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) throws JSONException {
        Set<? extends Object> set;
        Set<Object> ruleModels;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C837850Wn6.class);
        if (c0itfLIZLLL != null) {
            C837850Wn6 c837850Wn6 = (C837850Wn6) c0itfLIZLLL;
            c837850Wn6.put("method_name", "postInvoke");
            c837850Wn6.put("entity_opt", C1244540iNl.LIZIZ);
            long jOptLong = c837850Wn6.optLong("pipeline_post_start_time");
            if (jOptLong > 0) {
                c837850Wn6.put("post_invoke_cost", (System.nanoTime() - jOptLong) / 1000);
            }
            long jOptLong2 = c837850Wn6.optLong("pipeline_pre_start_time");
            if (jOptLong2 > 0) {
                c837850Wn6.put("total_cost", (System.nanoTime() - jOptLong2) / 1000);
            }
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(PrivacyEvent.class);
            Boolean boolValueOf = null;
            if (!(c0itfLIZIZ instanceof PrivacyEvent)) {
                c0itfLIZIZ = null;
            }
            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZIZ;
            if (privacyEvent instanceof PrivacyEventLegacy) {
                ControlExtra controlExtra = ((PrivacyEventLegacy) privacyEvent).u1;
                if (controlExtra != null && (ruleModels = controlExtra.getRuleModels()) != null) {
                    boolValueOf = Boolean.valueOf(!ruleModels.isEmpty());
                }
            } else if (privacyEvent != null && (set = privacyEvent.l) != null) {
                boolValueOf = Boolean.valueOf(!set.isEmpty());
            }
            Boolean bool = Boolean.TRUE;
            c837850Wn6.put("hit_report", Intrinsics.areEqual(boolValueOf, bool) ? 1 : 0);
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                boolean z = ScenesDetector.LIZ;
                c837850Wn6.put("is_agreed_privacy", ScenesDetector.LJI() ? 1 : 0);
                c837850Wn6.put("is_background", ScenesDetector.LJII() ? 1 : 0);
                c837850Wn6.put("is_basic_mode", ScenesDetector.LJIIIIZZ() ? 1 : 0);
                c837850Wn6.put("is_teen_mode", ScenesDetector.LJIIJJI() ? 1 : 0);
            }
            if (C1244540iNl.LIZ && Intrinsics.areEqual(c837850Wn6.opt("source"), C1245800iPn.LIZ.name())) {
                JSONObject jSONObjectLIZ = C0XNR.LIZ(c837850Wn6);
                if (jSONObjectLIZ != null) {
                    C0ITG.LIZ(timonEntity, new ALambdaS858S0100000_27(jSONObjectLIZ, 120));
                }
                return true;
            }
            TMDataCollector.INSTANCE.reportAppLog("timon_pipeline_apm", c837850Wn6, false, null);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.pipeline.ApmParams");
    }
}
