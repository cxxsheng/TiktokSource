package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C850500XHx;
import Y.AObjectS158S0100000_20;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.view.PanelVacantView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RootLoadingPresenter extends QFragmentPresenter {
    public DoubleColorBallAnimationView a;
    public PanelVacantView b;
    public final Lazy c;
    public final AObjectS158S0100000_20 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootLoadingPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 530));
        this.d = new AObjectS158S0100000_20(this, 67);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (hasBind()) {
            return;
        }
        this.a = (DoubleColorBallAnimationView) getQuery().find(R.id.loading_view).viewNullable();
        PanelVacantView panelVacantView = (PanelVacantView) getQuery().find(R.id._01__res_0x7f0aafeb).viewNullable();
        if (panelVacantView != null) {
            panelVacantView.setRefreshClickListener(new ALambdaS851S0100000_20(this, 529));
        } else {
            panelVacantView = null;
        }
        this.b = panelVacantView;
        if ((qModel instanceof EpisodePanelEnterParams) && ((EpisodePanelEnterParams) qModel).e && panelVacantView != null) {
            panelVacantView.LIZ();
        }
        ((C850500XHx) this.c.getValue()).d.observe(getQContext().lifecycleOwner(), this.d);
    }
}
