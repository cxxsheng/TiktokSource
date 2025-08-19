package com.bytedance.xbridge.cn.gen;

import X.AbstractC1389780mA1;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_ckhCheckTemplateDownloadState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1389780mA1() { // from class: X.0mA4
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                AbstractC1389860mA9 c1389870mAA;
                int i;
                InterfaceC1389800mA3 params = (InterfaceC1389800mA3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1389790mA2.class);
                InterfaceC1389790mA2 interfaceC1389790mA2 = (InterfaceC1389790mA2) xBaseModelCreateXModel;
                String templateId = params.getTemplateID();
                Intrinsics.checkNotNullParameter(templateId, "templateId");
                C1388330m7g c1388330m7gLIZ = C1140970fgi.LIZ(templateId);
                if (c1388330m7gLIZ != null) {
                    c1389870mAA = new C1389870mAA(c1388330m7gLIZ);
                } else if (((ConcurrentHashMap) C1389820mA5.LIZ).get(templateId) != null) {
                    c1389870mAA = C1389890mAC.LIZ;
                } else {
                    c1389870mAA = C1389900mAD.LIZ;
                }
                if (c1389870mAA instanceof C1389890mAC) {
                    i = 1;
                } else if (c1389870mAA instanceof C1389870mAA) {
                    i = 0;
                } else {
                    i = 2;
                }
                interfaceC1389790mA2.setState(Integer.valueOf(i));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
