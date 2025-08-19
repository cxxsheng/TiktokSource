package com.bytedance.xbridge.cn.gen;

import X.AbstractC1138700fd3;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatShowPendantExtendArea {
    public static IDLXBridgeMethod create() {
        return new AbstractC1138700fd3() { // from class: X.0fd2
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1138710fd4 params = (InterfaceC1138710fd4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, ? extends Object> pendantExpandArea = params.getPendantExpandArea();
                InterfaceC1126360fJ9 interfaceC1126360fJ9 = (InterfaceC1126360fJ9) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
                if (interfaceC1126360fJ9 != null) {
                    interfaceC1126360fJ9.LLJJL(pendantExpandArea);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1138720fd5.class), null, 2, null);
            }
        };
    }
}
