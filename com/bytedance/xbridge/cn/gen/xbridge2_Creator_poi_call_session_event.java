package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491010onI;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_call_session_event {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491010onI() { // from class: X.0onH
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1491020onJ params = (InterfaceC1491020onJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!CubeSettings.LIZIZ().getDisablePoiLynxEventCenter()) {
                    String identifier = params.getIdentifier();
                    String name = params.getName();
                    JSONObject json = params.toJSON();
                    ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
                    if (iCubeServiceCreateICubeServicebyMonsterPlugin != null) {
                        iCubeServiceCreateICubeServicebyMonsterPlugin.sendEventByLynxEventCenter(name, json, identifier);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491030onK.class), null, 2, null);
                }
            }
        };
    }
}
