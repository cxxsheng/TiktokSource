package com.bytedance.xbridge.cn.gen;

import X.AbstractC517101t8;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_search_preloadWidgetDesktopRequest {
    public static IDLXBridgeMethod create() {
        return new AbstractC517101t8() { // from class: X.01uB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) ownerActivity;
                } else {
                    fragmentActivity = null;
                }
                SearchWidgetOperator.LIZ(fragmentActivity);
            }
        };
    }
}
