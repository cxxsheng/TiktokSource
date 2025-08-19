package com.ss.android.ugc.aweme.photos;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes15.dex */
public interface IPhotosViewPager {
    void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener);

    void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);
}
