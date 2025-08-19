package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272080j6B;
import X.C1272330j6a;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class GcStepAdjActionFactory implements IActionFactory {
    public static GcStepAdjActionFactory LIZJ() {
        return new GcStepAdjActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "heap_gc_step_config";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        return C1272080j6B.LIZ(jsonPrimitive);
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) jsonObject, (Class<Object>) C1272330j6a.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        final C1272330j6a c1272330j6a = (C1272330j6a) objFromJson;
        return new AbstractC1268410j0G(c1272330j6a) { // from class: X.0j6Z
            public final int LIZ;
            public final int LIZIZ;

            {
                Intrinsics.checkNotNullParameter(c1272330j6a, "para");
                int iLIZIZ = c1272330j6a.LIZIZ();
                int iLIZ = c1272330j6a.LIZ();
                this.LIZ = iLIZIZ;
                this.LIZIZ = iLIZ;
            }

            @Override // X.AbstractC1268410j0G
            public final int LIZ(ScenarioAndActionContext actionContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                if (this.LIZ >= 0 && this.LIZIZ >= 0) {
                    HeapGCOptimizerV2.optimizeOnGCStep(actionContext.LIZ(), this.LIZ, this.LIZIZ);
                    return 0;
                }
                return -1;
            }
        };
    }
}
