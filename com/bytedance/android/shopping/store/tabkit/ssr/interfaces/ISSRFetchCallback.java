package com.bytedance.android.shopping.store.tabkit.ssr.interfaces;

import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;

/* loaded from: classes7.dex */
public interface ISSRFetchCallback {
    void onFailed(SSRModel sSRModel);

    void onSSRHydrate(SSRModel sSRModel);

    void onSSRRender(SSRModel sSRModel);
}
