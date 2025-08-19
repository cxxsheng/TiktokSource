package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_sendVerifyCode {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0VS8
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "sendVerifyCode";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                final Context context = getContext();
                if (context != null) {
                    if (TextUtils.isEmpty(C800460VLl.LIZ().getCurUser().getBindPhone())) {
                        DmtToast.makeNegativeToast(context, R.string.__res_0x7f1138b2).show();
                        iReturn.onFailed(0, null);
                        return;
                    } else {
                        BDAccountDelegate.createBDAccountApi(context).LIZLLL(new C802110VRu() { // from class: X.0VRx
                            @Override // X.C802110VRu, X.AbstractC794050Uye
                            /* renamed from: LJII */
                            public final void LJFF(C0V19<C0VFW> c0v19) {
                                super.LJFF(c0v19);
                                iReturn.onSuccess(null);
                            }

                            @Override // X.C802110VRu, X.AbstractC794050Uye
                            /* renamed from: LJI */
                            public final void LIZLLL(C0V19<C0VFW> c0v19, int i) {
                                super.LIZLLL(c0v19, i);
                                DmtToast.makeNegativeToast(context, C793570Uxs.LIZ(c0v19)).show();
                                iReturn.onFailed(0, null);
                            }
                        });
                        return;
                    }
                }
                iReturn.onFailed(0, "context is null");
            }
        };
    }
}
