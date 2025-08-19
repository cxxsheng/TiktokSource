package com.tt.miniapp.video.plugin.feature.cast;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes43.dex */
public interface IOnCastMaskUIListener {
    void onExitCastBtnClick(long j);

    void onFullScreenBackBtnClick();

    void onFullScreenBtnClick();

    void onPlayOrPauseBtnClick(boolean z);

    void onProgressChanged(int i);

    void onReConnectCastBtnClick();

    boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent);

    void onSeekComplete(int i, int i2);

    void onSeekStart();

    void onSeekTo(int i, boolean z);
}
