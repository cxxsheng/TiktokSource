package com.ss.bytertc.engine;

import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoRenderColorFilter;

/* loaded from: classes8.dex */
public interface IWTNStream {
    void enableWTNRemoteAudioFrameCallback(boolean z);

    int muteWTNLocalAudio(String str, boolean z);

    int muteWTNLocalVideo(String str, boolean z);

    int muteWTNRemoteAudio(String str, boolean z);

    int muteWTNRemoteVideo(String str, boolean z);

    int registerWTNAudioFrameObserver(IWTNAudioFrameObserver iWTNAudioFrameObserver);

    int sendPublicStreamSEIMessage(String str, int i, byte[] bArr, int i2);

    int setWTNRemoteAudioPlaybackVolume(String str, int i);

    int setWTNRemoteVideoCanvas(String str, VideoCanvas videoCanvas);

    int setWTNRemoteVideoRenderColorFilter(String str, VideoRenderColorFilter videoRenderColorFilter);

    int setWTNRemoteVideoSink(String str, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig);

    int setWTNStreamEventHandler(IWTNStreamEventHandler iWTNStreamEventHandler);

    int startPlayWTN(String str, String str2, boolean z, boolean z2);

    int startPushWTN(String str, String str2, boolean z, boolean z2);

    int stopPlayWTN(String str);

    int stopPushWTN(String str);
}
