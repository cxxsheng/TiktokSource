package com.tt.miniapp.audio.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AudioDataContainer {
    public final String TAG = "DataContainer";
    public final LinkedBlockingQueue<AudioData> data = new LinkedBlockingQueue<>();
    public boolean isEnd;

    public void resetData() {
        this.isEnd = false;
        this.data.clear();
    }

    public AudioData getAudioData() {
        try {
            return this.data.take();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.ba.aud25", "gaud", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
            return null;
        }
    }

    public void setEndData() throws InterruptedException {
        this.isEnd = true;
        try {
            this.data.put(new AudioData(new byte[1], 1, true));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.ba.aud25", "seendd", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
    }

    public void setAudioData(AudioData audioData) throws InterruptedException {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        if (this.isEnd) {
            return;
        }
        try {
            this.data.put(audioData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.ba.aud25", "seaud", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
    }
}
