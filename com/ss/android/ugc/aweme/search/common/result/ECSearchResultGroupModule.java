package com.ss.android.ugc.aweme.search.common.result;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import com.ss.android.ugc.aweme.search.common.result.ribbon.ECSearchResultRibbonModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ECSearchResultGroupModule extends ECSearchBaseModule {
    public final View b;
    public final ECSearchResultFragment c;
    public ECSearchResultListModule d;
    public ECSearchResultRibbonModule e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public final ECSearchResultListModule LJIJJLI() {
        ECSearchResultListModule eCSearchResultListModule = this.d;
        if (eCSearchResultListModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.xfj);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ECSearchResultListModule eCSearchResultListModule2 = new ECSearchResultListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.c);
            this.d = eCSearchResultListModule2;
            return eCSearchResultListModule2;
        }
        return eCSearchResultListModule;
    }

    public final ECSearchResultRibbonModule LJIL() {
        ECSearchResultRibbonModule eCSearchResultRibbonModule = this.e;
        if (eCSearchResultRibbonModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.xfo);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ECSearchResultRibbonModule eCSearchResultRibbonModule2 = new ECSearchResultRibbonModule(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            this.e = eCSearchResultRibbonModule2;
            return eCSearchResultRibbonModule2;
        }
        return eCSearchResultRibbonModule;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public List<QUIModule> subModules() {
        ECSearchResultRibbonModule eCSearchResultRibbonModuleLJIL;
        ECSearchResultListModule eCSearchResultListModuleLJIJJLI = LJIJJLI();
        if (eCSearchResultListModuleLJIJJLI == null || (eCSearchResultRibbonModuleLJIL = LJIL()) == null) {
            return null;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(eCSearchResultListModuleLJIJJLI, eCSearchResultRibbonModuleLJIL);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchResultGroupModule(View container, ECSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = container;
        this.c = fragment;
        this.a = container;
    }
}
