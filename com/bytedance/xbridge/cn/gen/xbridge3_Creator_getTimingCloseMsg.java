package com.bytedance.xbridge.cn.gen;

import X.AbstractC1321940kOb;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_getTimingCloseMsg {
    public static IDLXBridgeMethod create() {
        return new AbstractC1321940kOb() { // from class: X.0kOX
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                TimingCloseManager.LIZ.getClass();
                C1318380kIr c1318380kIrLIZIZ = TimingCloseManager.LIZIZ();
                InterfaceC1321920kOZ interfaceC1321920kOZ = (InterfaceC1321920kOZ) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1321920kOZ.class);
                interfaceC1321920kOZ.setTotalCountdownTime(Long.valueOf(c1318380kIrLIZIZ.LIZ));
                interfaceC1321920kOZ.setRemainCountdownTime(Long.valueOf(c1318380kIrLIZIZ.LIZIZ));
                interfaceC1321920kOZ.setRunning(Boolean.valueOf(c1318380kIrLIZIZ.LIZJ));
                interfaceC1321920kOZ.setTimingCloseType(Integer.valueOf(c1318380kIrLIZIZ.LIZLLL.ordinal()));
                long j = C1318880kJf.LIZ;
                if (j < 0) {
                    j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("timing_close_data", 1).getLong("pre_timing_close_time", 0L);
                    C1318880kJf.LIZ = j;
                }
                interfaceC1321920kOZ.setTimingClosePreTime(Long.valueOf(j));
                int i = C1318880kJf.LIZIZ;
                if (i < 0) {
                    i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("timing_close_data", 1).getInt("pre_timing_close_type", 0);
                    C1318880kJf.LIZIZ = i;
                }
                interfaceC1321920kOZ.setTimingClosePreType(Integer.valueOf(i));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1321920kOZ, null, 2, null);
            }
        };
    }
}
