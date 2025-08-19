package com.bytedance.photodraweeview.transition;

import android.view.MotionEvent;

/* loaded from: classes38.dex */
public interface TransitionView extends ITransitionParams {
    void addTransitionListener(TransitionListener transitionListener);

    boolean onTouchEvent(MotionEvent motionEvent);

    void removeTransitionListener(TransitionListener transitionListener);
}
