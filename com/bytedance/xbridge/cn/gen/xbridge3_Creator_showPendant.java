package com.bytedance.xbridge.cn.gen;

import X.AbstractC517590KBm;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_showPendant {
    public static IDLXBridgeMethod create() {
        return new AbstractC517590KBm() { // from class: X.0KBp
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                SearchAdPopHelper searchAdPopHelper;
                InterfaceC517600KBn params = (InterfaceC517600KBn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null && (searchAdPopHelper = (SearchAdPopHelper) ViewModelProviders.of(fragmentActivity).get(SearchAdPopHelper.class)) != null) {
                    boolean status = params.getStatus();
                    searchAdPopHelper.c = true;
                    searchAdPopHelper.Zk1(status);
                    searchAdPopHelper.e = !status;
                }
            }
        };
    }
}
