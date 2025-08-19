package com.ss.android.ugc.aweme.partshow.helper.delegate;

import X.AbstractC1178090gea;
import X.C1163530gH6;
import X.C1178010geS;
import X.C1178210gem;
import X.C880720Ya3;
import X.InterfaceC1178200gel;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class SearchPartShowFeedVideoScaleDelegate extends AbstractC1178090gea implements InterfaceC1178200gel {
    public DelegateAnimatorListener _d_p;
    public SearchPartShowLayout b;
    public OnShowHeightChangeListener c;
    public C1163530gH6 d;

    @Override // X.InterfaceC1178200gel
    public final void onScrollStart() {
        this.c = LIZLLL();
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            ((HashSet) searchPartShowScrollHelper.LJIIIIZZ).remove(this);
        }
    }

    public final OnShowHeightChangeListener LIZLLL() {
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        OnShowHeightChangeListener onShowHeightChangeListener = this.c;
        if (onShowHeightChangeListener == null) {
            C1163530gH6 c1163530gH6 = this.d;
            if (c1163530gH6 != null && (weakReference = c1163530gH6.i) != null && (videoItemParams = weakReference.get()) != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null) {
                return contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS391S0000000_33.get$arr$(210));
            }
            return null;
        }
        return onShowHeightChangeListener;
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollEnd() {
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<Boolean> mutableLiveData;
        int iLIZ;
        C1178010geS searchPartShowGestureHandleManager2;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            SearchPartShowLayout searchPartShowLayout2 = this.b;
            if (searchPartShowLayout2 != null && (searchPartShowGestureHandleManager2 = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager2.LIZLLL) != null) {
                iLIZ = searchPartShowScrollHelper.LIZLLL;
            } else {
                iLIZ = C1178210gem.LIZ(this.a);
            }
            onScroll(0, iLIZ);
        }
        this.c = null;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPartShowFeedVideoScaleDelegate(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        FeedItemFragmentVM feedItemVM;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        VideoScalingParams value;
        C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(this.a);
        this.d = c1163530gH6LIZ;
        if (c1163530gH6LIZ != null && (weakReference = c1163530gH6LIZ.i) != null && (videoItemParams = weakReference.get()) != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null && (feedItemVM = contentConsumptionViewHolderDelegate.getFeedItemVM()) != null && (mutableLiveData = feedItemVM.d5) != null && (value = mutableLiveData.getValue()) != null && value.getShowHeight() > 0.0f) {
            return;
        }
        SearchPartShowLayout searchPartShowLayout = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.b = searchPartShowLayout;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            searchPartShowScrollHelper.LIZLLL(this);
        }
    }

    @Override // X.InterfaceC1178200gel
    public final void LJIILIIL(Animator animation, View view) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel
    public final void onScroll(int i, int i2) {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            int i3 = searchPartShowScrollHelper.LJI;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(searchPartShowScrollHelper.LIZLLL - i2, i3);
            OnShowHeightChangeListener onShowHeightChangeListenerLIZLLL = LIZLLL();
            if (onShowHeightChangeListenerLIZLLL != null) {
                onShowHeightChangeListenerLIZLLL.onShowHeightChange(iCoerceAtMost, i3);
            }
        }
    }
}
