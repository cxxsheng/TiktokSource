package com.bytedance.live.photoviewer.photoviewer;

import android.app.Activity;
import android.view.View;
import java.io.Serializable;

/* loaded from: classes14.dex */
public interface PhotoViewerListener extends Serializable {
    void onDestroy(int i);

    void onPageSelected(int i);

    void onPrepared();

    void onRenderStart();

    void onShow(Activity activity, View view);

    void onUserChangeProgress();

    void onVideoCompleted();

    void onVideoMuteStateChange(boolean z);

    void onVideoPause();

    void onVideoPlay();

    void onVideoRePlay();
}
