package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import defpackage.b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_activateDylitePendant {
    public static IDLXBridgeMethod create() {
        return new b() { // from class: X.0fFD
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1123930fFE interfaceC1123930fFE = (InterfaceC1123930fFE) GoldPendantService.INSTANCE.query(InterfaceC1123930fFE.class);
                if (interfaceC1123930fFE != null) {
                    interfaceC1123930fFE.LLFF();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1123900fFB.class), null, 2, null);
            }
        };
    }
}
