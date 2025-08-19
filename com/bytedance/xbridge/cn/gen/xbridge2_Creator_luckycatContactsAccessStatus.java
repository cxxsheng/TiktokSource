package com.bytedance.xbridge.cn.gen;

import X.AbstractC538610Kxc;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_luckycatContactsAccessStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC538610Kxc() { // from class: X.0Kxf
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                new C1117440f4l().LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), new JSONObject(), new ALambdaS999S0100000_12(callback, (CompletionBlock<InterfaceC538600Kxb>) 6));
            }
        };
    }
}
