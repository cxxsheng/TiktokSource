package com.bytedance.xbridge.cn.gen;

import X.C1504600p9D;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.poi.bridge.method.SelectCityMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class bullet_Creator_openCityPanel {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new C1504600p9D(contextProviderFactory) { // from class: X.0olR
            @Override // X.C1504600p9D, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("openCityPanel", new SelectCityMethod(), contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }
        };
    }
}
