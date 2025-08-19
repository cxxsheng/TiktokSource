package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.LruCache;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public /* synthetic */ class PlatformDescEventListener$onToggleClick$heightAnimate$1 extends FunctionReferenceImpl implements Function5<ScrollMentionTextView, Integer, Integer, Long, AnimatorListenerAdapter, Animator> {
    public PlatformDescEventListener$onToggleClick$heightAnimate$1(Object obj) {
        super(5, obj, FeedLongDescAnimator.class, "heightAnimate", "heightAnimate(Lcom/ss/android/ugc/aweme/feed/desc/ui/ScrollMentionTextView;IIJLandroid/animation/AnimatorListenerAdapter;)Landroid/animation/Animator;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Animator invoke(ScrollMentionTextView scrollMentionTextView, Integer num, Integer num2, Long l, AnimatorListenerAdapter animatorListenerAdapter) {
        return invoke(scrollMentionTextView, num.intValue(), num2.intValue(), l.longValue(), animatorListenerAdapter);
    }

    public final Animator invoke(ScrollMentionTextView scrollMentionTextView, int i, int i2, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        if (scrollMentionTextView == null) {
            FeedLongDescAnimator.INSTANCE.getClass();
            Animator animator = (Animator) FeedLongDescAnimator.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(animator, "<get-emptyAnimator>(...)");
            return animator;
        }
        if (i == i2) {
            FeedLongDescAnimator.INSTANCE.getClass();
            Animator animator2 = (Animator) FeedLongDescAnimator.LJ.getValue();
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationStart(animator2);
                animatorListenerAdapter.onAnimationEnd(animator2);
            }
            Intrinsics.checkNotNullExpressionValue(animator2, "also(...)");
            return animator2;
        }
        FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
        int iHashCode = scrollMentionTextView.hashCode() + (i * 7) + (i2 * 9);
        WeakReference weakReference = new WeakReference(scrollMentionTextView);
        LruCache<Integer, ValueAnimator> lruCache = FeedLongDescAnimator.LIZ;
        ValueAnimator valueAnimatorOfInt = lruCache.get(Integer.valueOf(iHashCode));
        if (valueAnimatorOfInt == null) {
            valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
            valueAnimatorOfInt.setDuration(j);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(weakReference, 128));
            lruCache.put(Integer.valueOf(iHashCode), valueAnimatorOfInt);
        }
        if (valueAnimatorOfInt.isRunning()) {
            valueAnimatorOfInt.cancel();
        }
        if (animatorListenerAdapter == null) {
            return valueAnimatorOfInt;
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListenerAdapter);
        return valueAnimatorOfInt;
    }
}
