package com.ss.android.ugc.aweme.topic.container.card.impl;

import X.C0Y11;
import X.C870490Xye;
import X.C871010XzU;
import X.C895310Yxa;
import X.InterfaceC872300Y3t;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TopicStaggerVideoCardImpl extends AbsTopicVideoCardImpl {
    public final InterfaceC872300Y3t g;
    public final C0Y11 h;
    public final C870490Xye i;
    public final Lazy j;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return (View) this.j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02bb  */
    @Override // X.AbstractC882730YdI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJIZ(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.container.card.impl.TopicStaggerVideoCardImpl.LJJLIIIJJIZ(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicStaggerVideoCardImpl(CachalotContext cachalotContext, ViewGroup parent) throws Throwable {
        C871010XzU c871010XzU;
        super(cachalotContext, parent);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objLJFF = cachalotContext.LJFF("IContainerStatusProvider");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.callback.IContainerStatusProvider");
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) objLJFF;
        this.g = interfaceC872300Y3t;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJJ();
            c871010XzU = C871010XzU.a;
        } else {
            c871010XzU = null;
        }
        c871010XzU = c871010XzU instanceof C0Y11 ? c871010XzU : null;
        this.h = c871010XzU;
        Object objLJFF2 = cachalotContext.LJFF("ScrollStateManager");
        Intrinsics.checkNotNull(objLJFF2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewScrollStateManager");
        int i = C870490Xye.v;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30c0, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.i = new C870490Xye(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, (a0) objLJFF2, c871010XzU, cachalotContext);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1042));
    }
}
