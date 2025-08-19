package com.ss.android.ugc.aweme.rv;

import android.view.View;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IPageItemViewHolder;

/* loaded from: classes2.dex */
public interface IPagerItemViewHolderProvider<Category extends ICategory, PagerViewHolder extends IPageItemViewHolder> {
    PagerViewHolder create(View view, Category category);
}
