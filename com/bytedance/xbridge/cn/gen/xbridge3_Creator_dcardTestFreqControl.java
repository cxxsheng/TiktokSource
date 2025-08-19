package com.bytedance.xbridge.cn.gen;

import X.AbstractC1011920cKZ;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.keva.Keva;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardFreqControlManager;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge3_Creator_dcardTestFreqControl {
    public static IDLXBridgeMethod create() {
        return new AbstractC1011920cKZ() { // from class: X.0cKY
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                PoiDcardControlStruct poiDcardControlStruct;
                String str;
                InterfaceC1011930cKa params = (InterfaceC1011930cKa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object service = bridgeContext.getService(Aweme.class);
                if (service == null) {
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                    if (contextProviderFactory != null) {
                        service = contextProviderFactory.provideInstance(Aweme.class);
                    } else {
                        service = null;
                    }
                }
                Aweme aweme = (Aweme) service;
                if (aweme != null && aweme.poiDcardStruct != null) {
                    PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
                    if (poiDcardStruct != null && (poiDcardControlStruct = poiDcardStruct.controlStruct) != null && (str = poiDcardControlStruct.pageId) != null && str.length() != 0) {
                        String aid = aweme.getAid();
                        if (aid != null) {
                            HashMap<String, List<String>> map = C1011540cJx.LIZJ;
                            List<String> poiIds = params.getPoiIds();
                            if (poiIds == null) {
                                poiIds = CollectionsKt__CollectionsKt.emptyList();
                            }
                            map.put(aid, poiIds);
                        }
                        Keva keva = DCardFreqControlManager.LIZ;
                        C1011900cKX c1011900cKX = new C1011900cKX();
                        c1011900cKX.LIZ = params.getScene();
                        List<String> poiIds2 = params.getPoiIds();
                        if (poiIds2 == null) {
                            poiIds2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Intrinsics.checkNotNullParameter(poiIds2, "<set-?>");
                        c1011900cKX.LIZIZ = poiIds2;
                        C1011710cKE c1011710cKELIZ = DCardFreqControlManager.LIZ(str, c1011900cKX, true, CollectionsKt__CollectionsKt.emptyList());
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1011940cKb.class);
                        InterfaceC1011940cKb interfaceC1011940cKb = (InterfaceC1011940cKb) xBaseModelCreateXModel;
                        interfaceC1011940cKb.setShouldBeControlled(Boolean.valueOf(c1011710cKELIZ.LIZ));
                        String str2 = c1011710cKELIZ.LIZIZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        interfaceC1011940cKb.setReason(str2);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Invalid page id of the aweme.", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "No related aweme or no poi dcard struct found.", null, 4, null);
            }
        };
    }
}
