package com.bytedance.xbridge.cn.gen;

import X.AbstractC1499070p0I;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.ui.idl.XConfigureStatusBarMethod;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class xbridge2_Creator_x_configureStatusBar {
    public static final xbridge2_Creator_x_configureStatusBar INSTANCE = new xbridge2_Creator_x_configureStatusBar();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1499070p0I() { // from class: X.0p0N
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1499100p0L params = (InterfaceC1499100p0L) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                new XConfigureStatusBarMethod().LIZJ(params, callback, type);
            }
        };
    }
}
