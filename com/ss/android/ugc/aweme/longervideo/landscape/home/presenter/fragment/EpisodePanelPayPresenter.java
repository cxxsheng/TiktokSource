package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C1697760uAl;
import X.C869203Lb;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS85S0400000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EpisodePanelPayPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;

    public final LandscapeActivityVM LLLIILIL() {
        return (LandscapeActivityVM) this.u.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodePanelPayPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 417));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            DuxButton duxButton = (DuxButton) getQuery().find(R.id.clx).viewNullable();
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id._2vb_res_0x7f0abb68).viewNullable();
            if (C1697760uAl.LIZIZ.LJIILIIL(aweme)) {
                if (duxButton != null) {
                    ViewExtensionsKt.makeGone(duxButton);
                }
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                    return;
                }
                return;
            }
            LLJZ().D.observe(getQContext().lifecycleOwner(), new C869203Lb(new ALambdaS85S0400000_4(duxTextView, duxButton, aweme, this, 4)));
        }
    }
}
