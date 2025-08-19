package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.C03LY;
import X.C05UZ;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LandscapePcResumePresenter extends QPresenter {
    public final Fragment a;
    public C05UZ b;
    public LandscapeFeedItem c;

    public final LandscapeActivityVM T() {
        LandscapeFeedActivity landscapeFeedActivity;
        ViewModelProvider.Factory factory = null;
        if (this.a.getActivity() == null) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = this.a.requireActivity();
        FragmentActivity activity = this.a.getActivity();
        if ((activity instanceof LandscapeFeedActivity) && (landscapeFeedActivity = (LandscapeFeedActivity) activity) != null) {
            factory = landscapeFeedActivity.getFactory();
        }
        return (LandscapeActivityVM) ViewModelProviders.of(fragmentActivityRequireActivity, factory).get(LandscapeActivityVM.class);
    }

    public LandscapePcResumePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNull(getView(), "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.c = (LandscapeFeedItem) qModel;
        this.b = (C05UZ) ViewModelProviders.of(this.a).get(C05UZ.class);
        View view = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 749));
        C05UZ c05uz = this.b;
        if (c05uz != null && (mutableLiveData = c05uz.p) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C03LY(new ALambdaS888S0100000_4(this, 458)));
        }
    }
}
