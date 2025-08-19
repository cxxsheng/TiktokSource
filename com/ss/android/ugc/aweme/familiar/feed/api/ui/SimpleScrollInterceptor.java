package com.ss.android.ugc.aweme.familiar.feed.api.ui;

/* loaded from: classes15.dex */
public abstract class SimpleScrollInterceptor implements ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor {
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
    public boolean forbidScrollHorizontally() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
    public boolean interceptLastSlideLeft() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
    public boolean interceptSlideLeft() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
    public boolean interceptSlideRight() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
    public boolean notInterceptFromActionDown() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
    public void onInterceptLastSlideLeft() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
    public void onInterceptSlideLeft() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
    public void onInterceptSlideRight() {
    }
}
