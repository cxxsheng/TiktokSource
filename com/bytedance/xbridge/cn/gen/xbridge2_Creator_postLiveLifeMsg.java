package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123810fF2;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.bridge.live.method.XPostMsgMethod;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_postLiveLifeMsg {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123810fF2() { // from class: X.0p55
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String strProvideContainerID;
                Map<String, ? extends Object> mapLJII;
                InterfaceC1123830fF4 params = (InterfaceC1123830fF4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C01KH.LIZ()) {
                    new XPostMsgMethod().LIZJ(params, callback, type);
                    return;
                }
                IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
                if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
                    strProvideContainerID = "";
                }
                JsonObject jsonObjectPostMsg = PoiLiveServiceDelegate.LJIL().postMsg(params.getEventName(), C1510510pIk.LJ(params.getExtra(), new ALambdaS82S1000000_31(strProvideContainerID, 10)), C1510510pIk.LJ(params.getParams(), null), new ALambdaS999S0100000_12((IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class), 8));
                if (jsonObjectPostMsg.get("status").getAsInt() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123800fF1.class);
                InterfaceC1123800fF1 interfaceC1123800fF1 = (InterfaceC1123800fF1) xBaseModelCreateXModel;
                JsonElement jsonElement = jsonObjectPostMsg.get("data");
                if (jsonElement != null) {
                    mapLJII = C513001sT.LJII(jsonElement);
                } else {
                    mapLJII = null;
                }
                interfaceC1123800fF1.setData(mapLJII);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
