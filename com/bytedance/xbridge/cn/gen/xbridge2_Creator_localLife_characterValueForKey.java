package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125080fH5;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_characterValueForKey {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125080fH5() { // from class: X.0fH4
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object objLIZJ;
                InterfaceC1125100fH7 params = (InterfaceC1125100fH7) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> characterKeys = params.getCharacterKeys();
                if (characterKeys.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "characterKeys is empty", null, 4, null);
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
                for (Map.Entry<String, Object> entry : characterKeys.entrySet()) {
                    if (iVirgoServiceLJIIIIZZ != null && (objLIZJ = iVirgoServiceLJIIIIZZ.LIZJ(entry.getKey(), entry.getValue(), null)) != null) {
                        linkedHashMap.put(entry.getKey(), objLIZJ);
                    }
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1125090fH6.class);
                ((InterfaceC1125090fH6) xBaseModelCreateXModel).setCharacterValues(linkedHashMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
