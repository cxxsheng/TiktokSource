package com.bytedance.android.ui.ec.widget.photodraweeview;

import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface IIndicatorView extends TransitionListener {

    /* loaded from: classes52.dex */
    public static final class DefaultImpls {
        public static void onAttach(IIndicatorView iIndicatorView, int i, TransitionPagerAdapter<?> adapter) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
        }

        public static void onDetach(IIndicatorView iIndicatorView, int i, TransitionPagerAdapter<?> adapter) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
        }
    }

    void onAttach(int i, TransitionPagerAdapter<?> transitionPagerAdapter);

    void onDataChanged(TransitionPagerAdapter<?> transitionPagerAdapter);

    void onDetach(int i, TransitionPagerAdapter<?> transitionPagerAdapter);

    void onPageSelected(int i);
}
