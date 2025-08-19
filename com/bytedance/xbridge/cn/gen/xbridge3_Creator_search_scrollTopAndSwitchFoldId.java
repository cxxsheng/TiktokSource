package com.bytedance.xbridge.cn.gen;

import X.AbstractC1218470hhi;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_scrollTopAndSwitchFoldId {
    public static IDLXBridgeMethod create() {
        return new AbstractC1218470hhi() { // from class: X.0hhk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                boolean zBooleanValue2;
                InterfaceC1218480hhj params = (InterfaceC1218480hhj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!C0KOO.LIZ()) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && ownerActivity != null) {
                        String fromFoldId = params.getFromFoldId();
                        String toFoldId = params.getToFoldId();
                        String searchId = params.getSearchId();
                        Boolean scrollToTop = params.getScrollToTop();
                        if (scrollToTop != null) {
                            zBooleanValue = scrollToTop.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        Boolean animation = params.getAnimation();
                        if (animation != null) {
                            zBooleanValue2 = animation.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (!TextUtils.isEmpty(fromFoldId) && !TextUtils.isEmpty(toFoldId) && !TextUtils.isEmpty(searchId)) {
                            EventBusWrapper.post(new C897700Z3l(fromFoldId, toFoldId, searchId, zBooleanValue, zBooleanValue2));
                            return;
                        } else {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "params invalid", null, 4, null);
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                }
            }
        };
    }
}
