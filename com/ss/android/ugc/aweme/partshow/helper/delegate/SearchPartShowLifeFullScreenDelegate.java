package com.ss.android.ugc.aweme.partshow.helper.delegate;

import X.AbstractC1178090gea;
import X.C1002150c4o;
import X.C1163530gH6;
import X.C1178010geS;
import X.C880720Ya3;
import X.C895400Yxj;
import X.InterfaceC1178200gel;
import Y.AObjectS164S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchPartShowLifeFullScreenDelegate extends AbstractC1178090gea implements InterfaceC1178200gel {
    public DelegateAnimatorListener _d_p;
    public final SearchEnterParam b;
    public SearchIntermediateViewModel c;
    public SearchPartShowLayout d;
    public final AObjectS164S0100000_26 e;
    public final Function0<Unit> f;
    public final Function0<Unit> g;
    public final Function0<Unit> h;
    public final Function0<ShowState> i;

    @Override // X.InterfaceC1178200gel
    public final void onScroll(int i, int i2) {
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollEnd() {
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollStart() {
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        NextLiveData<Integer> nextLiveDataYl1;
        SearchIntermediateViewModel searchIntermediateViewModel = this.c;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
            nextLiveDataYl1.removeObserver(this.e);
        }
        SearchEnterParam searchEnterParam = this.b;
        if (searchEnterParam != null && searchEnterParam.getShowLifeFloatingBar() == 1) {
            EventBusWrapper.post(new Object() { // from class: X.0bl4
            });
        }
        C1002150c4o.LIZIZ.LJIIJJI(NearbyPageType.TAB_GROUP_BUY);
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowResultActivity searchPartShowResultActivity;
        this.d = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivity = this.a;
        companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        searchIntermediateViewModelLIZIZ.yl1().observe(this.a, this.e);
        this.c = searchIntermediateViewModelLIZIZ;
        C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(this.a);
        if (c1163530gH6LIZ != null) {
            c1163530gH6LIZ.d = this.f;
        }
        C1163530gH6 c1163530gH6LIZ2 = C880720Ya3.LIZ(this.a);
        if (c1163530gH6LIZ2 != null) {
            c1163530gH6LIZ2.e = this.g;
        }
        C1163530gH6 c1163530gH6LIZ3 = C880720Ya3.LIZ(this.a);
        if (c1163530gH6LIZ3 != null) {
            c1163530gH6LIZ3.f = this.h;
        }
        C1163530gH6 c1163530gH6LIZ4 = C880720Ya3.LIZ(this.a);
        if (c1163530gH6LIZ4 != null) {
            c1163530gH6LIZ4.g = this.i;
        }
        SearchEnterParam searchEnterParam = this.b;
        if (searchEnterParam != null && searchEnterParam.getShowLifeFloatingBar() == 1) {
            FragmentActivity fragmentActivity2 = this.a;
            if (!(fragmentActivity2 instanceof SearchPartShowResultActivity) || (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity2) == null || !searchPartShowResultActivity.L4()) {
                EventBusWrapper.post(new C895400Yxj(this.a));
            }
        }
        SearchPartShowLayout searchPartShowLayout = this.d;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            searchPartShowScrollHelper.LIZLLL(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPartShowLifeFullScreenDelegate(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = searchEnterParam;
        this.e = new AObjectS164S0100000_26(this, 99);
        this.f = new ALambdaS857S0100000_26(this, 442);
        this.g = new ALambdaS857S0100000_26(this, 440);
        this.h = new ALambdaS857S0100000_26(activity, 441);
        this.i = new ALambdaS857S0100000_26(this, 443);
    }

    @Override // X.InterfaceC1178200gel
    public final void LJIILIIL(Animator animation, View view) {
        String str;
        SearchPartShowLayout searchPartShowLayout;
        Map<String, String> lifeLogicExtra;
        Intrinsics.checkNotNullParameter(animation, "animation");
        SearchEnterParam searchEnterParam = this.b;
        Object tag = null;
        if (searchEnterParam != null && (lifeLogicExtra = searchEnterParam.getLifeLogicExtra()) != null) {
            str = lifeLogicExtra.get("search_scene");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "slideup_to_fullpage_search")) {
            return;
        }
        if (view != null) {
            tag = view.getTag(R.id.xdm);
        }
        if (tag == AnimationType.ANIMATION_PAGE_ENTER && (searchPartShowLayout = this.d) != null) {
            TimonTransmit.android_view_View_postDelayed(searchPartShowLayout, new Runnable() { // from class: X.0gdm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1178010geS searchPartShowGestureHandleManager;
                    SearchPartShowScrollHelper searchPartShowScrollHelper;
                    SearchPartShowLayout searchPartShowLayout2 = this.a.d;
                    if (searchPartShowLayout2 != null && (searchPartShowGestureHandleManager = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
                        searchPartShowScrollHelper.LJ(AnimationType.ANIMATION_AUTO_TO_FIX_FULL, searchPartShowScrollHelper.LIZ.getTranslationX(), 0.0f, 600L);
                    }
                }
            }, 300L);
        }
    }
}
