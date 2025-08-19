package com.bytedance.xbridge.cn.gen;

import X.AbstractC1351050l9Y;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_fissionTaskRiskDetection {
    public static IDLXBridgeMethod create() {
        return new AbstractC1351050l9Y() { // from class: X.0l9X
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
                timonClipboardSuite.getClass();
                List<String> list = TimonClipboardSuite.LJIIIZ;
                long jLJIIIIZZ = timonClipboardSuite.LJIIIIZZ("");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1351060l9Z.class);
                InterfaceC1351060l9Z interfaceC1351060l9Z = (InterfaceC1351060l9Z) xBaseModelCreateXModel;
                interfaceC1351060l9Z.setPatterns(list);
                if (jLJIIIIZZ == null) {
                    jLJIIIIZZ = 0L;
                }
                interfaceC1351060l9Z.setClipboardTimestamp(jLJIIIIZZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
