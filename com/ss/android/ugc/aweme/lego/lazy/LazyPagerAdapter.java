package com.ss.android.ugc.aweme.lego.lazy;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* loaded from: classes7.dex */
public abstract class LazyPagerAdapter<T> extends PagerAdapter {
    public T mCurrentItem;
    public SparseArray<T> mLazyItems = new SparseArray<>();

    public abstract T addLazyItem(ViewGroup viewGroup, int i);

    public abstract T getItem(ViewGroup viewGroup, int i);

    public boolean isLazyItem(int i) {
        if (this.mLazyItems.get(i) != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.mCurrentItem = addLazyItem(viewGroup, i);
    }
}
