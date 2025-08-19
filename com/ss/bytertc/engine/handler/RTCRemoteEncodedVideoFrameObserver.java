package com.ss.bytertc.engine.handler;

import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoCodecType;
import com.ss.bytertc.engine.data.VideoPictureType;
import com.ss.bytertc.engine.data.VideoRotation;
import com.ss.bytertc.engine.engineimpl.RTCEngineImpl;
import com.ss.bytertc.engine.mediaio.IRemoteEncodedVideoFrameObserver;
import com.ss.bytertc.engine.mediaio.RTCEncodedVideoFrame;
import com.ss.bytertc.engine.video.VideoStream;
import java.lang.ref.WeakReference;

/* loaded from: classes49.dex */
public class RTCRemoteEncodedVideoFrameObserver {
    public WeakReference<RTCEngineImpl> mRtcVideoImpl;

    public RTCRemoteEncodedVideoFrameObserver(RTCEngineImpl rTCEngineImpl) {
        this.mRtcVideoImpl = new WeakReference<>(rTCEngineImpl);
    }

    public void onRemoteEncodedVideoFrame(String str, String str2, int i, VideoStream videoStream, long j, long j2, int i2, int i3, int i4) {
        RTCEngineImpl rTCEngineImpl;
        IRemoteEncodedVideoFrameObserver remoteEncodedVideoFrameObserver;
        if (videoStream == null) {
            return;
        }
        WeakReference<RTCEngineImpl> weakReference = this.mRtcVideoImpl;
        if (weakReference != null && (rTCEngineImpl = weakReference.get()) != null && (remoteEncodedVideoFrameObserver = rTCEngineImpl.getRemoteEncodedVideoFrameObserver()) != null) {
            remoteEncodedVideoFrameObserver.onRemoteEncodedVideoFrame(new RemoteStreamKey(str, str2, StreamIndex.fromId(i)), new RTCEncodedVideoFrame(videoStream.getBuffer().getData(), j, j2, videoStream.getWidth(), videoStream.getHeight(), VideoCodecType.fromId(i2), VideoPictureType.fromId(i3), VideoRotation.fromId(i4)));
        }
        videoStream.release();
    }
}
