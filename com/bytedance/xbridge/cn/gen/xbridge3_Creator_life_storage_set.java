package com.bytedance.xbridge.cn.gen;

import X.AbstractC1503810p7w;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_life_storage_set {
    public static IDLXBridgeMethod create() {
        return new AbstractC1503810p7w() { // from class: X.0p80
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1503860p81 params = (InterfaceC1503860p81) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC1503810p7w() { // from class: X.0p7z
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1503860p81 params2, CompletionBlock<InterfaceC1503820p7x> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String key = params2.getKey();
                            String domain = params2.getDomain();
                            if (domain == null) {
                                domain = "";
                            }
                            Object value = params2.getValue();
                            if (domain.length() == 0) {
                                C1508910pGA.LJ(value, key, "");
                            } else {
                                C1508910pGA.LJ(value, key, domain);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1503820p7x.class), null, 2, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String key = params.getKey();
                String domain = params.getDomain();
                if (domain == null) {
                    domain = "";
                }
                Object value = params.getValue();
                ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
                if (iLifeDataBoardServiceLJIIJ != null) {
                    if (domain.length() == 0) {
                        iLifeDataBoardServiceLJIIJ.LJI(value, key, "");
                    } else {
                        iLifeDataBoardServiceLJIIJ.LJI(value, key, domain);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1503820p7x.class), null, 2, null);
            }
        };
    }
}
