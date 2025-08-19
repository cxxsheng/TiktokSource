package com.bytedance.xbridge.cn.gen;

import X.C0KCO;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_shareRedPacket {
    public static IDLXBridgeMethod create() {
        return new C0KCO() { // from class: X.0KCR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KCQ params = (C0KCQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String identifyId = params.getIdentifyId();
                String str = "";
                if (identifyId == null) {
                    identifyId = "";
                }
                String schema = params.getSchema();
                if (schema == null) {
                    schema = "";
                }
                String scene = params.getScene();
                if (scene == null) {
                    scene = "";
                }
                String value = params.getValue();
                if (value != null) {
                    str = value;
                }
                C20663215md.LIZ(new C0KK5(identifyId, schema, scene, str));
            }
        };
    }
}
