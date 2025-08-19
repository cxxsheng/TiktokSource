package com.ss.android.ugc.aweme.search.common.result.ribbon;

import X.C1196170h7k;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchResultRibbonModule extends ECSearchBaseModule {
    public final View b;
    public final Fragment c;
    public C1196170h7k d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECSearchResultRibbonModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1196170h7k c1196170h7k = this.d;
        if (c1196170h7k == null) {
            C1196170h7k c1196170h7k2 = new C1196170h7k(this.c);
            this.d = c1196170h7k2;
            return c1196170h7k2;
        }
        return c1196170h7k;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.gtj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.bjj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.c6q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return CollectionsKt__CollectionsKt.mutableListOf(new ECSearchResultFeedbackModule(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new ECSearchResultBackTopModule(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new ECSearchShoppingCartModule(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3));
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchResultRibbonModule(ECSearchResultFragment fragment, View container) {
        super(0);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = container;
        this.c = fragment;
        this.a = container;
        ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
        if (iLegouGoldBoosterBizService != null) {
            iLegouGoldBoosterBizService.onPendentShow(fragment.getActivity(), new ALambdaS888S0100000_4(this, 672));
        }
    }
}
