package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.IPendant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class bullet_Creator_changeAdShoppingPendantVisibility {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0fQx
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
                this.a = "changeAdShoppingPendantVisibility";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeAdShoppingPendantVisibility: ");
                sb.append(params);
                C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
                if (!params.has("visible")) {
                    iReturn.onFailed(-1, "params error");
                    return;
                }
                IPendant iPendant = C1131050fQi.LIZ().g;
                if (iPendant == null) {
                    iReturn.onFailed(-1, "pendant has not been initialized");
                    return;
                }
                boolean zOptBoolean = params.optBoolean("visible");
                boolean zOptBoolean2 = params.optBoolean("allowCount");
                if (zOptBoolean) {
                    iPendant.showPendant(false, true);
                } else {
                    iPendant.hidePendant(false, true);
                    if (!zOptBoolean2) {
                        iPendant.stopPendantCount();
                    }
                }
                iReturn.onSuccess(null);
            }
        };
    }
}
