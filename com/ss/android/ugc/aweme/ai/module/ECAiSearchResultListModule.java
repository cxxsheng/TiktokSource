package com.ss.android.ugc.aweme.ai.module;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECAiSearchResultListModule extends ECSearchBaseModule {
    public final ECAiSearchResultFragment b;
    public ECAiSearchResultListPresenter c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECAiSearchResultListModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter = this.c;
        if (eCAiSearchResultListPresenter == null) {
            ECAiSearchResultListPresenter eCAiSearchResultListPresenter2 = new ECAiSearchResultListPresenter(this.b);
            this.c = eCAiSearchResultListPresenter2;
            return eCAiSearchResultListPresenter2;
        }
        return eCAiSearchResultListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAiSearchResultListModule(View rootView, ECAiSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.a = rootView;
    }
}
