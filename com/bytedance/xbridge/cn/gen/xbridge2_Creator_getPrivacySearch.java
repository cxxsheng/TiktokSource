package com.bytedance.xbridge.cn.gen;

import X.AbstractC1126530fJQ;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_getPrivacySearch {
    public static IDLXBridgeMethod create() {
        return new AbstractC1126530fJQ() { // from class: X.0fJS
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strLIZ = PrivacySearchManager.LIZ();
                InterfaceC1126540fJR interfaceC1126540fJR = (InterfaceC1126540fJR) XBridgeKTXKt.createXModel(InterfaceC1126540fJR.class);
                interfaceC1126540fJR.setState(strLIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1126540fJR, null, 2, null);
            }
        };
    }
}
