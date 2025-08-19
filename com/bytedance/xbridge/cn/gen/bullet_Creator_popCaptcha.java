package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_popCaptcha {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0VcG
            public static final Set<Integer> b = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1104, 1105});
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
                this.a = "popCaptcha";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Integer numValueOf = Integer.valueOf(params.optInt("type"));
                if (b.contains(Integer.valueOf(numValueOf.intValue()))) {
                    int iIntValue = numValueOf.intValue();
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        return;
                    }
                    SecApiImpl.LIZ().popCaptcha(currentActivity, iIntValue, new C825810WKy() { // from class: X.0VcH
                        @Override // X.C825810WKy
                        public final void onResult(boolean z, int i) {
                            if (z) {
                                iReturn.onSuccess(0);
                            } else {
                                iReturn.onFailed(i, "failed");
                            }
                        }
                    });
                    return;
                }
                iReturn.onFailed(1, "Invalid error code");
            }
        };
    }
}
