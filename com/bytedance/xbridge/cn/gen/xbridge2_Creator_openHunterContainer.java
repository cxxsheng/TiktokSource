package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123270fEA;
import android.net.Uri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge2_Creator_openHunterContainer {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123270fEA() { // from class: X.0fED
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String jSONString;
                JSONObject jSONObject;
                InterfaceC1123290fEC params = (InterfaceC1123290fEC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1683010tmy c1683010tmy = C1683010tmy.LIZ;
                Map<String, Object> serverData = params.getServerData();
                if (serverData != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(serverData);
                } else {
                    jSONString = null;
                }
                Map<String, Object> clientData = params.getClientData();
                if (clientData != null) {
                    jSONObject = FormatExtensionKtKt.toJSONObject(clientData);
                } else {
                    jSONObject = null;
                }
                int iLIZIZ = c1683010tmy.LIZIZ(new C1AVL(new HunterDynamicData(jSONString, jSONObject, null, null, null, null, null, null, 1020), null));
                C1AVK c1avk = C1AVK.LIZ;
                Uri uri = Uri.parse(params.getSchema());
                Integer numValueOf = Integer.valueOf(iLIZIZ);
                c1avk.getClass();
                boolean zLIZIZ = C1AVK.LIZIZ(uri, numValueOf);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123260fE9.class);
                ((InterfaceC1123260fE9) xBaseModelCreateXModel).setCode(Integer.valueOf(zLIZIZ ? 1 : 0));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
