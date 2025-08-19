package com.ss.bytertc.engine.handler;

import com.ss.bytertc.engine.IMetadataObserver;
import com.ss.bytertc.engine.engineimpl.RTCEngineImpl;
import java.lang.ref.WeakReference;

/* loaded from: classes49.dex */
public class RTCMetadataObserver {
    public WeakReference<RTCEngineImpl> mRtcVideoImpl;

    public RTCMetadataObserver(RTCEngineImpl rTCEngineImpl) {
        this.mRtcVideoImpl = new WeakReference<>(rTCEngineImpl);
    }

    public byte[] onReadyToSendMetadata(long j) {
        RTCEngineImpl rTCEngineImpl;
        IMetadataObserver metadataObserver;
        WeakReference<RTCEngineImpl> weakReference = this.mRtcVideoImpl;
        if (weakReference == null || (rTCEngineImpl = weakReference.get()) == null || (metadataObserver = rTCEngineImpl.getMetadataObserver()) == null) {
            return null;
        }
        return metadataObserver.onReadyToSendMetadata(j);
    }

    public void onMetadataReceived(byte[] bArr, String str, long j) {
        RTCEngineImpl rTCEngineImpl;
        IMetadataObserver metadataObserver;
        WeakReference<RTCEngineImpl> weakReference = this.mRtcVideoImpl;
        if (weakReference != null && (rTCEngineImpl = weakReference.get()) != null && (metadataObserver = rTCEngineImpl.getMetadataObserver()) != null) {
            metadataObserver.onMetadataReceived(bArr, str, j);
        }
    }
}
