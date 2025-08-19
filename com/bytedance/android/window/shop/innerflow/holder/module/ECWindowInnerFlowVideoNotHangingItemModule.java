package com.bytedance.android.window.shop.innerflow.holder.module;

import X.C611380Nrh;
import X.C611600Ns3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowBarrageElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowRecommendTextElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowVideoElementModule;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowVideoNotHangingItemModule extends ECWindowInnerFlowVideoItemModule {
    public final C611600Ns3 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowInnerFlowVideoNotHangingItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<ECShopInnerElementModule> subModules() {
        C611380Nrh c611380Nrh = new C611380Nrh();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g4__res_0x7f0a31e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g4x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECShopInnerElementModule[]{new ECShopInnerFlowVideoElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.c.c, c611380Nrh), new ECShopInnerFlowBarrageElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c611380Nrh), new ECShopInnerFlowRecommendTextElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowVideoNotHangingItemModule(View root, C611380Nrh playProxy) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(playProxy, "playProxy");
        C611600Ns3 c611600Ns3 = new C611600Ns3();
        playProxy.a = c611600Ns3;
        this.c = c611600Ns3;
    }
}
