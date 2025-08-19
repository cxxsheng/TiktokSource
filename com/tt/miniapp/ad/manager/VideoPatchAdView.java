package com.tt.miniapp.ad.manager;

import android.view.View;

/* loaded from: classes43.dex */
public abstract class VideoPatchAdView {
    public Callback mCallback;

    public interface BindCallback {
        void onFailure(int i, String str);

        void onSuccess(int i, int i2);
    }

    public interface Callback {
        String getAdUnitId();

        boolean isFullscreen();

        boolean isPreRollAd();

        void onFullscreenChanged(boolean z);

        void onVideoAdClose();

        void onVideoAdEnded();

        void onVideoAdError(int i, String str);

        void onVideoAdStart();
    }

    public abstract void bindAdModel(BindCallback bindCallback);

    public abstract void destroy();

    public abstract View getAdView();

    public abstract boolean isVideoPlaying();

    public abstract void pauseVideo();

    public abstract void playVideo();

    public abstract boolean relayout(int i, int i2);

    public abstract void reportShow();

    public abstract void reportShowOver();

    public abstract void resumeVideo();

    public abstract void setFullscreen(boolean z);

    public abstract void stopVideo();

    public VideoPatchAdView(Callback callback) {
        this.mCallback = callback;
    }
}
