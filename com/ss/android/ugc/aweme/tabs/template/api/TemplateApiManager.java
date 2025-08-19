package com.ss.android.ugc.aweme.tabs.template.api;

import X.InterfaceC414700G7t;
import Y.AContinuationS661S0100000_9;
import com.ss.android.ugc.aweme.tabs.template.api.TemplateApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateApiManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS305S0000000_9.get$arr$(635));

    public static void LIZ(String templateId, int i, InterfaceC414700G7t callback) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((TemplateApi.API) LIZ.getValue()).changeTemplateType(templateId, i).continueWith(new AContinuationS661S0100000_9(callback, 1));
    }
}
