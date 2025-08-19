package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.IPendant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class bullet_Creator_stopAdShoppingPendantCount {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0fQh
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
                this.a = "stopAdShoppingPendantCount";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
                int iLIZIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopAdShoppingPendantCount: ");
                sb.append(params);
                C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
                IPendant iPendant = C1131050fQi.LIZ().g;
                if (iPendant != null) {
                    iPendant.stopPendantCount();
                }
                JSONObject jSONObject = new JSONObject();
                C1131030fQg value = C1131050fQi.LIZ().h.getValue();
                int iLIZLLL = 0;
                if (value != null) {
                    iLIZIZ = value.LIZIZ();
                } else {
                    iLIZIZ = 0;
                }
                jSONObject.put("amount", iLIZIZ);
                C1131030fQg value2 = C1131050fQi.LIZ().h.getValue();
                if (value2 != null) {
                    iLIZLLL = value2.LIZLLL();
                }
                jSONObject.put("experience", iLIZLLL);
                jSONObject.put("left_seconds", C1131050fQi.LIZ().f);
                iReturn.onSuccess(jSONObject);
            }
        };
    }
}
