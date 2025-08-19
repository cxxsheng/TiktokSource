package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_feed_double_click {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qo5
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
                this.a = "feed_double_click";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragmentLIZLLL;
                C1673830tYA<MotionEvent> c1673830tYA;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null && params.has("x") && params.has("y")) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, LiveAdUtilsKt.LIZJ(fragmentLIZLLL.getContext(), (float) params.optDouble("x")), LiveAdUtilsKt.LIZJ(fragmentLIZLLL.getContext(), (float) params.optDouble("y")), 0);
                    AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
                    if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.j) != null) {
                        c1673830tYA.postValue(motionEventObtain);
                    }
                    iReturn.onSuccess(null);
                    return;
                }
                iReturn.onFailed(0, "loki context data is null");
            }
        };
    }
}
