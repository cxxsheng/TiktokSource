package com.bytedance.xbridge.cn.gen;

import X.AbstractC805430Vbu;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.account.TTAccountInit;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_setVerifyPortraitFlag {
    public static IDLXBridgeMethod create() {
        return new AbstractC805430Vbu() { // from class: X.0Vbt
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
                C0VYC.LIZLLL("AccountSDK", "setVerifyPortraitFlag");
                C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).LJJII(((InterfaceC805440Vbv) xBaseParamModel).getFlag());
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC805450Vbw.class), null, 2, null);
            }
        };
    }
}
