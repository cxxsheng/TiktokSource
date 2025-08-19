package com.bytedance.xbridge.cn.gen;

import X.AbstractC1322830kQ2;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_getElderModeState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1322830kQ2() { // from class: X.0kQ3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IElderModeService iElderModeServiceLJFF = ElderModeServiceImpl.LJFF();
                if (iElderModeServiceLJFF == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no valid ElderModeService", null, 4, null);
                    return;
                }
                InterfaceC1322850kQ4 interfaceC1322850kQ4 = (InterfaceC1322850kQ4) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1322850kQ4.class);
                interfaceC1322850kQ4.setCurrentState(Boolean.valueOf(iElderModeServiceLJFF.isElderModeEnable()));
                int iLIZLLL = iElderModeServiceLJFF.LIZLLL();
                int i = 2;
                if (iLIZLLL != 1) {
                    if (iLIZLLL != 2) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                }
                interfaceC1322850kQ4.setDelayEffectState(Integer.valueOf(i));
                callback.onSuccess(interfaceC1322850kQ4, "success");
            }
        };
    }
}
