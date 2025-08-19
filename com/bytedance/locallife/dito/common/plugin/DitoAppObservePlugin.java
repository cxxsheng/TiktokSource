package com.bytedance.locallife.dito.common.plugin;

import X.C1906380zbF;
import X.C1912680zlP;
import X.C1913410zma;
import X.InterfaceC1912690zlQ;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoAppObservePlugin extends AbsDitoLifeCyclePlugin implements Consumer<Boolean> {
    public Disposable d;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "dito_app_observe_plugin";
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        Observable<Boolean> observableLIZ;
        super.LJII();
        Dito dito = Dito.LIZ;
        Intrinsics.checkNotNullParameter(dito, "<this>");
        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(dito);
        Disposable disposableSubscribe = null;
        if (interfaceC1912690zlQLIZLLL != null) {
            interfaceC1912690zlQLIZLLL.LJ();
            C1913410zma c1913410zma = C1913410zma.LIZ;
            if (c1913410zma != null && (observableLIZ = c1913410zma.LIZ()) != null) {
                disposableSubscribe = observableLIZ.subscribe(this);
            }
        }
        this.d = disposableSubscribe;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Boolean bool) {
        LJI().g.LJJJLZIJ().setValue(bool);
    }
}
