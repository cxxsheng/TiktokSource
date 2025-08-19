package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122790fDO;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_controlFeedLifeHorizonPlay {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122790fDO() { // from class: X.0fDQ
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1122820fDR params = (InterfaceC1122820fDR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (TextUtils.isEmpty(params.getScene())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "scene is empty", null, 4, null);
                    return;
                }
                EventBusWrapper.post(new C1014100cO5(params.getScene()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1122800fDP.class);
                ((InterfaceC1122800fDP) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
