package com.ss.android.ugc.flow.impl;

import X.C2320431FlW;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.impl.PluginExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class PluginExtKt {
    public static IFlowPluginService LIZ;

    public static final void LIZ(Function1<? super IFlowPluginService, Unit> callback) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFlowServiceAsync: isPlugin ready = ");
        IFlowBizService iFlowBizServiceLJIL = FlowBizServiceImpl.LJIL();
        if (iFlowBizServiceLJIL != null) {
            boolValueOf = Boolean.valueOf(iFlowBizServiceLJIL.isFlowPluginReady());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i("FlowInit", StringBuilderCache.release(sb));
        LIZIZ(new ALambdaS912S0100000_28(callback, (Function1<? super Bundle, Unit>) 631));
    }

    public static final void LIZIZ(final Function1<? super IFlowPluginService, Unit> function1) {
        IFlowPluginService iFlowPluginService = LIZ;
        if (iFlowPluginService != null) {
            function1.invoke(iFlowPluginService);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean zIsFlowPluginReady = IFlowBizService.Companion.get().isFlowPluginReady();
        C2320431FlW c2320431FlWAddOnFail = ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(IFlowPluginService.class)).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0jt0
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) throws JSONException {
                IFlowPluginService iFlowPluginService2 = (IFlowPluginService) obj;
                C944810aaK.LIZ(jCurrentTimeMillis, true, zIsFlowPluginReady);
                if (!C222700mk.LIZ) {
                    ALog.i("FlowInit", "FlowPluginLoadAb = false ");
                    return;
                }
                if (C363701Mq.LIZ()) {
                    ALog.i("FlowInit", "FlowPluginDowngradeAb = false ");
                    return;
                }
                PluginExtKt.LIZ = iFlowPluginService2;
                function1.invoke(iFlowPluginService2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFlowServiceInner: service = ");
                sb.append(iFlowPluginService2);
                ALog.i("FlowInit", StringBuilderCache.release(sb));
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.0jsz
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) throws JSONException {
                function1.invoke(null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("run: exception ");
                sb.append(str);
                sb.append(" typeCode = ");
                sb.append(i);
                ALog.i("FlowInit", StringBuilderCache.release(sb));
                C944810aaK.LIZ(jCurrentTimeMillis, false, zIsFlowPluginReady);
            }
        });
        c2320431FlWAddOnFail.ui();
        c2320431FlWAddOnFail.requireByUser("flow_plugin");
    }
}
