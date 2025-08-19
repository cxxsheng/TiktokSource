package com.bytedance.xbridge.cn.gen;

import X.AbstractC533820Kpt;
import Y.ACallableS0S2000000_9;
import Y.AContinuationS663S0100000_12;
import bolts.Task;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_studio_core_queryUserInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC533820Kpt() { // from class: X.0Kpu
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC533840Kpv params = (InterfaceC533840Kpv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (params.getUserId().length() > 0) {
                    Task.callInBackground(new ACallableS0S2000000_9(params.getUserId(), params.getSecUserId(), 3)).continueWith(new AContinuationS663S0100000_12(callback, 9));
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "uesId is null", null, 4, null);
                }
            }
        };
    }
}
