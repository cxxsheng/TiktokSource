package com.bytedance.xbridge.cn.gen;

import X.AbstractC1829240xap;
import android.os.Bundle;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_account_getCarrierPhone {
    public static IDLXBridgeMethod create() {
        return new AbstractC1829240xap() { // from class: X.0xat
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock completionBlock) {
                InterfaceC1829270xas interfaceC1829270xas = (InterfaceC1829270xas) xBaseParamModel;
                InterfaceC799770VIu interfaceC799770VIu = (InterfaceC799770VIu) C0VY2.LIZ(InterfaceC799770VIu.class);
                if (interfaceC799770VIu == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "one key login service un register", null, 4, null);
                } else {
                    interfaceC799770VIu.LIZLLL(interfaceC1829270xas.getScene(), Intrinsics.areEqual(interfaceC1829270xas.getIgnoreCache(), Boolean.TRUE), new C0VIV() { // from class: X.0xaw
                        @Override // X.C0VIV
                        public final void LJ(C0V1C c0v1c) {
                            String str;
                            CompletionBlock completionBlock2 = completionBlock;
                            if (c0v1c == null || (str = c0v1c.LIZLLL) == null) {
                                str = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str, null, 4, null);
                        }

                        @Override // X.C0VIV
                        public final void LIZ(Bundle bundle) {
                            if (bundle == null) {
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "result bundle is null", null, 4, null);
                                return;
                            }
                            String string = bundle.getString("security_phone");
                            String string2 = bundle.getString("carrier_from");
                            CompletionBlock completionBlock2 = completionBlock;
                            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1829260xar.class);
                            InterfaceC1829260xar interfaceC1829260xar = (InterfaceC1829260xar) xBaseModelCreateModel;
                            interfaceC1829260xar.setPhone(string);
                            interfaceC1829260xar.setCarrier(string2);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                        }
                    });
                }
            }
        };
    }
}
