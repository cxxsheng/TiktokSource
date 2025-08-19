package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C09CR;
import X.C2299608sx;
import X.C2300508t6;
import X.C2330508xw;
import Y.AObjectS144S0100000_4;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import kotlin.jvm.internal.ALambdaS22S0500000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePiPPresenter extends QPresenter {
    public final Fragment a;
    public boolean b;
    public final AObjectS144S0100000_4 c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(getQContext().getUiManager(), C2299608sx.class);
        if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
            mutableLiveData.removeObserver(this.c);
        }
    }

    public LandscapePiPPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new AObjectS144S0100000_4(this, 122);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            OIPiPService oIPiPServiceLJFF = OPiPService.LJFF();
            IPadPIPService iPadPIPServiceLIZIZ = PadPIPServiceImpl.LIZIZ();
            this.b = iPadPIPServiceLIZIZ.LIZ();
            MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
            if (morePanelCommonItemView != null) {
                DuxSwitch switchTail = morePanelCommonItemView.getSwitchTail();
                if (switchTail != null) {
                    switchTail.setCheckedWithoutFeedback(this.b);
                }
                final ALambdaS22S0500000_4 aLambdaS22S0500000_4 = new ALambdaS22S0500000_4(this, oIPiPServiceLJFF, landscapeFeedItem, iPadPIPServiceLIZIZ, morePanelCommonItemView, 2);
                morePanelCommonItemView.H1(this.b, new CompoundButton.OnCheckedChangeListener() { // from class: X.08zS
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        aLambdaS22S0500000_4.invoke(Boolean.valueOf(z));
                    }
                });
            }
            C2299608sx c2299608sx = (C2299608sx) C09CR.LIZ(getQContext().getUiManager(), C2299608sx.class);
            if (c2299608sx != null && (mutableLiveData = c2299608sx.a) != null) {
                mutableLiveData.observe(this.a, this.c);
            }
            C2330508xw c2330508xw = (C2330508xw) getQContext().vmOfActivity(C2330508xw.class);
            c2330508xw.f1304J.observe(getQContext().lifecycleOwner(), new C2300508t6(new ALambdaS888S0100000_4(this, 464)));
            c2330508xw.i.observe(getQContext().lifecycleOwner(), new C2300508t6(new ALambdaS477S0200000_4(this, PadPIPServiceImpl.LIZIZ(), 70)), true);
        }
    }
}
