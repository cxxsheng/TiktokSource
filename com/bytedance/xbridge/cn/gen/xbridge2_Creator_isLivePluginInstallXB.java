package com.bytedance.xbridge.cn.gen;

import X.AbstractC522790KVm;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_isLivePluginInstallXB {
    public static IDLXBridgeMethod create() {
        return new AbstractC522790KVm() { // from class: X.0KVp
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C2329561G0p.LIZ.hasPluginInstalled()) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01Zq
                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return new HashMap();
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "live plugin unInstalled", null, 4, null);
                }
            }
        };
    }
}
