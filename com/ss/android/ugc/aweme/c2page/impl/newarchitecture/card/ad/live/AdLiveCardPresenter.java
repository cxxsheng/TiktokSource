package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.live;

import X.C1BB8;
import X.C2205291BCq;
import X.C847370X5w;
import X.InterfaceC2205301BCr;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AdLiveCardPresenter extends C1BB8 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(BuildConfig.VERSION_CODE));

    @Override // X.AbstractC2204171B8i
    public final void onViewAttached() {
        super.onViewAttached();
        ((InterfaceC2205301BCr) this.a.getValue()).LIZ(new C2205291BCq(getRootView(), getAweme()));
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewDetached() {
        super.onViewDetached();
        ((InterfaceC2205301BCr) this.a.getValue()).LIZJ(new C2205291BCq(getRootView(), getAweme()));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        ((InterfaceC2205301BCr) this.a.getValue()).LIZIZ(new C2205291BCq(getRootView(), aweme), new ACListenerS40S0100000_2(this, 1519));
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 180);
        View rootView = getRootView();
        if (rootView != null) {
            C847370X5w.LIZIZ(aweme, rootView, true, aLambdaS877S0100000_46, new ACListenerS40S0100000_2(this, 1520));
        }
    }
}
