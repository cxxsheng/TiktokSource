package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123850fF6;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_batchCollectInformation {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123850fF6() { // from class: X.0fF8
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1123840fF5 params = (InterfaceC1123840fF5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> params2 = params.getParams();
                if (params2.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "params is empty", null, 4, null);
                    return;
                }
                IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
                for (Map.Entry<String, Object> entry : params2.entrySet()) {
                    if (entry.getKey().length() > 0) {
                        iVirgoServiceLJIIIIZZ.LIZ(entry.getKey(), entry.getValue(), null);
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123860fF7.class);
                ((InterfaceC1123860fF7) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
