package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui;

import X.C03XW;
import X.C818150VwQ;
import X.C901703Xo;
import Y.AObserverS235S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeAnimateHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPauseModeBottomAvoidPresenter extends C818150VwQ {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        this.f = false;
        this.g = false;
    }

    public final void U(boolean z) {
        View view;
        if (z) {
            if (!this.f && (view = (View) this.d.getValue()) != null && view.getVisibility() == 0) {
                this.f = true;
                Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
                FeedPauseModeAnimateHelper.LIZ((View) this.d.getValue(), true, false);
                return;
            }
            return;
        }
        if (!this.f) {
            return;
        }
        this.f = false;
        Lazy lazy2 = FeedPauseModeAnimateHelper.LIZ;
        FeedPauseModeAnimateHelper.LIZJ((View) this.d.getValue(), false);
    }

    public FeedPauseModeBottomAvoidPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 211));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 212));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 209));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 210));
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QArchLiveData<C901703Xo> qArchLiveData;
        QArchLiveData<C901703Xo> qArchLiveData2;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        C03XW c03xw = (C03XW) this.b.getValue();
        if (c03xw != null && (qArchLiveData2 = c03xw.a) != null) {
            final boolean z = true;
            qArchLiveData2.observe(fragment, new Observer<C901703Xo>(z) { // from class: X.03XV
                public final boolean a;

                @Override // androidx.lifecycle.Observer
                public final void onChanged(C901703Xo c901703Xo) {
                    String aid;
                    Aweme aweme;
                    C901703Xo value = c901703Xo;
                    Intrinsics.checkNotNullParameter(value, "value");
                    VideoItemParams videoItemParams = this.b.videoItemParams;
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (value.LIZ(aid)) {
                        this.b.U(value.LIZ);
                        this.b.T(value.LIZ, this.a, value.LIZLLL);
                    }
                }

                {
                    this.a = z;
                }
            });
        }
        C03XW c03xw2 = (C03XW) this.b.getValue();
        if (c03xw2 != null && (qArchLiveData = c03xw2.b) != null) {
            final boolean z2 = false;
            qArchLiveData.observe(fragment, new Observer<C901703Xo>(z2) { // from class: X.03XV
                public final boolean a;

                @Override // androidx.lifecycle.Observer
                public final void onChanged(C901703Xo c901703Xo) {
                    String aid;
                    Aweme aweme;
                    C901703Xo value = c901703Xo;
                    Intrinsics.checkNotNullParameter(value, "value");
                    VideoItemParams videoItemParams = this.b.videoItemParams;
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (value.LIZ(aid)) {
                        this.b.U(value.LIZ);
                        this.b.T(value.LIZ, this.a, value.LIZLLL);
                    }
                }

                {
                    this.a = z2;
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.c.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 12));
        }
    }

    public final void T(boolean z, boolean z2, boolean z3) {
        View view;
        if (z) {
            if (!this.g && (view = (View) this.e.getValue()) != null && view.getVisibility() == 0) {
                this.g = true;
                Lazy lazy = FeedPauseModeAnimateHelper.LIZ;
                FeedPauseModeAnimateHelper.LIZ((View) this.e.getValue(), z2, false);
                return;
            }
            return;
        }
        if (!this.g) {
            return;
        }
        this.g = false;
        Lazy lazy2 = FeedPauseModeAnimateHelper.LIZ;
        FeedPauseModeAnimateHelper.LIZJ((View) this.e.getValue(), z3);
    }
}
