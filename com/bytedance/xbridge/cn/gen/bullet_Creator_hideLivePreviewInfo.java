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
public class bullet_Creator_hideLivePreviewInfo {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qoa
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
                this.a = "hideLivePreviewInfo";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragmentLIZLLL;
                C1568730qoe c1568730qoe;
                InterfaceC21510018zv interfaceC21510018zvLJ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                if (c1569040qp9 != null) {
                    fragmentLIZLLL = c1569040qp9.LIZLLL();
                } else {
                    fragmentLIZLLL = null;
                }
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
                if (viewModelProviderLIZ != null && (c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class)) != null) {
                    if (c1569040qp9 != null && (interfaceC21510018zvLJ = c1569040qp9.LJ()) != null) {
                        c1568730qoe.b.setValue(new C1568720qod(false, interfaceC21510018zvLJ.LJIIIZ().getComponentId()));
                        return;
                    }
                    return;
                }
                iReturn.onFailed(-1, "vm is null");
            }
        };
    }
}
