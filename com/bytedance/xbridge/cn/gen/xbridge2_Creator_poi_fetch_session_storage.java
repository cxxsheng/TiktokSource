package com.bytedance.xbridge.cn.gen;

import X.AbstractC1220680hlH;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge2_Creator_poi_fetch_session_storage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1220680hlH() { // from class: X.0hlL
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                JSONObject dataFromLynxEventCenter;
                InterfaceC1220710hlK params = (InterfaceC1220710hlK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!CubeSettings.LIZIZ().getDisablePoiLynxEventCenter()) {
                    String identifier = params.getIdentifier();
                    String key = params.getKey();
                    if (key == null) {
                        key = "";
                    }
                    ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
                    if (iCubeServiceCreateICubeServicebyMonsterPlugin != null && (dataFromLynxEventCenter = iCubeServiceCreateICubeServicebyMonsterPlugin.readDataFromLynxEventCenter(identifier, key)) != null) {
                        InterfaceC1220690hlI interfaceC1220690hlI = (InterfaceC1220690hlI) XBridgeKTXKt.createXModel(InterfaceC1220690hlI.class);
                        interfaceC1220690hlI.setResponse(C600502Fs.LIZIZ(dataFromLynxEventCenter));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1220690hlI, null, 2, null);
                    }
                }
            }
        };
    }
}
