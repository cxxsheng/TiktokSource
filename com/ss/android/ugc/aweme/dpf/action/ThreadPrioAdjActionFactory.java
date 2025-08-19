package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1272080j6B;
import X.C1272480j6p;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadPrioAdjActionFactory implements IActionFactory {
    public static ThreadPrioAdjActionFactory LIZJ() {
        return new ThreadPrioAdjActionFactory();
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final String getKey() {
        return "thread_prio_adj";
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZ(JsonPrimitive jsonPrimitive) {
        return C1272080j6B.LIZ(jsonPrimitive);
    }

    @Override // com.ss.android.ugc.aweme.dpf.model.IActionFactory
    public final AbstractC1268410j0G LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new C1272480j6p(JsonObjectExtensionKt.LJFF(jsonObject, "thread_config"), JsonObjectExtensionKt.LJ(jsonObject, "priority", 0));
    }
}
