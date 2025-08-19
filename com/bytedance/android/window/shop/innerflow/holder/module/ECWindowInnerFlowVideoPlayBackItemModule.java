package com.bytedance.android.window.shop.innerflow.holder.module;

import X.C611380Nrh;
import X.C611600Ns3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowBarrageElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowHotCommentElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowProductElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowRecommendTextElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowTagListElementModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECShopInnerFlowVideoElementModule;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowVideoPlayBackItemModule extends ECWindowInnerFlowVideoItemModule {
    public final C611600Ns3 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowInnerFlowVideoPlayBackItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<ECShopInnerElementModule> subModules() {
        C611380Nrh c611380Nrh = new C611380Nrh();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g4__res_0x7f0a31e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g41);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g4x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g4__res_0x7f0a31e3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECShopInnerElementModule[]{new ECShopInnerFlowVideoElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.c.c, c611380Nrh), new ECShopInnerFlowProductElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new ECShopInnerFlowHotCommentElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.c.d), new ECShopInnerFlowBarrageElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c611380Nrh), new ECShopInnerFlowRecommendTextElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5), new ECShopInnerFlowTagListElementModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowVideoPlayBackItemModule(View root, C611380Nrh proxy) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        C611600Ns3 c611600Ns3 = new C611600Ns3();
        proxy.a = c611600Ns3;
        this.c = c611600Ns3;
    }
}
