package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.window;

import X.AbstractC1007050cCi;
import X.C1000590c2I;
import X.C1007040cCh;
import X.C507070Jnq;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LiveDataNearbyGuide<T> extends AbstractC1007050cCi<LiveData<T>> {
    public final LiveData<T> a;
    public final C1007040cCh b;
    public final C1000590c2I<T> c;

    @Override // X.InterfaceC1007060cCj
    public final Object LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1007060cCj
    public final C1007040cCh getProps() {
        return this.b;
    }

    @Override // X.InterfaceC1007060cCj
    public final void hide() {
        this.c.LIZJ.invoke();
    }

    @Override // X.InterfaceC1007060cCj
    public final void LLJJJ(Function0<Unit> onShow, Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        this.c.LIZIZ.invoke();
        this.a.observe(this.c.LIZ, new C507070Jnq(new ALambdaS496S0200000_23(this, onHide, (Function0<Unit>) 13)));
        onShow.invoke();
    }

    public LiveDataNearbyGuide(MutableLiveData impl, C1007040cCh props, C1000590c2I config) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = impl;
        this.b = props;
        this.c = config;
    }
}
