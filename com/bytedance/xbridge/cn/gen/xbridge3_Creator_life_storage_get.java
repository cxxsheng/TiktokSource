package com.bytedance.xbridge.cn.gen;

import X.AbstractC1509040pGN;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_life_storage_get {
    public static IDLXBridgeMethod create() {
        return new AbstractC1509040pGN() { // from class: X.0pGM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1509050pGO params = (InterfaceC1509050pGO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC1509040pGN() { // from class: X.0pGL
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1509050pGO params2, CompletionBlock<InterfaceC1509060pGP> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String key = params2.getKey();
                            String domain = params2.getDomain();
                            if (domain == null) {
                                domain = "";
                            }
                            InterfaceC1509060pGP interfaceC1509060pGP = (InterfaceC1509060pGP) XBridgeKTXKt.createXModel(InterfaceC1509060pGP.class);
                            Intrinsics.checkNotNullParameter(key, "key");
                            interfaceC1509060pGP.setValue(C1508910pGA.LIZ.LIZ(key, domain));
                            interfaceC1509060pGP.setExist(Boolean.valueOf(C1508910pGA.LIZJ(key, domain)));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1509060pGP, null, 2, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String key = params.getKey();
                String domain = params.getDomain();
                if (domain == null) {
                    domain = "";
                }
                InterfaceC1509060pGP interfaceC1509060pGP = (InterfaceC1509060pGP) XBridgeKTXKt.createXModel(InterfaceC1509060pGP.class);
                ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
                if (iLifeDataBoardServiceLJIIJ != null) {
                    interfaceC1509060pGP.setValue(iLifeDataBoardServiceLJIIJ.LJIIIZ(key, domain));
                    interfaceC1509060pGP.setExist(Boolean.valueOf(iLifeDataBoardServiceLJIIJ.LJIIIIZZ(key, domain)));
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1509060pGP, null, 2, null);
            }
        };
    }
}
