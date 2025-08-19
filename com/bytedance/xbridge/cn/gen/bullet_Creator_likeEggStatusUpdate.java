package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_likeEggStatusUpdate {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qp6
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "likeEggStatusUpdate";
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragmentLIZLLL;
                C1569020qp7 c1569020qp7;
                C1673830tYA<Boolean> c1673830tYA;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null) {
                    boolean zOptBoolean = params.optBoolean("show", false);
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
                    if (viewModelProviderLIZ != null && (c1569020qp7 = (C1569020qp7) viewModelProviderLIZ.get(C1569020qp7.class)) != null && (c1673830tYA = c1569020qp7.b) != null) {
                        c1673830tYA.setValue(Boolean.valueOf(zOptBoolean));
                    }
                    iReturn.onSuccess(null);
                    return;
                }
                iReturn.onFailed(0, "loki context data is null");
            }
        };
    }
}
