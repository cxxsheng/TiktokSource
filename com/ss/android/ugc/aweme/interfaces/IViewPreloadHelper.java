package com.ss.android.ugc.aweme.interfaces;

import android.content.Context;
import android.view.View;

/* loaded from: classes13.dex */
public interface IViewPreloadHelper<V extends View> {
    V getViewResult(int i);

    void preloadView(Context context);
}
