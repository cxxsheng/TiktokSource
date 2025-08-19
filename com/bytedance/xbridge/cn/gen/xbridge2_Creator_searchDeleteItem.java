package com.bytedance.xbridge.cn.gen;

import X.AbstractC890750YqE;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperiment;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge2_Creator_searchDeleteItem {
    public static IDLXBridgeMethod create() {
        return new AbstractC890750YqE() { // from class: X.0YqD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iHashCode;
                DynamicDocument dynamicDocument;
                C893390YuU c893390YuU;
                Fragment fragment;
                InterfaceC890760YqF params = (InterfaceC890760YqF) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                DynamicCardContext dynamicCardContext = (DynamicCardContext) C524630Kb4.LIZ(getContextProviderFactory(), DynamicCardContext.class);
                String searchType = params.getSearchType();
                if (Intrinsics.areEqual(searchType, "general")) {
                    iHashCode = C0YQR.LIZ;
                } else if (Intrinsics.areEqual(searchType, "discuss") && dynamicCardContext != null && (dynamicDocument = dynamicCardContext.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null) {
                    iHashCode = fragment.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (SearchAdCCrRefineExperiment.LIZ() && Intrinsics.areEqual(params.getSearchType(), "general")) {
                    SearchAdCCRServiceImpl.LIZ().handleAdCcrFromButton(params.getSearchResultId(), params.getDeleteItemLogData());
                }
                EventBusWrapper.post(new C887990Ylm(iHashCode, params.getSearchResultId(), params.getDeleteItemLogData(), false, null, 0 == true ? 1 : 0, "jsb", 56));
            }
        };
    }
}
