package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492670opy;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge2_Creator_getBatchUserInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492670opy() { // from class: X.0y6c
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1492680opz params = (InterfaceC1492680opz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                IMGrowthAsyncExtKt.LIZLLL(new ALambdaS310S0300000_36(params, (InterfaceC1492680opz) callback, (CompletionBlock<InterfaceC1492660opx>) this, (C1848950y6c) 20));
            }
        };
    }
}
