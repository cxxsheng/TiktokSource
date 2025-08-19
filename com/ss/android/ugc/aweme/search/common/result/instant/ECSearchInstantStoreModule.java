package com.ss.android.ugc.aweme.search.common.result.instant;

import X.C1182900gmL;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchInstantStoreModule extends ECSearchBaseModule {
    public final Fragment b;
    public C1182900gmL c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECSearchInstantStoreModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1182900gmL c1182900gmL = this.c;
        if (c1182900gmL == null) {
            C1182900gmL c1182900gmL2 = new C1182900gmL(this.b);
            this.c = c1182900gmL2;
            Intrinsics.checkNotNull(c1182900gmL2);
            return c1182900gmL2;
        }
        Intrinsics.checkNotNull(c1182900gmL);
        return c1182900gmL;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchInstantStoreModule(ECSearchResultFragment fragment, View rootView) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.a = rootView;
    }
}
