package com.bytedance.xbridge.cn.gen;

import X.AbstractC20347914cs;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.ugc.aweme.large_font_mode_impl.xbridge.SetElderModeStateJsb;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class xbridge3_Creator_setElderModeState {
    public static IDLXBridgeMethod create() {
        return new AbstractC20347914cs() { // from class: X.14cw
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC20348214cv params = (InterfaceC20348214cv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                SetElderModeStateJsb.LIZ(params.getToState(), params.getShouldDelayEffect(), params.getEnterFrom(), bridgeContext.getOwnerActivity(), new InterfaceC20350714dK() { // from class: X.14cx
                    @Override // X.InterfaceC20350714dK
                    public final void LIZIZ(int i, String resultMsg) {
                        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                        InterfaceC20348014ct interfaceC20348014ct = (InterfaceC20348014ct) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC20348014ct.class);
                        interfaceC20348014ct.setResult(Integer.valueOf(i));
                        interfaceC20348014ct.setResultMsg(resultMsg);
                        callback.onSuccess(interfaceC20348014ct, resultMsg);
                    }

                    @Override // X.InterfaceC20350714dK
                    public final void LIZ(int i, int i2, String resultMsg) {
                        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                        InterfaceC20348014ct interfaceC20348014ct = (InterfaceC20348014ct) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC20348014ct.class);
                        interfaceC20348014ct.setResult(Integer.valueOf(i2));
                        interfaceC20348014ct.setResultMsg(resultMsg);
                        callback.onFailure(i, resultMsg, interfaceC20348014ct);
                    }
                });
            }
        };
    }
}
