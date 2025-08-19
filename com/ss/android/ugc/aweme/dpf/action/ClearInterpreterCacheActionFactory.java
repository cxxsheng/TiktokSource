package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272060j69;
import com.bytedance.common.jato.memory.SweepInterpreterCacheOpt;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ClearInterpreterCacheActionFactory implements IActionFactory {
    public static ClearInterpreterCacheActionFactory LIZJ() {
        return new ClearInterpreterCacheActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "clear_interpreter_enable";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "jsonPrimitive");
        final boolean asBoolean = jsonPrimitive.getAsBoolean();
        return new AbstractC1268410j0G(asBoolean) { // from class: X.0j6S
            public final boolean LIZ;

            {
                this.LIZ = asBoolean;
            }

            @Override // X.AbstractC1268410j0G
            public final int LIZ(ScenarioAndActionContext actionContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                if (this.LIZ) {
                    SweepInterpreterCacheOpt.enable();
                    return 0;
                }
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new C1272060j69("ClearInterpreterCacheAction should be gen by jsonPrimitive");
    }
}
