package com.bytedance.xbridge.cn.gen;

import X.AbstractC20323314Xk;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessFooterPlugin;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public class xbridge3_Creator_getPoiFooterShowingCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC20323314Xk() { // from class: X.14Xj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                PoiBusinessFooterPlugin poiBusinessFooterPlugin;
                InterfaceC20323414Xl params = (InterfaceC20323414Xl) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC20323314Xk() { // from class: X.14Xi
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC20323414Xl params2, CompletionBlock<InterfaceC20323514Xm> callback2) {
                            String strLIZLLL;
                            InterfaceC1906970zcC interfaceC1906970zcC;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String pluginKey = params2.getSessionID();
                            if (!StringsKt__StringsKt.isBlank(pluginKey)) {
                                Intrinsics.checkNotNullParameter(pluginKey, "pluginKey");
                                WeakReference<InterfaceC1906970zcC> weakReference = C1906960zcB.LIZ.get(pluginKey);
                                if (weakReference == null || (interfaceC1906970zcC = weakReference.get()) == null || (strLIZLLL = interfaceC1906970zcC.LIZLLL()) == null) {
                                    strLIZLLL = "";
                                }
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20323514Xm.class);
                                ((InterfaceC20323514Xm) xBaseModelCreateXModel).setCardKey(strLIZLLL);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "param is blank", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String pluginKey = params.getSessionID();
                if (!StringsKt__StringsKt.isBlank(pluginKey)) {
                    Intrinsics.checkNotNullParameter(pluginKey, "pluginKey");
                    WeakReference<PoiBusinessFooterPlugin> weakReference = C1906980zcD.LIZ.get(pluginKey);
                    if (weakReference == null || (poiBusinessFooterPlugin = weakReference.get()) == null || (str = poiBusinessFooterPlugin.e) == null) {
                        str = "";
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20323514Xm.class);
                    ((InterfaceC20323514Xm) xBaseModelCreateXModel).setCardKey(str);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "param is blank", null, 4, null);
            }
        };
    }
}
