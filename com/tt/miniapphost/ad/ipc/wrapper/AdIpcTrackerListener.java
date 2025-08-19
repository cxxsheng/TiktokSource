package com.tt.miniapphost.ad.ipc.wrapper;

import com.ss.android.excitingvideo.track.ITrackerListener;
import com.ss.android.excitingvideo.track.TrackEventModel;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;

/* loaded from: classes40.dex */
public class AdIpcTrackerListener implements ITrackerListener {
    public ITrackerListener mTarget;

    public interface Holder {
        public static final AdIpcTrackerListener INSTANCE = new AdIpcTrackerListener();
    }

    public static AdIpcTrackerListener mainProxy() {
        return Holder.INSTANCE;
    }

    public AdIpcTrackerListener() {
    }

    public static ITrackerListener newChildProxy() {
        return new ITrackerListener() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackerListener.1
            @Override // com.ss.android.excitingvideo.track.ITrackerListener
            public void onTrackEvent(TrackEventModel trackEventModel) {
                AdIpcBridge.onTrackEvent(trackEventModel.toJson());
            }
        };
    }

    public void setTarget(ITrackerListener iTrackerListener) {
        this.mTarget = iTrackerListener;
    }

    @Override // com.ss.android.excitingvideo.track.ITrackerListener
    public void onTrackEvent(TrackEventModel trackEventModel) {
        ITrackerListener iTrackerListener = this.mTarget;
        if (iTrackerListener == null) {
            return;
        }
        iTrackerListener.onTrackEvent(trackEventModel);
    }
}
