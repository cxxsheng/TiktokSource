package com.bytedance.android.livesdkapi.view;

import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import kotlin.Pair;

/* loaded from: classes38.dex */
public interface ILivePlayerView {

    /* loaded from: classes16.dex */
    public interface PlayerCallback {
        void onBufferingEnd();

        void onBufferingStart();

        void onError(String str);

        void onInteractSeiUpdate(Object obj);

        void onMute(boolean z);

        void onPlayComplete();

        void onPlayDisplayed();

        void onRoomFinish();

        void onVideoSizeChanged(int i, int i2);
    }

    void attachParentView(ViewGroup viewGroup);

    void detachParentView();

    Pair<Integer, Integer> getViewSize();

    boolean isMute();

    void onBackground();

    void onForeground();

    void release();

    void setDataSource(String str, String str2, LiveMode liveMode);

    void setDefaultDataSource(StreamUrl streamUrl, String str, LiveMode liveMode);

    void setMute(boolean z);

    void setPlayerCallback(PlayerCallback playerCallback);

    boolean start();

    void stop(boolean z);

    boolean tryResumePlay();
}
