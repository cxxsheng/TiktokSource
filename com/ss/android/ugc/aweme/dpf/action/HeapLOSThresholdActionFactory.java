package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272060j69;
import com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HeapLOSThresholdActionFactory implements IActionFactory {
    public static HeapLOSThresholdActionFactory LIZJ() {
        return new HeapLOSThresholdActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "heap_los_exclusion_threshold";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "jsonPrimitive");
        final int asInt = jsonPrimitive.getAsInt();
        return new AbstractC1268410j0G(asInt) { // from class: X.0j0F
            public final int LIZ;

            {
                this.LIZ = asInt;
            }

            @Override // X.AbstractC1268410j0G
            public final int LIZ(ScenarioAndActionContext actionContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                int i = this.LIZ;
                if (i > 0) {
                    HeapLargeObjectExclusion.nativeSetLargeObjectThreshold(i);
                    return 0;
                }
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new C1272060j69("HeapLOSThresholdAction should be gen by jsonPrimitive");
    }
}
