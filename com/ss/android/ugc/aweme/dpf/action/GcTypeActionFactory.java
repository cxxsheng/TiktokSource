package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272080j6B;
import X.C1272340j6b;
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
public final class GcTypeActionFactory implements IActionFactory {
    public static GcTypeActionFactory LIZJ() {
        return new GcTypeActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "heap_gc_type_config";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        return C1272080j6B.LIZ(jsonPrimitive);
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) jsonObject, (Class<Object>) C1272340j6b.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        final C1272340j6b c1272340j6b = (C1272340j6b) objFromJson;
        return new AbstractC1268410j0G(c1272340j6b) { // from class: X.0j6Y
            public final int LIZ;
            public final int LIZIZ;

            {
                Intrinsics.checkNotNullParameter(c1272340j6b, "para");
                int iLIZIZ = c1272340j6b.LIZIZ();
                int iLIZ = c1272340j6b.LIZ();
                this.LIZ = iLIZIZ;
                this.LIZIZ = iLIZ;
            }

            @Override // X.AbstractC1268410j0G
            public final int LIZ(ScenarioAndActionContext actionContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                if (this.LIZ > 0) {
                    HeapGCOptimizerV2.setNextGCType(actionContext.LIZ(), this.LIZ);
                }
                int i = this.LIZIZ;
                LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
                if (i != -100) {
                    HeapGCOptimizerV2.setGCStepDiff(actionContext.LIZ(), this.LIZIZ);
                    return 0;
                }
                return 0;
            }
        };
    }
}
