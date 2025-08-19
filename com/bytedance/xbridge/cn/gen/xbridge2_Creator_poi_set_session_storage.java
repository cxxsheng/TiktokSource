package com.bytedance.xbridge.cn.gen;

import X.AbstractC1490950onC;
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
public class xbridge2_Creator_poi_set_session_storage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1490950onC() { // from class: X.0onG
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1490980onF params = (InterfaceC1490980onF) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!CubeSettings.LIZIZ().getDisablePoiLynxEventCenter()) {
                    String identifier = params.getIdentifier();
                    JSONObject jSONObjectLIZLLL = C600502Fs.LIZLLL(params.getInfo());
                    ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
                    if (iCubeServiceCreateICubeServicebyMonsterPlugin != null) {
                        iCubeServiceCreateICubeServicebyMonsterPlugin.saveDataToLynxEventCenter(identifier, jSONObjectLIZLLL);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1490960onD.class), null, 2, null);
                }
            }
        };
    }
}
