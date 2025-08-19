package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272060j69;
import com.bytedance.common.jato.boost.RSpaceLiveRatioOpt;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RSpaceLiveRatioActionFactory implements IActionFactory {
    public static RSpaceLiveRatioActionFactory LIZJ() {
        return new RSpaceLiveRatioActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "rs_live_ratio";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "jsonPrimitive");
        final int asInt = jsonPrimitive.getAsInt();
        return new AbstractC1268410j0G(asInt) { // from class: X.0j6T
            public final int LIZ;

            {
                this.LIZ = asInt;
            }

            @Override // X.AbstractC1268410j0G
            public final int LIZ(ScenarioAndActionContext actionContext) {
                Intrinsics.checkNotNullParameter(actionContext, "actionContext");
                int i = this.LIZ;
                LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
                if (i != -100) {
                    RSpaceLiveRatioOpt.regionSpaceLiveRatioOpt(i, 2);
                    return 0;
                }
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new C1272060j69("RSpaceLiveRatioAction should be gen by jsonPrimitive");
    }
}
