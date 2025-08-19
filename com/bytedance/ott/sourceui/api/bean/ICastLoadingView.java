package com.bytedance.ott.sourceui.api.bean;

import android.view.View;

/* loaded from: classes44.dex */
public interface ICastLoadingView {
    View getView();

    boolean isAnimating();

    void startAnimation();

    void stopAnimation();
}
