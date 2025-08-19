package com.bytedance.locallife.host.poi.plugin.pdp.delivery;

import X.C867903Ko;
import com.bytedance.locallife.biz.plugin.AbsBizDitoPlugin;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* loaded from: classes38.dex */
public final class GoodsDetailPrefetchDataPlugin extends AbsBizDitoPlugin {
    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJIJIIJI().observeForever(new C867903Ko(new ALambdaS926S0100000_42(this, 120)));
    }
}
