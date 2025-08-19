package com.bytedance.bdp.serviceapi.hostimpl.bpea;

import android.media.AudioRecord;

/* loaded from: classes30.dex */
public interface BdpBpeaAudioService extends BdpBpeaService {
    void releaseRecorder(AudioRecord audioRecord, String str);

    void startRecording(AudioRecord audioRecord, String str);

    void stopRecording(AudioRecord audioRecord, String str);
}
