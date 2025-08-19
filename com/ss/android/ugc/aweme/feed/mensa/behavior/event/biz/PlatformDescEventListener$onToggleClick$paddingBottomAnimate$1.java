package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.LruCache;
import android.view.View;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public /* synthetic */ class PlatformDescEventListener$onToggleClick$paddingBottomAnimate$1 extends FunctionReferenceImpl implements Function5<View, Integer, Integer, Long, AnimatorListenerAdapter, Animator> {
    public PlatformDescEventListener$onToggleClick$paddingBottomAnimate$1(Object obj) {
        super(5, obj, FeedLongDescAnimator.class, "paddingBottomAnimate", "paddingBottomAnimate(Landroid/view/View;IIJLandroid/animation/AnimatorListenerAdapter;)Landroid/animation/Animator;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Animator invoke(View view, Integer num, Integer num2, Long l, AnimatorListenerAdapter animatorListenerAdapter) {
        return invoke(view, num.intValue(), num2.intValue(), l.longValue(), animatorListenerAdapter);
    }

    public final Animator invoke(View view, int i, int i2, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
        if (view != null && i != i2) {
            int iHashCode = view.hashCode() + (i * 7) + (i2 * 9);
            WeakReference weakReference = new WeakReference(view);
            LruCache<Integer, ValueAnimator> lruCache = FeedLongDescAnimator.LIZIZ;
            ValueAnimator valueAnimatorOfInt = lruCache.get(Integer.valueOf(iHashCode));
            if (valueAnimatorOfInt == null) {
                valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(weakReference, 129));
                lruCache.put(Integer.valueOf(iHashCode), valueAnimatorOfInt);
            }
            if (valueAnimatorOfInt.isRunning()) {
                valueAnimatorOfInt.cancel();
            }
            if (animatorListenerAdapter != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListenerAdapter);
            }
            return valueAnimatorOfInt;
        }
        FeedLongDescAnimator.INSTANCE.getClass();
        Animator animator = (Animator) FeedLongDescAnimator.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(animator, "<get-emptyAnimator>(...)");
        return animator;
    }
}
