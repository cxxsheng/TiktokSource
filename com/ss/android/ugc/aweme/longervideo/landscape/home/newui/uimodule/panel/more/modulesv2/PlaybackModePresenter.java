package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.AbstractC23686099t;
import X.C03GN;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PlaybackModePresenter extends AbstractC23686099t {
    public final Fragment b;
    public final List<PlaybackMode> c;

    public final LandscapeActivityVM U() {
        LandscapeFeedActivity landscapeFeedActivity;
        ViewModelProvider.Factory factory = null;
        if (this.b.getActivity() == null) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = this.b.requireActivity();
        FragmentActivity activity = this.b.getActivity();
        if ((activity instanceof LandscapeFeedActivity) && (landscapeFeedActivity = (LandscapeFeedActivity) activity) != null) {
            factory = landscapeFeedActivity.getFactory();
        }
        return (LandscapeActivityVM) ViewModelProviders.of(fragmentActivityRequireActivity, factory).get(LandscapeActivityVM.class);
    }

    public PlaybackModePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.c = new ArrayList();
    }

    @Override // X.AbstractC23686099t
    public final void T(LandscapeFeedItem model) {
        PlaybackMode value;
        QArchLiveData<PlaybackMode> qArchLiveData;
        QArchLiveData<PlaybackMode> qArchLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        ((ArrayList) this.c).clear();
        PlaybackMode[] playbackModeArrValues = PlaybackMode.values();
        ArrayList arrayList = new ArrayList();
        for (PlaybackMode playbackMode : playbackModeArrValues) {
            LandscapeActivityVM landscapeActivityVMU = U();
            if (landscapeActivityVMU == null || landscapeActivityVMU.C3 || !Intrinsics.areEqual(playbackMode.getMob(), "auto_play")) {
                arrayList.add(playbackMode);
            }
        }
        ((ArrayList) this.c).addAll(arrayList);
        LandscapeActivityVM landscapeActivityVMU2 = U();
        if (landscapeActivityVMU2 != null && (qArchLiveData2 = landscapeActivityVMU2.N) != null) {
            value = qArchLiveData2.getValue();
        } else {
            value = null;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                PlaybackMode playbackMode2 = (PlaybackMode) it.next();
                if (value != null && playbackMode2.getIndex() == value.getIndex()) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
        if (morePanelCommonItemView != null) {
            FrameLayout customTailContainer = morePanelCommonItemView.getCustomTailContainer();
            if (customTailContainer != null) {
                ViewGroup.LayoutParams layoutParams = customTailContainer.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customTailContainer, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            morePanelCommonItemView.D1(new ALambdaS110S0101000_4(this, i, 3));
        }
        LandscapeActivityVM landscapeActivityVMU3 = U();
        if (landscapeActivityVMU3 != null && (qArchLiveData = landscapeActivityVMU3.N) != null) {
            qArchLiveData.observe(this.b, new C03GN(AFLambdaS356S0000000_4.get$arr$(412)), true);
        }
    }
}
