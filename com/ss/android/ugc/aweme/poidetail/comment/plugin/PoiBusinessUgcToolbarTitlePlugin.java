package com.ss.android.ugc.aweme.poidetail.comment.plugin;

import X.C864303Je;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class PoiBusinessUgcToolbarTitlePlugin extends PoiDetailBizContainerPlugin {
    @Override // com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJII().observeForever(new C864303Je(new ALambdaS921S0100000_37(this, 440)));
    }
}
