package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class bullet_Creator_showAdCard {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.18TV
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
                this.a = "showAdCard";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragment;
                C195J c195j;
                C1673830tYA<C1556320qUd> c1673830tYA;
                C1673830tYA<C1355280lGN> c1673830tYA2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IContextProvider provider = getContextProviderFactory().getProvider(Fragment.class);
                if (provider != null && (fragment = (Fragment) provider.provideInstance()) != null) {
                    boolean zOptBoolean = params.optBoolean("visible");
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                    if (viewModelProviderLIZ != null) {
                        c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
                    } else {
                        c195j = null;
                    }
                    if (zOptBoolean) {
                        if (c195j != null && (c1673830tYA2 = c195j.b) != null) {
                            c1673830tYA2.setValue(new C1355280lGN(0, "passive_show"));
                            return;
                        }
                        return;
                    }
                    if (c195j == null || (c1673830tYA = c195j.c) == null) {
                        return;
                    }
                    c1673830tYA.setValue(null);
                }
            }
        };
    }
}
