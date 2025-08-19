package com.ss.bytertc.engine.live;

import com.ss.bytertc.engine.video.IVideoFrame;

/* loaded from: classes8.dex */
public class PushMixedStreamToCDNObserver {
    public IClientMixedStreamObserver mLiveTransObserver;

    public void setUserObserver(IClientMixedStreamObserver iClientMixedStreamObserver) {
        this.mLiveTransObserver = iClientMixedStreamObserver;
    }

    public void onMixedFirstAudioFrame(String str) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onMixedFirstAudioFrame(str);
        }
    }

    public void onMixedFirstVideoFrame(String str) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onMixedFirstVideoFrame(str);
        }
    }

    public void onMixedVideoFrame(String str, IVideoFrame iVideoFrame) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onMixedVideoFrame(str, iVideoFrame);
        }
    }

    public void onMixedDataFrame(String str, byte[] bArr, long j) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onMixedDataFrame(str, bArr, j);
        }
    }

    public void onClientMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamType mixedStreamType, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onClientMixedStreamEvent(mixedStreamTaskInfo, mixedStreamType, mixedStreamTaskEvent, mixedStreamTaskErrorCode);
        }
    }

    public void onMixedAudioFrame(String str, byte[] bArr, int i, long j) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onMixedAudioFrame(str, bArr, i, j);
        }
    }

    public void onCacheSyncVideoFrames(String str, String[] strArr, IVideoFrame[] iVideoFrameArr, byte[][] bArr, int i) {
        IClientMixedStreamObserver iClientMixedStreamObserver = this.mLiveTransObserver;
        if (iClientMixedStreamObserver != null) {
            iClientMixedStreamObserver.onCacheSyncVideoFrames(str, strArr, iVideoFrameArr, bArr, i);
        }
    }
}
