package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124290fFo;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_localLife_getSmartFactor {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124290fFo() { // from class: X.0fFr
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object obj;
                InterfaceC1124300fFp params = (InterfaceC1124300fFp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String key = params.getKey();
                Map<String, Object> mapLIZIZ = VirgoServiceImpl.LJIIIIZZ().LIZIZ(key, VirgoStrategyType.Smart);
                if (mapLIZIZ != null) {
                    obj = mapLIZIZ.get(key);
                } else {
                    obj = null;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1124310fFq.class);
                ((InterfaceC1124310fFq) xBaseModelCreateXModel).setValue(obj);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
