package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoAppObservePlugin extends AbsDitoLifeCyclePlugin implements Consumer<Boolean> {
    public Disposable d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_app_observe_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        this.d = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Boolean bool) {
        LJ().g.LJJJLL().setValue(bool);
    }
}
