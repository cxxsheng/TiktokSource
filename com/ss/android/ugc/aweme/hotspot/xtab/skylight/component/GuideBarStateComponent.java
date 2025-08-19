package com.ss.android.ugc.aweme.hotspot.xtab.skylight.component;

import X.C1009330cGO;
import X.InterfaceC2202321B1f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelGuideShow;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuideBarStateComponent implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public Aweme LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 415));

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        C1009330cGO c1009330cGO;
        Aweme aweme;
        HotListStruct hotListStruct;
        WeakReference<C1009330cGO> weakReference;
        C1009330cGO c1009330cGO2;
        C1009330cGO c1009330cGO3;
        if (!((Boolean) HotSpotChannelGuideShow.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        WeakReference<C1009330cGO> weakReference2 = this.LIZ;
        View viewLLLZZ = null;
        if (weakReference2 != null && (c1009330cGO3 = weakReference2.get()) != null) {
            viewLLLZZ = c1009330cGO3.LLLZZ();
        }
        LJFF(viewLLLZZ);
        WeakReference<C1009330cGO> weakReference3 = this.LIZ;
        if (weakReference3 != null && (c1009330cGO = weakReference3.get()) != null) {
            c1009330cGO.getFeedContext();
            IFeedViewHolder currentViewHolderP = c1009330cGO.getCurrentViewHolderP();
            if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null && (hotListStruct = aweme.getHotListStruct()) != null && StringExtKt.isNotNullOrEmpty(hotListStruct.getTitile()) && StringExtKt.isNotNullOrEmpty(hotListStruct.getFooter()) && (weakReference = this.LIZ) != null && (c1009330cGO2 = weakReference.get()) != null) {
                c1009330cGO2.getFeedContext();
                FeedPlayerContext feedPlayerContext = c1009330cGO2.feedPlayerContext();
                if (feedPlayerContext != null) {
                    feedPlayerContext.observerForever((FeedPlayListener) this.LIZLLL.getValue());
                }
            }
        }
    }

    public GuideBarStateComponent(WeakReference<C1009330cGO> weakReference) {
        this.LIZ = weakReference;
    }

    public final void LJFF(View view) {
        Activity activity;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).findViewWithTag("feed_root_layout")) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ku6)) != null) {
            LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewGroup).start();
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
        this.LIZJ = true;
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
        View viewLLLZZ;
        C1009330cGO c1009330cGO;
        this.LIZJ = false;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            viewLLLZZ = c1009330cGO.LLLZZ();
        } else {
            viewLLLZZ = null;
        }
        LJFF(viewLLLZZ);
    }

    public final ObjectAnimator LJ(final View view, final ViewGroup viewGroup) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ccL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroup2 = viewGroup;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                }
                C1022950ccM.LIZ(this.LIZIZ);
                C1022960ccN.LIZIZ = false;
                C1022960ccN.LIZ = null;
                this.LIZIZ = null;
            }
        });
        return objectAnimatorOfFloat;
    }
}
