package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class bullet_Creator_startFlashDynamicTimer {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0YXS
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
                this.a = "startFlashDynamicTimer";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragment;
                C0YXU c0yxu;
                C1673830tYA<Pair<Boolean, Long>> c1673830tYA;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                long jOptLong = params.optLong("interval_duration");
                IContextProvider provider = getContextProviderFactory().getProvider(Fragment.class);
                if (provider != null && (fragment = (Fragment) provider.provideInstance()) != null) {
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                    if (viewModelProviderLIZ != null && (c0yxu = (C0YXU) viewModelProviderLIZ.get(C0YXU.class)) != null && (c1673830tYA = c0yxu.a) != null) {
                        c1673830tYA.setValue(new Pair<>(Boolean.TRUE, Long.valueOf(jOptLong)));
                    }
                    iReturn.onSuccess(Boolean.TRUE);
                }
            }
        };
    }
}
