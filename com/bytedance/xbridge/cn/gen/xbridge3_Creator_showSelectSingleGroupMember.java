package com.bytedance.xbridge.cn.gen;

import X.AbstractC1498050oye;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_showSelectSingleGroupMember {
    public static IDLXBridgeMethod create() {
        return new AbstractC1498050oye() { // from class: X.0oyi
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1498060oyf params = (InterfaceC1498060oyf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getConversationID().length() == 0) {
                    callback.onFailure(0, "", null);
                } else {
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    GroupMemberManager.LJIIJJI(params.getConversationID(), new ALambdaS509S0200000_36(params, (InterfaceC1498060oyf) callback, (CompletionBlock<InterfaceC1498030oyc>) 39), true);
                }
            }
        };
    }
}
