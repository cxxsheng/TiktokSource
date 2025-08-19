package com.bytedance.android.shopping.api.host;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.window.AwemeLoadMoreFetcher;
import com.bytedance.android.shopping.api.window.ProductDetailParam;

/* loaded from: classes7.dex */
public interface IECWindowHostFeedService {
    void startHangingVideoAwemeFeed(Context context, LifecycleOwner lifecycleOwner, AwemeLoadMoreFetcher awemeLoadMoreFetcher, ProductDetailParam productDetailParam);
}
