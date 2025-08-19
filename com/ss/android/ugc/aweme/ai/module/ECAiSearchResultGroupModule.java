package com.ss.android.ugc.aweme.ai.module;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECAiSearchResultGroupModule extends ECSearchBaseModule {
    public final View b;
    public final ECAiSearchResultFragment c;
    public ECAiSearchTopBarModule d;
    public ECAiSearchResultListModule e;
    public ECAiSearchInputBarModule f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECAiSearchResultGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        ECAiSearchTopBarModule eCAiSearchTopBarModule = this.d;
        if (eCAiSearchTopBarModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.v4m);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            eCAiSearchTopBarModule = new ECAiSearchTopBarModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.c);
            this.d = eCAiSearchTopBarModule;
        }
        arrayList.add(eCAiSearchTopBarModule);
        ECAiSearchResultListModule eCAiSearchResultListModule = this.e;
        if (eCAiSearchResultListModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.acf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            eCAiSearchResultListModule = new ECAiSearchResultListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.c);
            this.e = eCAiSearchResultListModule;
        }
        arrayList.add(eCAiSearchResultListModule);
        ECAiSearchInputBarModule eCAiSearchInputBarModule = this.f;
        if (eCAiSearchInputBarModule == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._c_res_0x7f0a0654);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            eCAiSearchInputBarModule = new ECAiSearchInputBarModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.c);
            this.f = eCAiSearchInputBarModule;
        }
        arrayList.add(eCAiSearchInputBarModule);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAiSearchResultGroupModule(View container, ECAiSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = container;
        this.c = fragment;
        this.a = container;
    }
}
