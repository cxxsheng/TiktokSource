package com.ss.android.ugc.aweme.feed.desc.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.LruCache;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FeedLongDescAnimator {
    public static final FeedLongDescAnimator INSTANCE = new FeedLongDescAnimator();
    public static final LruCache<Integer, ValueAnimator> LIZ = new LruCache<>(5);
    public static final LruCache<Integer, ValueAnimator> LIZIZ = new LruCache<>(5);
    public static final LruCache<Integer, ValueAnimator> LIZJ = new LruCache<>(5);
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(298));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(299));
    }

    public static final void LIZIZ(LruCache<Integer, ValueAnimator> lruCache) {
        try {
            Map<Integer, ValueAnimator> mapSnapshot = lruCache.snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
            Iterator<Map.Entry<Integer, ValueAnimator>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
            }
            if (lruCache.size() > 0) {
                lruCache.evictAll();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.des2.ui.fee217", "rel6saf1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Animator LIZ(List list, AnimatorListenerAdapter animatorListenerAdapter) {
        if (list != null && !list.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            INSTANCE.getClass();
            animatorSet.setInterpolator((Interpolator) LIZLLL.getValue());
            if (animatorListenerAdapter != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
            }
            animatorSet.playTogether(list);
            animatorSet.start();
            return animatorSet;
        }
        return null;
    }

    public static void LIZJ(FeedLongDescAnimator feedLongDescAnimator, View view, final Function0 onStart) {
        feedLongDescAnimator.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().alpha(1.0f);
        viewPropertyAnimatorAlpha.setDuration(150L);
        viewPropertyAnimatorAlpha.setListener(new AnimatorListenerAdapter() { // from class: X.03Zt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onStart.invoke();
            }
        });
        viewPropertyAnimatorAlpha.start();
    }
}
