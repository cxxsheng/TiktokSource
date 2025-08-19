package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C09CR;
import X.C10793043w;
import X.C2291508re;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeBgPlayPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public boolean c;
    public final AObjectS144S0100000_4 d;
    public final List<PlaybackMode> e;
    public C10793043w f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
        if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
            mutableLiveData.removeObserver(this.d);
        }
    }

    public LandscapeBgPlayPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = new AObjectS144S0100000_4(this, BuildConfig.VERSION_CODE);
        this.e = new ArrayList();
    }

    public final void T(boolean z) {
        int i;
        View viewViewNullable = getQuery().find(R.id.byd).viewNullable();
        if (viewViewNullable != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewViewNullable.setVisibility(i);
        }
        if (!z) {
            BgPlaybackModeHelper.LIZLLL();
            int iIndexOf = ((ArrayList) this.e).indexOf(BgPlaybackModeHelper.LIZIZ());
            C10793043w c10793043w = this.f;
            if (c10793043w != null) {
                c10793043w.setSelectIndex(iIndexOf);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            IKeepBgPlayService iKeepBgPlayServiceLJFF = KeepBgPlayServiceImpl.LJFF();
            this.c = iKeepBgPlayServiceLJFF.LIZJ();
            MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().find(R.id.bw5).viewNullable();
            if (morePanelCommonItemView != null) {
                DuxSwitch switchTail = morePanelCommonItemView.getSwitchTail();
                if (switchTail != null) {
                    switchTail.setCheckedWithoutFeedback(this.c);
                }
                final ALambdaS227S0300000_4 aLambdaS227S0300000_4 = new ALambdaS227S0300000_4(this, morePanelCommonItemView, iKeepBgPlayServiceLJFF, 27);
                morePanelCommonItemView.H1(this.c, new CompoundButton.OnCheckedChangeListener() { // from class: X.099o
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        aLambdaS227S0300000_4.invoke(Boolean.valueOf(z));
                    }
                });
            }
            ((ArrayList) this.e).clear();
            CollectionsKt__MutableCollectionsKt.addAll(this.e, PlaybackMode.values());
            int iIndexOf = ((ArrayList) this.e).indexOf(BgPlaybackModeHelper.LIZIZ());
            MorePanelCommonItemView morePanelCommonItemView2 = (MorePanelCommonItemView) getQuery().find(R.id.byd).viewNullable();
            if (morePanelCommonItemView2 != null) {
                FrameLayout customTailContainer = morePanelCommonItemView2.getCustomTailContainer();
                if (customTailContainer != null) {
                    ViewGroup.LayoutParams layoutParams = customTailContainer.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customTailContainer, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                morePanelCommonItemView2.D1(new ALambdaS110S0101000_4(this, iIndexOf, 2));
                T(iKeepBgPlayServiceLJFF.LIZJ());
            }
            C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
            if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
                mutableLiveData.observe(this.a, this.d);
            }
        }
    }
}
