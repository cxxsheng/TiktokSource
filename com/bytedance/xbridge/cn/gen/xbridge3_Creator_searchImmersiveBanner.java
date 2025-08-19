package com.bytedance.xbridge.cn.gen;

import X.AbstractC890920YqV;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge3_Creator_searchImmersiveBanner {
    public static IDLXBridgeMethod create() {
        return new AbstractC890920YqV() { // from class: X.0YQE
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                C0YYN c0yyn;
                SearchAdImmersiveDelegate searchAdImmersiveDelegate;
                int iIntValue;
                Integer num;
                C0YQG params = (C0YQG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) ownerActivity;
                } else {
                    fragmentActivity = null;
                }
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
                if (searchImmersiveHelperLIZ != null && (c0yyn = searchImmersiveHelperLIZ.f10360m) != null && (searchAdImmersiveDelegate = (SearchAdImmersiveDelegate) c0yyn.LIZ()) != null) {
                    Number index = params.getIndex();
                    if ((index instanceof Integer) && (num = (Integer) index) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    float fFloatValue = params.getOffset().floatValue();
                    C876170YIq c876170YIq = searchAdImmersiveDelegate.LIZLLL;
                    if (c876170YIq != null) {
                        c876170YIq.LIZ(fFloatValue, iIntValue);
                    }
                }
            }
        };
    }
}
