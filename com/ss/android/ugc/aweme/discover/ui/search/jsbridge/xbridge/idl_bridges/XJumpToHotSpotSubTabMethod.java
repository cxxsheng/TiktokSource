package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC528540KhN;
import X.C884030YfO;
import X.InterfaceC528550KhO;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XJumpToHotSpotSubTabMethod extends AbstractC528540KhN {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 69));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 70));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC528550KhO params = (InterfaceC528550KhO) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C884030YfO c884030YfO = (C884030YfO) this.d.getValue();
        if (c884030YfO != null) {
            c884030YfO.al1(params.getTabName());
        }
    }
}
