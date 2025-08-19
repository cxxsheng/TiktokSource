package com.bytedance.xbridge.cn.gen;

import X.AbstractC1204700hLV;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_aiSidebarDeleteSingleHistory {
    public static IDLXBridgeMethod create() {
        return new AbstractC1204700hLV() { // from class: X.0hLU
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1204710hLW params = (InterfaceC1204710hLW) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!C0KOO.LIZ()) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        C1203740hJx c1203740hJxLIZ = C893550Yuk.LIZ(fragmentActivity);
                        if (c1203740hJxLIZ == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "pageSwitchVM is null", null, 4, null);
                            return;
                        }
                        String conversationId = params.getConversationId();
                        String searchId = params.getSearchId();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        Intrinsics.checkNotNullParameter(searchId, "searchId");
                        c1203740hJxLIZ.e.setValue(new C1203440hJT(conversationId, searchId));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1204720hLX.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                }
            }
        };
    }
}
