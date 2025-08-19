package com.bytedance.xbridge.cn.gen;

import X.AbstractC20322614Xd;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessFooterPlugin;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public class xbridge3_Creator_unRegisterPoiFooterCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC20322614Xd() { // from class: X.14Xh
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                PoiBusinessFooterPlugin poiBusinessFooterPlugin;
                int iIntValue;
                InterfaceC20322814Xf params = (InterfaceC20322814Xf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC20322614Xd() { // from class: X.14Xg
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC20322814Xf params2, CompletionBlock<Object> callback2) {
                            InterfaceC1906970zcC interfaceC1906970zcC;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String pluginKey = params2.getSessionID();
                            String cardKey = params2.getCardKey();
                            if ((!StringsKt__StringsKt.isBlank(pluginKey)) && (!StringsKt__StringsKt.isBlank(cardKey))) {
                                Intrinsics.checkNotNullParameter(cardKey, "cardKey");
                                Intrinsics.checkNotNullParameter(pluginKey, "pluginKey");
                                WeakReference<InterfaceC1906970zcC> weakReference = C1906960zcB.LIZ.get(pluginKey);
                                if (weakReference != null && (interfaceC1906970zcC = weakReference.get()) != null) {
                                    interfaceC1906970zcC.LIZ(cardKey);
                                    return;
                                }
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "param is blank", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String pluginKey = params.getSessionID();
                String cardKey = params.getCardKey();
                if ((!StringsKt__StringsKt.isBlank(pluginKey)) && (!StringsKt__StringsKt.isBlank(cardKey))) {
                    Intrinsics.checkNotNullParameter(cardKey, "cardKey");
                    Intrinsics.checkNotNullParameter(pluginKey, "pluginKey");
                    WeakReference<PoiBusinessFooterPlugin> weakReference = C1906980zcD.LIZ.get(pluginKey);
                    if (weakReference == null || (poiBusinessFooterPlugin = weakReference.get()) == null) {
                        return;
                    }
                    Iterator<C786020Ulh> it = poiBusinessFooterPlugin.d.iterator();
                    Integer numValueOf = null;
                    int i = 0;
                    while (it.hasNext()) {
                        C786020Ulh next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual(next.LIZ, cardKey)) {
                            numValueOf = Integer.valueOf(i);
                        }
                        i = i2;
                    }
                    if (numValueOf == null || poiBusinessFooterPlugin.d.size() <= (iIntValue = numValueOf.intValue())) {
                        return;
                    }
                    poiBusinessFooterPlugin.d.remove(iIntValue);
                    poiBusinessFooterPlugin.LJIIZILJ();
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "param is blank", null, 4, null);
            }
        };
    }
}
