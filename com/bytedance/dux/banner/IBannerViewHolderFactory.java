package com.bytedance.dux.banner;

import android.view.ViewGroup;

/* loaded from: classes16.dex */
public interface IBannerViewHolderFactory {
    String getKey();

    BannerViewHolder newInstance(ViewGroup viewGroup);
}
