package com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.listener;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.LruCache;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.utils.TeenLongDescAnimator;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public /* synthetic */ class TeenExpandDescEventListener$onToggleClick$heightAnimate$1 extends FunctionReferenceImpl implements Function5<TeenScrollMentionTextView, Integer, Integer, Long, AnimatorListenerAdapter, Animator> {
    public TeenExpandDescEventListener$onToggleClick$heightAnimate$1(Object obj) {
        super(5, obj, TeenLongDescAnimator.class, "heightAnimate", "heightAnimate(Lcom/ss/android/ugc/aweme/teen/commonfeed/feedwidget/view/TeenScrollMentionTextView;IIJLandroid/animation/AnimatorListenerAdapter;)Landroid/animation/Animator;", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Animator invoke(TeenScrollMentionTextView teenScrollMentionTextView, Integer num, Integer num2, Long l, AnimatorListenerAdapter animatorListenerAdapter) {
        return invoke(teenScrollMentionTextView, num.intValue(), num2.intValue(), l.longValue(), animatorListenerAdapter);
    }

    public final Animator invoke(TeenScrollMentionTextView teenScrollMentionTextView, int i, int i2, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        Object obj = this.receiver;
        if (teenScrollMentionTextView == null) {
            obj.getClass();
            Animator animator = (Animator) TeenLongDescAnimator.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(animator, "<get-emptyAnimator>(...)");
            return animator;
        }
        if (i == i2) {
            obj.getClass();
            Animator animator2 = (Animator) TeenLongDescAnimator.LIZLLL.getValue();
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationStart(animator2);
                animatorListenerAdapter.onAnimationEnd(animator2);
            }
            Intrinsics.checkNotNullExpressionValue(animator2, "also(...)");
            return animator2;
        }
        obj.getClass();
        int iHashCode = teenScrollMentionTextView.hashCode() + (i * 7) + (i2 * 9);
        LruCache<Integer, ValueAnimator> lruCache = TeenLongDescAnimator.LIZIZ;
        ValueAnimator valueAnimatorOfInt = lruCache.get(Integer.valueOf(iHashCode));
        if (valueAnimatorOfInt == null) {
            valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
            valueAnimatorOfInt.setDuration(j);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) teenScrollMentionTextView, 373));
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
