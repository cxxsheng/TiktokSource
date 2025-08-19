package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491590ooE;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_fetch_session_info {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491590ooE() { // from class: X.0ooC
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0ooD, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1491610ooG params = (InterfaceC1491610ooG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1491590ooE() { // from class: X.0ooD
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1491610ooG params2, CompletionBlock<InterfaceC1491600ooF> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(params2.getIdentifier());
                            InterfaceC1491600ooF interfaceC1491600ooF = (InterfaceC1491600ooF) XBridgeKTXKt.createXModel(InterfaceC1491600ooF.class);
                            if (jSONObjectLIZJ != null) {
                                interfaceC1491600ooF.setId_existed(1);
                                interfaceC1491600ooF.setInfo(C600502Fs.LIZIZ(jSONObjectLIZJ));
                            } else {
                                interfaceC1491600ooF.setId_existed(0);
                                interfaceC1491600ooF.setInfo(C600502Fs.LIZIZ(new JSONObject()));
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1491600ooF, null, 2, null);
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                JSONObject jSONObjectLJ = C167H.LJ(params.getIdentifier());
                InterfaceC1491600ooF interfaceC1491600ooF = (InterfaceC1491600ooF) XBridgeKTXKt.createXModel(InterfaceC1491600ooF.class);
                if (jSONObjectLJ != null) {
                    interfaceC1491600ooF.setId_existed(1);
                    interfaceC1491600ooF.setInfo(C600502Fs.LIZIZ(jSONObjectLJ));
                } else {
                    interfaceC1491600ooF.setId_existed(0);
                    interfaceC1491600ooF.setInfo(C600502Fs.LIZIZ(new JSONObject()));
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491600ooF, null, 2, null);
            }
        };
    }
}
