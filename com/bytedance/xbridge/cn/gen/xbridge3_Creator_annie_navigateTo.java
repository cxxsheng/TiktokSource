package com.bytedance.xbridge.cn.gen;

import X.C0K7J;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_annie_navigateTo {
    public static IDLXBridgeMethod create() {
        return new C0K7J() { // from class: X.0Kwn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentTransaction fragmentTransactionBeginTransaction;
                FragmentManager supportFragmentManager;
                C0K7K params = (C0K7K) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Intrinsics.checkNotNull(ownerActivity, "null cannot be cast to non-null type com.bytedance.annie.pro.ui.AnnieProActivity");
                Fragment fragmentFindFragmentById = ((FragmentActivity) ownerActivity).getSupportFragmentManager().findFragmentById(R.id.ayo);
                if (!(fragmentFindFragmentById instanceof C540130L0e)) {
                    fragmentFindFragmentById = null;
                }
                String url = params.getUrl();
                if (url != null && fragmentFindFragmentById != null) {
                    FragmentActivity activity = fragmentFindFragmentById.getActivity();
                    if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                        fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        if (fragmentTransactionBeginTransaction != null) {
                            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010038, R.anim.__res_0x7f010037, R.anim.__res_0x7f010039, R.anim.__res_0x7f010036);
                            fragmentTransactionBeginTransaction.hide(fragmentFindFragmentById);
                        }
                    } else {
                        fragmentTransactionBeginTransaction = null;
                    }
                    C540130L0e c540130L0e = new C540130L0e();
                    Bundle bundle = new Bundle();
                    bundle.putString("relative_path", url);
                    c540130L0e.setArguments(bundle);
                    if (fragmentTransactionBeginTransaction != null) {
                        fragmentTransactionBeginTransaction.add(R.id.ayo, c540130L0e);
                        fragmentTransactionBeginTransaction.addToBackStack(null);
                        fragmentTransactionBeginTransaction.commit();
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0K7L.class), null, 2, null);
            }
        };
    }
}
