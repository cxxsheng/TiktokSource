package com.bytedance.xbridge.cn.gen;

import X.C16LK;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class xbridge2_Creator_notifyImHalfInputOverlayState {
    public static final xbridge2_Creator_notifyImHalfInputOverlayState INSTANCE = new xbridge2_Creator_notifyImHalfInputOverlayState();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C16LK() { // from class: X.16LJ
            public long d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C16LL params = (C16LL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                this.d = System.currentTimeMillis();
                boolean z = true;
                if (params.isOpen().intValue() != 1) {
                    z = false;
                }
                EventBusWrapper.post(new C960640azr(z));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C16LM.class);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "事件已触达");
            }
        };
    }
}
