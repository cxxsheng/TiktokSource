package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122920fDb;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge2_Creator_updateVideoHallLynxGlobalPropsData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122920fDb() { // from class: X.0fDw
            public final String c = "updateVideoHallLynxGlobalPropsData";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                XContextProviderFactory contextProviderFactory;
                InterfaceC1123140fDx interfaceC1123140fDx;
                ContextProviderFactory contextProviderFactory2;
                InterfaceC1122940fDd params = (InterfaceC1122940fDd) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String blockId = params.getBlockId();
                String apiData = params.getApiData();
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if ((contextProviderFactory3 == null || (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) == null || (interfaceC1123140fDx = (InterfaceC1123140fDx) contextProviderFactory2.provideInstance(InterfaceC1123140fDx.class)) == null) && ((contextProviderFactory = getContextProviderFactory()) == null || (interfaceC1123140fDx = (InterfaceC1123140fDx) contextProviderFactory.provideInstance(InterfaceC1123140fDx.class)) == null)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "dispatcher is null", null, 4, null);
                } else {
                    interfaceC1123140fDx.nb(blockId, apiData);
                    callback.onSuccess(new XBaseResultModel() { // from class: X.01Zs
                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return new LinkedHashMap();
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, "Success");
                }
            }
        };
    }
}
