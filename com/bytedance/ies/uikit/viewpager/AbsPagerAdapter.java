package com.bytedance.ies.uikit.viewpager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import java.util.LinkedList;

/* loaded from: classes17.dex */
public abstract class AbsPagerAdapter extends PagerAdapter {
    public final Context mContext;
    public final LayoutInflater mInflater;
    public final LinkedList<View> mScrapViews = new LinkedList<>();

    public abstract View getView(int i, View view, ViewGroup viewGroup);

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void unbindView(View view) {
    }

    public AbsPagerAdapter(Context context, LayoutInflater layoutInflater) {
        this.mInflater = layoutInflater;
        this.mContext = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewRemoveFirst;
        if (!this.mScrapViews.isEmpty()) {
            viewRemoveFirst = this.mScrapViews.removeFirst();
        } else {
            viewRemoveFirst = null;
        }
        View view = getView(i, viewRemoveFirst, viewGroup);
        viewGroup.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj == null) {
            return;
        }
        View view = (View) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        this.mScrapViews.add(view);
        unbindView(view);
    }
}
