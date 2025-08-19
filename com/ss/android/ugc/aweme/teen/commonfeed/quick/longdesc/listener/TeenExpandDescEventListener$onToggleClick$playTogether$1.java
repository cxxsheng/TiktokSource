package com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.listener;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.utils.TeenLongDescAnimator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public /* synthetic */ class TeenExpandDescEventListener$onToggleClick$playTogether$1 extends FunctionReferenceImpl implements Function1<List<? extends Animator>, Unit> {
    public TeenExpandDescEventListener$onToggleClick$playTogether$1(Object obj) {
        super(1, obj, TeenLongDescAnimator.class, "playTogether", "playTogether(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Animator> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends Animator> list) {
        this.receiver.getClass();
        if (list != null && !list.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            TeenLongDescAnimator.LIZ.getClass();
            animatorSet.setInterpolator((Interpolator) TeenLongDescAnimator.LJ.getValue());
            animatorSet.playTogether(list);
            animatorSet.start();
        }
    }
}
