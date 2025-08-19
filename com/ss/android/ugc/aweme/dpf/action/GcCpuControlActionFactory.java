package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272080j6B;
import X.C1272290j6W;
import X.C1272300j6X;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class GcCpuControlActionFactory implements IActionFactory {
    public static GcCpuControlActionFactory LIZJ() {
        return new GcCpuControlActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
        return "heap_gc_cpu_config";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        return C1272080j6B.LIZ(jsonPrimitive);
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new C1272300j6X((C1272290j6W) GsonProtectorUtils.fromJson(new Gson(), (JsonElement) jsonObject, C1272290j6W.class));
    }
}
