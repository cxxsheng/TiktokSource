package com.ss.android.ugc.aweme.poidetail.comment.plugin;

import X.C870803Lr;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes26.dex */
public final class PoiBusinessUgcSameUserRequestErrorHandlerPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C870803Lr(new ALambdaS921S0100000_37(this, 439)));
    }
}
