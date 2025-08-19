package com.bytedance.xbridge.cn.gen;

import X.AbstractC1203870hKA;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_aiSidebarSelectHistory {
    public static IDLXBridgeMethod create() {
        return new AbstractC1203870hKA() { // from class: X.0hK9
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1203990hKM params = (InterfaceC1203990hKM) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    C1203740hJx c1203740hJxLIZ = C893550Yuk.LIZ(fragmentActivity);
                    if (c1203740hJxLIZ == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "pageSwitchVM is null", null, 4, null);
                        return;
                    }
                    PageSwitchAction action = PageSwitchAction.BACK;
                    Intrinsics.checkNotNullParameter(action, "action");
                    c1203740hJxLIZ.c.setValue(new C1203850hK8(action, null, null, true, 6));
                    c1203740hJxLIZ.al1(PageSwitchAction.OPEN, AiPageStateV2.CONVERSATION, new C1203820hK5(params.getConversationId(), params.getSearchId(), null, false, false, 28));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1204230hKk.class)), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            }
        };
    }
}
