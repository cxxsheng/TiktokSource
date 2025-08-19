package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_dislike_and_delete_video {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qnh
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
                this.a = "dislike_and_delete_video";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                boolean z;
                Aweme awemeLIZIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                String strOptString = params.optString("item_id");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (c1569040qp9 != null) {
                        awemeLIZIZ = c1569040qp9.LIZIZ();
                    } else {
                        awemeLIZIZ = null;
                    }
                    EventBusWrapper.post(new DeleteAwemeEvent(awemeLIZIZ, "homepage_hot"));
                    iReturn.onSuccess(null);
                    return;
                }
                if (strOptString.length() > 0) {
                    Aweme aweme = new Aweme();
                    aweme.setAid(strOptString);
                    EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_hot"));
                    iReturn.onSuccess(null);
                }
            }
        };
    }
}
