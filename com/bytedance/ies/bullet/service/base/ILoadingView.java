package com.bytedance.ies.bullet.service.base;

import android.view.View;

/* loaded from: classes26.dex */
public interface ILoadingView {
    View getView();

    void hide();

    void show();

    public static final class DefaultImpls {
        public static void hide(ILoadingView iLoadingView) {
            iLoadingView.getView().setVisibility(8);
        }

        public static void show(ILoadingView iLoadingView) {
            iLoadingView.getView().setVisibility(0);
        }
    }
}
