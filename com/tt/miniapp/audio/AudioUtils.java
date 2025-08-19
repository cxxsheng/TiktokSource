package com.tt.miniapp.audio;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.RecorderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class AudioUtils {
    public static final HashMap<Integer, Integer> SAMPLE_RATE_TYPE;

    static {
        HashMap<Integer, Integer> map = new HashMap<>();
        SAMPLE_RATE_TYPE = map;
        map.put(96000, 0);
        map.put(88200, 1);
        map.put(64000, 2);
        map.put(48000, 3);
        map.put(44100, 4);
        map.put(32000, 5);
        map.put(24000, 6);
        map.put(22050, 7);
        map.put(16000, 8);
        map.put(12000, 9);
        map.put(11025, 10);
        map.put(8000, 11);
        map.put(7350, 12);
    }

    public static int getSampleRateType(int i) {
        try {
            return SAMPLE_RATE_TYPE.get(Integer.valueOf(i)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.aud20", "getSampleRateType", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void stopAudio(BdpAppContext bdpAppContext) {
        ((RecorderService) bdpAppContext.getService(RecorderService.class)).operateRecorder(RecorderService.Companion.getCOMMAND_STOP(), null);
    }

    public static long calculatePCMDuration(long j, int i, int i2, int i3) {
        return (j * 1000) / (((i * i2) * i3) / 8);
    }
}
