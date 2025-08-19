package com.ss.android.ugc.aweme.search.common.result;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchResultListModule extends ECSearchBaseModule {
    public final ECSearchResultFragment b;
    public ECSearchResultListPresenter c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECSearchResultListModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECSearchResultListPresenter eCSearchResultListPresenter = this.c;
        if (eCSearchResultListPresenter == null) {
            ECSearchResultListPresenter eCSearchResultListPresenter2 = new ECSearchResultListPresenter(this.b);
            this.c = eCSearchResultListPresenter2;
            return eCSearchResultListPresenter2;
        }
        return eCSearchResultListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchResultListModule(View rootView, ECSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.a = rootView;
    }
}
