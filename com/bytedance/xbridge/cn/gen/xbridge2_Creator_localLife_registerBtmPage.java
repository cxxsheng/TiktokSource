package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493310or0;
import android.view.View;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_registerBtmPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493310or0() { // from class: X.0oqy
            /* JADX WARN: Type inference failed for: r1v7, types: [X.0oqz, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                View viewObtainView;
                Boolean boolValueOf;
                InterfaceC1493320or1 params = (InterfaceC1493320or1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1493310or0() { // from class: X.0oqz
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1493320or1 params2, CompletionBlock<InterfaceC1493330or2> callback2, XBridgePlatformType type2) {
                            View viewLIZ;
                            Boolean boolValueOf2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                            if (contextProviderFactory != null) {
                                viewLIZ = HostServiceUtilsKt.LJIIL().LIZ(contextProviderFactory);
                            } else {
                                viewLIZ = null;
                            }
                            String btmAb = params2.getBtmAB();
                            String sourceBtmToken = params2.getSourceBtmToken();
                            Map<String, Object> bcm = params2.getBcm();
                            if (viewLIZ != null) {
                                Intrinsics.checkNotNullParameter(btmAb, "btmAb");
                                boolValueOf2 = Boolean.valueOf(C1015650cQa.LJIIIIZZ(btmAb, sourceBtmToken, viewLIZ, bcm));
                            } else {
                                boolValueOf2 = null;
                            }
                            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1493330or2.class), null, 2, null);
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, null, null, 6, null);
                            }
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null) {
                    viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
                } else {
                    viewObtainView = null;
                }
                String btmAb = params.getBtmAB();
                String sourceBtmToken = params.getSourceBtmToken();
                Map<String, Object> bcm = params.getBcm();
                if (viewObtainView != null) {
                    Intrinsics.checkNotNullParameter(btmAb, "btmAb");
                    boolValueOf = Boolean.valueOf(C1008860cFd.LJIILJJIL(btmAb, sourceBtmToken, viewObtainView, bcm));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1493330or2.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
