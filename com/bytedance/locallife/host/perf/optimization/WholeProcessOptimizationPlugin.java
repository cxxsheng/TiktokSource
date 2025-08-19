package com.bytedance.locallife.host.perf.optimization;

import X.C1906380zbF;
import X.C867803Kn;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.common.optimization.PageEnum;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WholeProcessOptimizationPlugin extends AbsDitoLifeCyclePlugin {
    public final PageEnum d;

    public WholeProcessOptimizationPlugin(PageEnum pageEnum) {
        Intrinsics.checkNotNullParameter(pageEnum, "pageEnum");
        this.d = pageEnum;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJLIIIJJI().observeForever(new C867803Kn(new ALambdaS915S0100000_31(this, 107)));
    }
}
