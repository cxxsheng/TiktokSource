package com.bytedance.caijing.sdk.biz.outerpay;

import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJOuterPay {
    public static final CJOuterPay LIZ = new CJOuterPay();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(215));

    public static void LIZIZ() {
        LIZ(AFLambdaS337S0000000_39.get$arr$(216));
    }

    static {
        LIZ(AFLambdaS337S0000000_39.get$arr$(214));
    }

    public static void LIZ(final Function0 function0) {
        IHostEnvController envController;
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null && (envController = cJHostService.getEnvController()) != null) {
            envController.ensureCJPluginEnvReady("CJOuterPay", new CJCallback<PluginState>() { // from class: com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay$ensureCJPluginReady$1
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isSuccess()) {
                        function0.invoke();
                        return;
                    }
                    CJOuterPay.LIZ.getClass();
                    ALogService aLogService = (ALogService) CJOuterPay.LIZIZ.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CJPlugin not ready: ");
                    sb.append(result);
                    aLogService.w("CJOuterPay", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public static void LIZJ(AppCompatActivity activity, Intent intent, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        ALogService aLogService = (ALogService) cJServiceManager.getService(ALogService.class);
        if (aLogService != null) {
            aLogService.d("CJOuterPay", "enter startOuterPayNew()");
        }
        ((CJOuterPayApiService) cJServiceManager.getServiceNonNull(CJOuterPayApiService.class)).startOuterPayNew(activity, intent, viewGroup, z);
    }
}
