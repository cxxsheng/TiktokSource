package com.bytedance.xbridge.cn.gen;

import X.AbstractC1502000p51;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.bridge.live.method.XUnRegisterMsgCenterMethod;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_unRegisterLiveLifeMsgCenter {
    public static IDLXBridgeMethod create() {
        return new AbstractC1502000p51() { // from class: X.0p50
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String strProvideContainerID;
                InterfaceC1502010p52 params = (InterfaceC1502010p52) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C01KH.LIZ()) {
                    new XUnRegisterMsgCenterMethod().LIZJ(params, callback, type);
                    return;
                }
                IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
                if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
                    strProvideContainerID = "";
                }
                if (PoiLiveServiceDelegate.LJIL().unRegisterLiveLifeMsgCenter(params.getEventName(), C1510510pIk.LJ(params.getExtra(), new ALambdaS82S1000000_31(strProvideContainerID, 12)), new ALambdaS999S0100000_12((IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class), 10)) == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                } else {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1502020p53.class), null, 2, null);
                }
            }
        };
    }
}
