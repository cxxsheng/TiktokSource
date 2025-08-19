package com.bytedance.xbridge.cn.gen;

import X.C18II;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_enOrDecryptPoiContent {
    public static IDLXBridgeMethod create() {
        return new C18II() { // from class: X.18IS
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C18IJ params = (C18IJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    C18II c18ii = new C18II() { // from class: X.18IR
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(C18IJ params2, CompletionBlock<C18IG> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            C18IG c18ig = (C18IG) XBridgeKTXKt.createXModel(C18IG.class);
                            c18ig.setResult(C18S1.LIZIZ(params2.getSrcStr(), params2.getEncrypt()));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, c18ig, null, 2, null);
                        }
                    };
                    c18ii.setProviderFactory(getContextProviderFactory());
                    c18ii.handle(params, callback, type);
                } else {
                    C18IG c18ig = (C18IG) XBridgeKTXKt.createXModel(C18IG.class);
                    c18ig.setResult(C18S2.LIZIZ(params.getSrcStr(), params.getEncrypt()));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, c18ig, null, 2, null);
                }
            }
        };
    }
}
