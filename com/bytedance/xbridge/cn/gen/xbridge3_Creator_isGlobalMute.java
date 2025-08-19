package com.bytedance.xbridge.cn.gen;

import X.AbstractC519050KHc;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_isGlobalMute {
    public static final xbridge3_Creator_isGlobalMute INSTANCE = new xbridge3_Creator_isGlobalMute();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC519050KHc() { // from class: X.0KHg
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                boolean zLIZLLL = MuteModeService.LIZIZ.LIZLLL();
                InterfaceC519060KHd interfaceC519060KHd = (InterfaceC519060KHd) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC519060KHd.class);
                interfaceC519060KHd.setMute(Boolean.valueOf(zLIZLLL));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC519060KHd, null, 2, null);
            }
        };
    }
}
