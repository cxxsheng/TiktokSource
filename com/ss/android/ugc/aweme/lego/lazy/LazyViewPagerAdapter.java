package com.ss.android.ugc.aweme.lego.lazy;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public abstract class LazyViewPagerAdapter extends LazyPagerAdapter<View> {
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    private String makeTag(int i) {
        return String.format("Attach #%d to ViewPager", Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View item = getItem(viewGroup, i);
        this.mLazyItems.put(i, item);
        return item;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public View addLazyItem(ViewGroup viewGroup, int i) {
        View viewFindViewWithTag = viewGroup.findViewWithTag(makeTag(i));
        if (viewFindViewWithTag == null) {
            View view = (View) this.mLazyItems.get(i);
            view.setTag(makeTag(i));
            viewGroup.addView(view);
            this.mLazyItems.remove(i);
            return view;
        }
        return viewFindViewWithTag;
    }
}
