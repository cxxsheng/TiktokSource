package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124260fFl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.KeyboardOperationType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_hideKeyboard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124260fFl() { // from class: X.0gfj
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                EventBusWrapper.post(new C1162970gGC(KeyboardOperationType.HIDE));
            }
        };
    }
}
