package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui;

import X.C03EZ;
import X.C03XW;
import X.C03XX;
import X.C818150VwQ;
import X.C901703Xo;
import X.InterfaceC904803Yt;
import Y.AObserverS235S0100000_1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPauseModeIntroPresenter extends C818150VwQ {
    public final Lazy a;
    public final Lazy b;
    public FrameLayout c;

    public FeedPauseModeIntroPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 215));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 216));
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        C901703Xo value;
        String aid;
        VideoItemParams videoItemParams;
        C03XX c03xxLIZ;
        View view;
        ViewGroup viewGroup;
        Aweme aweme;
        QArchLiveData<C901703Xo> qArchLiveData;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        super.unBindSafe();
        C03XW c03xw = (C03XW) this.a.getValue();
        String aid2 = null;
        if (c03xw != null && (qArchLiveData = c03xw.a) != null) {
            value = qArchLiveData.getValue();
            if (value != null && (videoItemParams2 = value.LIZJ) != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2) && value != null) {
                InterfaceC904803Yt interfaceC904803Yt = value.LIZIZ;
                if (interfaceC904803Yt != null && (view = interfaceC904803Yt.getView()) != null) {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                }
                InterfaceC904803Yt interfaceC904803Yt2 = value.LIZIZ;
                if (interfaceC904803Yt2 != null && (c03xxLIZ = interfaceC904803Yt2.LIZ()) != null) {
                    c03xxLIZ.onUnBind();
                    return;
                }
                return;
            }
        }
        value = null;
        aid = null;
        videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aid2 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        FrameLayout frameLayout;
        super.onBindSafe(qModel);
        View view = getView();
        if (view instanceof FrameLayout) {
            frameLayout = (FrameLayout) view;
        } else {
            frameLayout = null;
        }
        this.c = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QArchLiveData<C901703Xo> qArchLiveData;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        C03XW c03xw = (C03XW) this.a.getValue();
        if (c03xw != null && (qArchLiveData = c03xw.a) != null) {
            qArchLiveData.observe(fragment, new C03EZ(new ALambdaS885S0100000_1(this, 164)));
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.b.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 14));
        }
    }
}
