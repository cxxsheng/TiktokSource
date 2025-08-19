package com.bytedance.xbridge.cn.gen;

import X.AbstractC1192190h1K;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_updateRawData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1192190h1K() { // from class: X.0h1J
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                InterfaceC1192200h1L params = (InterfaceC1192200h1L) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Number position = params.getPosition();
                int iIntValue2 = 0;
                if (position != null) {
                    iIntValue = position.intValue();
                } else {
                    iIntValue = 0;
                }
                Map<String, Object> storage_data = params.getStorage_data();
                if (storage_data == null) {
                    storage_data = new LinkedHashMap<>();
                }
                Number type2 = params.getType();
                if (type2 != null) {
                    iIntValue2 = type2.intValue();
                }
                EventBusWrapper.post(new C890230YpO(iIntValue, iIntValue2, C600602Ft.LIZIZ(storage_data)));
                callback.onRawSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1192210h1M.class));
            }
        };
    }
}
