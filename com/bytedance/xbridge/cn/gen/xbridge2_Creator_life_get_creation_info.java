package com.bytedance.xbridge.cn.gen;

import X.C16Y0;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_life_get_creation_info {
    public static IDLXBridgeMethod create() {
        return new C16Y0() { // from class: X.16Xy
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C16Y1 params = (C16Y1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String creationId = params.getCreationId();
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                C729810SdE c729810SdE = (C729810SdE) ((HashMap) C729820SdF.LIZ).get(creationId);
                InterfaceC20834416Xz interfaceC20834416Xz = (InterfaceC20834416Xz) XBridgeKTXKt.createXModel(InterfaceC20834416Xz.class);
                if (c729810SdE != null) {
                    interfaceC20834416Xz.setTitle(c729810SdE.LIZIZ);
                    interfaceC20834416Xz.setAutoASR(c729810SdE.LIZJ);
                    interfaceC20834416Xz.setCustomVideoURI(c729810SdE.LIZLLL);
                    interfaceC20834416Xz.setDefaultVideoURI(c729810SdE.LJ);
                    interfaceC20834416Xz.setImageAlbumStyle(c729810SdE.LJFF);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC20834416Xz, null, 2, null);
            }
        };
    }
}
