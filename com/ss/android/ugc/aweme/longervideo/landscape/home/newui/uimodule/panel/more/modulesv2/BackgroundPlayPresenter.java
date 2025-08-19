package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C09CR;
import X.C2291508re;
import Y.AObjectS144S0100000_4;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BackgroundPlayPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public boolean c;
    public final AObjectS144S0100000_4 d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
        if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
            mutableLiveData.removeObserver(this.d);
        }
    }

    public BackgroundPlayPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = new AObjectS144S0100000_4(this, 120);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
            if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
                mutableLiveData.observe(this.a, this.d);
            }
            IKeepBgPlayService iKeepBgPlayServiceLJFF = KeepBgPlayServiceImpl.LJFF();
            this.c = iKeepBgPlayServiceLJFF.LIZJ();
            MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
            if (morePanelCommonItemView != null) {
                final ALambdaS227S0300000_4 aLambdaS227S0300000_4 = new ALambdaS227S0300000_4(this, morePanelCommonItemView, iKeepBgPlayServiceLJFF, 26);
                morePanelCommonItemView.H1(this.c, new CompoundButton.OnCheckedChangeListener() { // from class: X.099g
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        aLambdaS227S0300000_4.invoke(Boolean.valueOf(z));
                    }
                });
            }
        }
    }
}
