package com.ss.bytertc.engine;

import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IWTNStreamEventHandler {
    void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, DataMessageSourceType dataMessageSourceType);

    void onWTNFirstRemoteAudioFrame(String str);

    void onWTNFirstRemoteVideoFrameDecoded(String str, VideoFrameInfo videoFrameInfo);

    void onWTNPlayStateChanged(String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i);

    void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i);

    void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason);

    void onWTNRemoteAudioStats(String str, RemoteAudioStats remoteAudioStats);

    void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason);

    void onWTNRemoteVideoStats(String str, RemoteVideoStats remoteVideoStats);

    void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer);
}
