package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import defpackage.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_im_getIncentiveChatInvitePanelInfo {
    public static IDLXBridgeMethod create() {
        return new y() { // from class: X.0oxS
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Integer num;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                InterfaceC1497280oxP interfaceC1497280oxP = (InterfaceC1497280oxP) XBridgeKTXKt.createXModel(InterfaceC1497280oxP.class);
                Integer num2 = 0;
                if (C1855070yGU.LIZIZ.LIZJ().LJIILL(null, false)) {
                    num = 1;
                } else {
                    num = num2;
                }
                interfaceC1497280oxP.setShowGroupChat(num);
                if (IncentiveChatSelectGroupPanelSettings.INSTANCE.getEnableF2FCreateGroup()) {
                    num2 = 1;
                }
                interfaceC1497280oxP.setHasFaceToFaceEntry(num2);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1497280oxP, null, 2, null);
            }
        };
    }
}
