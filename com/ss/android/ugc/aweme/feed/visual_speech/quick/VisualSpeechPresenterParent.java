package com.ss.android.ugc.aweme.feed.visual_speech.quick;

import X.C1025120cfr;
import X.C1344180kyT;
import X.C19VF;
import X.C19VI;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class VisualSpeechPresenterParent extends QAsyncPresenter {
    public C19VI g;
    public Fragment h;
    public C19VF i;
    public FeedItemFragmentVM j;

    public void LJJIJIIJIL(C19VI panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }

    public void LJJIJIL(C19VI panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }

    public void LJJIJL(C19VI panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        C19VI c19vi = this.g;
        if (c19vi != null) {
            getQuery().LJJ(new ALambdaS569S0200000_44(this, c19vi, 49));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        if (!(qModel instanceof C19VI)) {
            return null;
        }
        return qModel;
    }

    public final <V extends View> V LJJIJ(int i) {
        return (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        C19VI c19vi;
        Fragment fragment = null;
        if (qModel instanceof C19VI) {
            c19vi = (C19VI) qModel;
        } else {
            c19vi = null;
        }
        this.g = c19vi;
        if (c19vi != null) {
            fragment = c19vi.a;
        }
        this.h = fragment;
        if (c19vi != null) {
            this.i = C1344180kyT.LIZ(c19vi.a);
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = c19vi.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            this.j = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            LJJIJIL(c19vi);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        C19VI c19vi;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof C19VI) && (c19vi = (C19VI) qModel) != null) {
            LJJIJIIJIL(c19vi);
        }
    }
}
