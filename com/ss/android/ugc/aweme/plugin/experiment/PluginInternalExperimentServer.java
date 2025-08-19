package com.ss.android.ugc.aweme.plugin.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("plugin_internal_exp_server")
/* loaded from: classes.dex */
public final class PluginInternalExperimentServer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PluginInternalExperimentServer$experimentValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInternalExperimentServer$experimentValue$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iIntValue;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!Intrinsics.areEqual(appContextManager.getChannel(), "integration") && !Intrinsics.areEqual(appContextManager.getChannel(), "qtp")) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 1;
                }
                iIntValue = ((Number) callScope.getCallResult().value).intValue();
            } else {
                iIntValue = 2;
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
