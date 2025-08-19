package com.bytedance.xbridge.cn.gen;

import X.C0KCW;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchXScreenLandPageDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ad_isSearchADLandingPageInFoldedState {
    public static IDLXBridgeMethod create() {
        return new C0KCW() { // from class: X.0KCY
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("SearchXScreenLandPageDialogFragment");
                    if (fragmentFindFragmentByTag == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fragment is null", null, 4, null);
                        return;
                    }
                    if (fragmentFindFragmentByTag instanceof SearchXScreenLandPageDialogFragment) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KCX.class);
                        C0KCX c0kcx = (C0KCX) xBaseModelCreateXModel;
                        c0kcx.setCode(1);
                        c0kcx.setInFoldedState(Boolean.TRUE);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "fragment is not SearchXScreenLandPageDialogFragment", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity can not convert to FragmentActivity", null, 4, null);
            }
        };
    }
}
