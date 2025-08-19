package com.bytedance.xbridge.cn.gen;

import X.AbstractC1179410ggi;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_showMaskedRecomWords {
    public static IDLXBridgeMethod create() {
        return new AbstractC1179410ggi() { // from class: X.0ggh
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                String groupId;
                InterfaceC1179420ggj params = (InterfaceC1179420ggj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getMaskedClickRecom().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "maskedClickRecom isEmpty ", null, 4, null);
                }
                if (params.getPreSearchId().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "preSearchId isEmpty", null, 4, null);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(params.getMaskedClickRecom());
                if (SearchMaskMobParams.LJFF(params.getMaskType())) {
                    String preSearchId = params.getPreSearchId();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("masked_click_recom", linkedHashSet);
                    SearchMaskMobParams.LJIIIZ(preSearchId, linkedHashMap, false);
                    SearchMaskMobParams.LJII(params.getPreSearchId(), params.getImprExtra());
                } else {
                    if (bridgeContext instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) bridgeContext;
                    } else {
                        fragmentActivity = null;
                    }
                    SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
                    if (searchEnterParam != null) {
                        groupId = searchEnterParam.getGroupId();
                    } else {
                        groupId = null;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("masked_click_recom", linkedHashSet);
                    SearchMaskMobParams.LJIIIIZZ(groupId, linkedHashMap2, false);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1179430ggk.class)), null, 2, null);
            }
        };
    }
}
