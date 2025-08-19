package com.ss.android.ugc.aweme.trade.goods.biz.delivery.plugin;

import X.C03ME;
import com.ss.android.ugc.aweme.poidetail.container.plugin.AbsBizDitoPlugin;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* loaded from: classes38.dex */
public final class GoodsDetailPrefetchDataPlugin extends AbsBizDitoPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C03ME(new ALambdaS926S0100000_42(this, BuildConfig.VERSION_CODE)));
    }
}
