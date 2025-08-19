package com.ss.android.ugc.aweme.poi.common.optimization.plugin;

import X.C1906430zbK;
import X.C870503Lo;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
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

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LIZ().LJJLIIIJILLIZJL().observeForever(new C870503Lo(new ALambdaS915S0100000_31(this, 191)));
    }
}
