package com.ss.android.ugc.aweme.poidetail.comment.plugin;

import X.C864203Jd;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes26.dex */
public final class PoiBusinessUgcOrderHandlerPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C864203Jd(new ALambdaS921S0100000_37(this, 438)));
    }
}
