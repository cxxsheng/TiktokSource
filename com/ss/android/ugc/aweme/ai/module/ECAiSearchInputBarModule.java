package com.ss.android.ugc.aweme.ai.module;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchInputBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECAiSearchInputBarModule extends ECSearchBaseModule {
    public final ECAiSearchResultFragment b;
    public ECAiSearchInputBarPresenter c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECAiSearchInputBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter = this.c;
        if (eCAiSearchInputBarPresenter == null) {
            ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter2 = new ECAiSearchInputBarPresenter(this.b);
            this.c = eCAiSearchInputBarPresenter2;
            return eCAiSearchInputBarPresenter2;
        }
        return eCAiSearchInputBarPresenter;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAiSearchInputBarModule(View rootView, ECAiSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.a = rootView;
    }
}
