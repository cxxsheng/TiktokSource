package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497510oxm;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_openAdCloudGamePage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497510oxm() { // from class: X.0p1N
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1497520oxn params = (InterfaceC1497520oxn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (Intrinsics.areEqual(params.getOpenWay(), "slide_to_profile")) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ(fragmentActivity).Hl1(new TabRouteConfig("js_bridge", "click_button", "OpenAdCloudGamePageMethod_handle", 0), "page_profile", false);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497530oxo.class), null, 2, null);
                        return;
                    }
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "open way not supported", null, 4, null);
            }
        };
    }
}
