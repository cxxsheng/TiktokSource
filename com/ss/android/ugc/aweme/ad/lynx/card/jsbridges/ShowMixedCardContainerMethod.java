package com.ss.android.ugc.aweme.ad.lynx.card.jsbridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ShowMixedCardContainerMethod extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "showMixedCardContainer";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowMixedCardContainerMethod(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r9, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn r10) {
        /*
            r8 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r3 = 0
            r4 = 1
            java.lang.String r0 = "not_send_log"
            boolean r0 = r9.optBoolean(r0, r3)     // Catch: java.lang.Throwable -> L1c
            r5 = r0 ^ 1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1a
            goto L30
        L1a:
            r7 = move-exception
            goto L1e
        L1c:
            r7 = move-exception
            r5 = 1
        L1e:
            java.lang.String r6 = "c.s.a.u.aw.ad.ly.car.jsb26.sho124"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
        L30:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r8.getContextProviderFactory()
            java.lang.Class<androidx.fragment.app.Fragment> r0 = androidx.fragment.app.Fragment.class
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
            r2 = 0
            if (r0 == 0) goto L66
            java.lang.Object r1 = r0.provideInstance()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
        L43:
            r0 = 1
            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r1, r2, r0)
            if (r1 == 0) goto L68
            java.lang.Class<X.0qvO> r0 = X.C1572910qvO.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0qvO r0 = (X.C1572910qvO) r0
            if (r0 == 0) goto L68
            X.0tYA<X.0qvS> r3 = r0.o
            X.0qvS r2 = new X.0qvS
            kotlin.jvm.internal.ALambdaS915S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 121(0x79, float:1.7E-43)
            r1.<init>(r10, r0)
            r2.<init>(r4, r1, r5)
            r3.setValue(r2)
            return
        L66:
            r1 = r2
            goto L43
        L68:
            java.lang.String r0 = "no fragment"
            r10.onFailed(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.lynx.card.jsbridges.ShowMixedCardContainerMethod.handle(org.json.JSONObject, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod$IReturn):void");
    }
}
