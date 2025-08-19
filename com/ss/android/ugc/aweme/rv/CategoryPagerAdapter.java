package com.ss.android.ugc.aweme.rv;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IPageItemViewHolder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CategoryPagerAdapter<Category extends ICategory, PagerViewHolder extends IPageItemViewHolder> extends PagerAdapter {
    public final LayoutInflater a;
    public final int b;
    public final IPagerItemViewHolderProvider<Category, PagerViewHolder> c;
    public List<? extends Category> d;
    public final SparseArray<View> e;
    public final Map<Category, PagerViewHolder> f;

    public final Map<Category, PagerViewHolder> getHolderMap() {
        return this.f;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.d.size();
    }

    public final void setData(List<? extends Category> list) {
        if (list != null) {
            this.d = list;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.d.get(i).getName();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.e.get(i);
        if (view != null && view.getParent() == null) {
            container.addView(view);
            Object tag = view.getTag(R.id.c8t);
            if (!(tag instanceof IPageItemViewHolder)) {
                tag = null;
            }
            Category category = this.d.get(i);
            if (tag == null) {
                tag = this.c.create(view, category);
                view.setTag(R.id.c8t, tag);
            }
            this.f.put(category, tag);
            return view;
        }
        Category category2 = this.d.get(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, this.b, container, false);
        IPagerItemViewHolderProvider<Category, PagerViewHolder> iPagerItemViewHolderProvider = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        IPageItemViewHolder iPageItemViewHolderCreate = iPagerItemViewHolderProvider.create(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, category2);
        this.f.put(category2, iPageItemViewHolderCreate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(R.id.c8t, iPageItemViewHolderCreate);
        this.e.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CategoryPagerAdapter(LayoutInflater inflater, int i, IPagerItemViewHolderProvider<? super Category, ? extends PagerViewHolder> viewHolderProvider) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewHolderProvider, "viewHolderProvider");
        this.a = inflater;
        this.b = i;
        this.c = viewHolderProvider;
        this.d = new ArrayList();
        this.e = new SparseArray<>();
        this.f = new LinkedHashMap();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (orNull != null) {
            this.f.remove(orNull);
        }
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
    }
}
