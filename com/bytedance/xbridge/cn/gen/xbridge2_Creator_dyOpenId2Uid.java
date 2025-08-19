package com.bytedance.xbridge.cn.gen;

import X.AbstractC528140Kgj;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.DyOpenId2UidMethod$handle$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class xbridge2_Creator_dyOpenId2Uid {
    public static IDLXBridgeMethod create() {
        return new AbstractC528140Kgj() { // from class: X.0Kgi
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC528150Kgk params = (InterfaceC528150Kgk) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DyOpenId2UidMethod$handle$1(params.getClientKey(), params.getOpenIds(), callback, null), 2, null);
            }
        };
    }
}
