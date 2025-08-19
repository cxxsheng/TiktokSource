package com.bytedance.android.shopping.api.playback;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import java.util.List;

/* loaded from: classes7.dex */
public interface IECPlaybackVideoView {
    Surface getSurface();

    TextureView getTextureView();

    View getView();

    int getWatchedDuration();

    View initialize(Context context);

    boolean isIdle();

    boolean isPlaying();

    void pauseVideo();

    void playVideo();

    void release(boolean z);

    void resumeVideo();

    void saveSharePlayer();

    void seek(float f);

    void setECVideoListener(IECVideoListener iECVideoListener);

    void setSpeed(float f);

    void setVideoInfo(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, int i, List<ExplainReplaySubTitle> list, IECSubTitleListener iECSubTitleListener);

    boolean useSharePlayer();
}
