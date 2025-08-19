package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_validateVerifyCode {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0VS9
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
                this.a = "validateVerifyCode";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                final Context context = getContext();
                if (context != null) {
                    String string = JSONObjectProtectorUtils.getString(params, "code");
                    final boolean zOptBoolean = params.optBoolean("ignoreErrorToast", false);
                    BDAccountDelegate.createBDAccountApi(context).LJJJ(string, 26, new AbstractC794490UzM() { // from class: X.0VIy
                        @Override // X.AbstractC795540V2n
                        public final void LJFF(BaseApiResponse baseApiResponse) {
                            iReturn.onSuccess(null);
                        }

                        @Override // X.AbstractC795540V2n
                        public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                            if (!zOptBoolean) {
                                DmtToast.makeNegativeToast(context, C793570Uxs.LIZ(baseApiResponse)).show();
                            }
                            iReturn.onFailed(0, null);
                        }
                    });
                    return;
                }
                iReturn.onFailed(0, "context is null");
            }
        };
    }
}
