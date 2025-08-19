package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122850fDU;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_triggerTimingWithKey {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122850fDU() { // from class: X.0fDX
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1122870fDW params = (InterfaceC1122870fDW) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (params.getKey().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "key is empty", null, 4, null);
                    return;
                }
                VirgoServiceImpl.LJIIIIZZ().LJI(params.getKey());
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1122860fDV.class);
                ((InterfaceC1122860fDV) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
