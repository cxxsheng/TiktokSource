package com.ss.bytertc.engine;

import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.utils.IAudioFrame;

/* loaded from: classes8.dex */
public interface IAudioFrameObserver {
    void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame);

    void onMixedAudioFrame(IAudioFrame iAudioFrame);

    void onPlaybackAudioFrame(IAudioFrame iAudioFrame);

    void onRecordAudioFrame(IAudioFrame iAudioFrame);

    void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame);
}
