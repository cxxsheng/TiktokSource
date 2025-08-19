package com.bytedance.xbridge.cn.gen;

import X.AbstractC517370KAq;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_checkApprenticeHelpAndShowToast {
    public static IDLXBridgeMethod create() {
        return new AbstractC517370KAq() { // from class: X.0KAu
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                FriendVideoShareVM friendVideoShareVMLIZ = C995503o6.LIZ(bridgeContext.getOwnerActivity());
                if (friendVideoShareVMLIZ != null) {
                    friendVideoShareVMLIZ.bl1();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC517390KAs.class), null, 2, null);
            }
        };
    }
}
