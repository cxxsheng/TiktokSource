package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui;

import X.C03EY;
import X.C03XW;
import X.C818150VwQ;
import X.C901703Xo;
import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import androidx.fragment.app.Fragment;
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

/* loaded from: classes12.dex */
public final class FeedPauseModeBottomBarAnimationPresenter extends C818150VwQ {
    public final Lazy a;
    public final Lazy b;
    public Animator c;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        Animator animator = this.c;
        if (animator != null) {
            animator.cancel();
        }
        this.c = null;
    }

    public FeedPauseModeBottomBarAnimationPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 213));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 214));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        getView().setVisibility(8);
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
        if (c03xw != null && (qArchLiveData = c03xw.b) != null) {
            qArchLiveData.observe(fragment, new C03EY(new ALambdaS885S0100000_1(this, 163)));
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.b.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 13));
        }
    }
}
