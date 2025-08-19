package com.bytedance.photodraweeview;

import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;

/* loaded from: classes38.dex */
public interface IIndicatorView extends TransitionListener, OnPageSelectedListener {
    void Bg(TransitionPagerAdapter<?> transitionPagerAdapter);

    void Ey(TransitionPagerAdapter transitionPagerAdapter);

    void Gp(int i, TransitionPagerAdapter<?> transitionPagerAdapter);
}
