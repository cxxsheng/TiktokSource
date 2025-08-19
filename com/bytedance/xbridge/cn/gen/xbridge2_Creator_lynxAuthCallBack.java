package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491880ooh;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.auth.AuthModelManager;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_lynxAuthCallBack {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491880ooh() { // from class: X.0oos
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                AbstractC2334861GKz abstractC2334861GKz;
                InterfaceC1491890ooi params = (InterfaceC1491890ooi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
                AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
                String authId = params.getAuthId();
                authModelManagerLIZ.getClass();
                Intrinsics.checkNotNullParameter(authId, "authId");
                AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) ((Map) authModelManagerLIZ.LIZ.getValue()).get(authId);
                if (authLevelViewModel != null) {
                    abstractC2334861GKz = authLevelViewModel.K;
                } else {
                    abstractC2334861GKz = null;
                }
                int iIntValue = 0;
                if (abstractC2334861GKz == null) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491860oof.class);
                    ((InterfaceC1491860oof) xBaseModelCreateXModel).setCode(0);
                    callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "lynx auth callback listener is null");
                    return;
                }
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                Number errCode = params.getErrCode();
                if (errCode != null) {
                    iIntValue = errCode.intValue();
                }
                sendAuth$Response.errorCode = iIntValue;
                sendAuth$Response.errorMsg = params.getErrMsg();
                sendAuth$Response.authCode = params.getCode();
                sendAuth$Response.grantedPermissions = params.getGrantedPermissions();
                InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
                if (interfaceC2334821GKv != null) {
                    interfaceC2334821GKv.onLynxAuthResult(sendAuth$Response);
                }
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1491860oof.class);
                ((InterfaceC1491860oof) xBaseModelCreateXModel2).setCode(1);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "");
            }
        };
    }
}
