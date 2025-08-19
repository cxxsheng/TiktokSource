package com.ss.bytertc.engine;

import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.utils.EncodedAudioFrameData;

/* loaded from: classes49.dex */
public interface IRemoteEncodedAudioFrameObserver {
    void onRemoteEncodedAudioFrame(RemoteStreamKey remoteStreamKey, EncodedAudioFrameData encodedAudioFrameData);
}
