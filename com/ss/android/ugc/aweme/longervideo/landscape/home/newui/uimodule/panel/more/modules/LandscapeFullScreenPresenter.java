package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C094F;
import X.C09C4;
import X.C1172604bZ;
import X.C2264931DeC;
import X.C2330508xw;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeFullScreenPresenter extends QPresenter {
    public LandscapeFeedItem a;
    public boolean b;

    public final void T() {
        ICastService companion = ICastService.LIZ.getInstance();
        LandscapeFeedItem landscapeFeedItem = this.a;
        String aid = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (companion.LJIIL(aid)) {
            getQuery().gone();
        } else {
            getQuery().visible();
        }
    }

    public LandscapeFullScreenPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        C2264931DeC c2264931DeCLJII;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.a = (LandscapeFeedItem) qModel;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
        AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) view;
        C2330508xw c2330508xw = (C2330508xw) getQContext().vmOfActivity(C2330508xw.class);
        getQuery().clickListener(new ACListenerS18S0200000_4(this, c2330508xw, 228));
        c2330508xw.H.observe(getQContext().lifecycleOwner(), new C1172604bZ(new ALambdaS477S0200000_4(this, abstractC2228708hW, 65)));
        C09C4 value = c2330508xw.H.getValue();
        if (value != null) {
            z = value.LIZ;
        } else {
            z = false;
        }
        this.b = z;
        abstractC2228708hW.LIZ(z);
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c2264931DeCLJII = viewModel.LJII()) != null) {
            c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C1172604bZ(new ALambdaS888S0100000_4(this, 457)));
        }
        T();
    }
}
