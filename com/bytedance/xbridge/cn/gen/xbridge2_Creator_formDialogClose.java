package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494500osv;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_formDialogClose {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494500osv() { // from class: X.0osx
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1494510osw params = (InterfaceC1494510osw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Number submit_result = params.getSubmit_result();
                if (submit_result != null && submit_result.intValue() == 1) {
                    EventBusWrapper.post(new C1494550ot0());
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1494530osy.class), null, 2, null);
            }
        };
    }
}
