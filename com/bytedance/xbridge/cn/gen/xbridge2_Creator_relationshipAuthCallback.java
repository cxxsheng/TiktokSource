package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491900ooj;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_relationshipAuthCallback {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491900ooj() { // from class: X.0oom
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1491920ool params = (InterfaceC1491920ool) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String authId = params.getAuthId();
                String clientKey = params.getClientKey();
                RelationAuthManager value = RelationAuthManager.LIZJ.getValue();
                value.getClass();
                Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                Intrinsics.checkNotNullParameter(authId, "authId");
                C05GI c05gi = (C05GI) ((HashMap) value.LIZIZ.getValue()).remove(authId);
                if (c05gi == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can't find callback", null, 4, null);
                    return;
                }
                Number errCode = params.getErrCode();
                if (Intrinsics.areEqual((Object) errCode, (Object) 0)) {
                    c05gi.onConfirm();
                } else if (Intrinsics.areEqual((Object) errCode, (Object) (-1))) {
                    c05gi.onCancel();
                } else {
                    c05gi.onFail(params.getErrCode().intValue(), params.getErrMsg());
                }
                callback.onRawSuccess(null);
            }
        };
    }
}
