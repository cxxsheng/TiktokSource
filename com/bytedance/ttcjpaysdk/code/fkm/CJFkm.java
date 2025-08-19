package com.bytedance.ttcjpaysdk.code.fkm;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.fkm.api.ICJFkmApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS0S2000300_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJFkm implements ICJFkmApi {
    public static final CJFkm INSTANCE = new CJFkm();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(213));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(302));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(301));

    public final void init() {
    }

    public static void LIZIZ() {
        ALogService aLogService = (ALogService) LIZ.getValue();
        if (aLogService != null) {
            aLogService.i("CJFkm", "preload");
        }
        LIZ(AFLambdaS337S0000000_39.get$arr$(303));
    }

    public static void LIZJ() {
        ALogService aLogService = (ALogService) LIZ.getValue();
        if (aLogService != null) {
            aLogService.i("CJFkm", "preloadConfigFromAB");
        }
        LIZ(AFLambdaS337S0000000_39.get$arr$(304));
    }

    static {
        LIZ(AFLambdaS337S0000000_39.get$arr$(300));
    }

    public static void LIZ(final Function0 function0) {
        IHostEnvController envController;
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null && (envController = cJHostService.getEnvController()) != null) {
            envController.ensureCJPluginEnvReady("CJFkm", new CJCallback<PluginState>() { // from class: com.bytedance.ttcjpaysdk.code.fkm.CJFkm$ensureCJPluginReady$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    CJFkm.INSTANCE.getClass();
                    ALogService aLogService = (ALogService) CJFkm.LIZ.getValue();
                    if (aLogService != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CJPlugin: ");
                        sb.append(result);
                        aLogService.d("CJFkm", StringBuilderCache.release(sb));
                    }
                    if (result.isSuccess()) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ttcjpaysdk.code.fkm.api.ICJFkmApi
    public void onReceiveByteSyncEvent(String str, long j, long j2, long j3, String str2) {
        LIZ(new ALambdaS0S2000300_39(str, j, j2, j3, str2, 1));
    }
}
