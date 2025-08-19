package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class bullet_Creator_topViewIsShowing {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0dgz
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
                this.a = "topViewIsShowing";
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
            @Override // X.AbstractC1506330pC0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r4, X.InterfaceC537170KvI r5) throws org.json.JSONException {
                /*
                    r3 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    kotlin.Lazy<com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM> r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM.LJFF
                    com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM r0 = X.C03HC.LIZ()
                    X.0tYA<X.18Vl> r0 = r0.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    X.18Vl r0 = (X.C21337418Vl) r0
                    if (r0 == 0) goto L2d
                    boolean r0 = r0.LIZ
                    r1 = 1
                    if (r0 != r1) goto L2d
                L24:
                    java.lang.String r0 = "status"
                    r2.put(r0, r1)
                    r5.onRawSuccess(r2)
                    return
                L2d:
                    r1 = 0
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1064260dgz.handle(org.json.JSONObject, X.0KvI):void");
            }
        };
    }
}
