package com.ss.android.ugc.aweme.ai.module;

import X.C1182880gmJ;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECAiSearchTopBarModule extends ECSearchBaseModule {
    public final ECAiSearchResultFragment b;
    public C1182880gmJ c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECAiSearchTopBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1182880gmJ c1182880gmJ = this.c;
        if (c1182880gmJ == null) {
            C1182880gmJ c1182880gmJ2 = new C1182880gmJ(this.b);
            this.c = c1182880gmJ2;
            return c1182880gmJ2;
        }
        return c1182880gmJ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAiSearchTopBarModule(View rootView, ECAiSearchResultFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.a = rootView;
    }
}
