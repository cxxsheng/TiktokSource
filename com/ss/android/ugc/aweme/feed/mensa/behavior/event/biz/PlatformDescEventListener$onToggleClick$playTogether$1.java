package com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public /* synthetic */ class PlatformDescEventListener$onToggleClick$playTogether$1 extends FunctionReferenceImpl implements Function2<List<? extends Animator>, AnimatorListenerAdapter, Animator> {
    public PlatformDescEventListener$onToggleClick$playTogether$1(Object obj) {
        super(2, obj, FeedLongDescAnimator.class, "playTogether", "playTogether(Ljava/util/List;Landroid/animation/AnimatorListenerAdapter;)Landroid/animation/Animator;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Animator invoke(List<? extends Animator> list, AnimatorListenerAdapter animatorListenerAdapter) {
        this.receiver.getClass();
        return FeedLongDescAnimator.LIZ(list, animatorListenerAdapter);
    }
}
