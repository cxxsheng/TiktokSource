package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1189010gwC;
import X.C1188890gw0;
import X.InterfaceC1189030gwE;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class XSearchExpandCardWithLoadmoreMethod extends AbstractC1189010gwC {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 215));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1189030gwE params = (InterfaceC1189030gwE) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String tabType = params.getTabType();
        Map<String, Object> nextPage = params.getNextPage();
        String structIdentifier = params.getStructIdentifier();
        Number hasMore = params.getHasMore();
        Intrinsics.checkNotNull(hasMore, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) hasMore).intValue();
        if (tabType == null || tabType.length() == 0 || structIdentifier == null || structIdentifier.length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, null, null, 6, null);
        }
        HashMap map = new HashMap();
        if (nextPage != null) {
            for (Map.Entry<String, Object> entry : nextPage.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        EventBusWrapper.post(new C1188890gw0(tabType, structIdentifier, map, iIntValue, callback));
    }
}
