package com.bytedance.xbridge.cn.gen;

import X.AbstractC1020020cXd;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge2_Creator_studio_prop_queryFavorite {
    public static IDLXBridgeMethod create() {
        return new AbstractC1020020cXd() { // from class: X.0cZl
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1020030cXe params = (InterfaceC1020030cXe) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                IStickerModule iStickerModule = (IStickerModule) contextProviderFactory.provideInstance(C0RHL.class);
                if (iStickerModule == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "StickerCoreApiComponent not found", null, 4, null);
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str : params.getPropIds()) {
                    linkedHashMap.put(str, Boolean.valueOf(iStickerModule.B().LJJIJIIJIL().LJIJ().LJIILIIL(str)));
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1020010cXc.class);
                ((InterfaceC1020010cXc) xBaseModelCreateXModel).setResult(linkedHashMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
