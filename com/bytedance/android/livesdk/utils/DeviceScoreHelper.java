package com.bytedance.android.livesdk.utils;

import com.bytedance.android.live.core.setting.LIVE_ANCHOR_DEVICE_RECORD_SCORE;
import com.bytedance.android.live.core.setting.LIVE_AUDIENCE_DEVICE_OVERALL_SCORE;

/* loaded from: classes27.dex */
public class DeviceScoreHelper {
    public static final float LIZ = LIVE_ANCHOR_DEVICE_RECORD_SCORE.INSTANCE.getValue().floatValue();
    public static final float LIZIZ = LIVE_AUDIENCE_DEVICE_OVERALL_SCORE.INSTANCE.getValue().floatValue();
    public static int LIZJ = -1;
    public static final Integer LIZLLL = 1;
    public static final Integer LJ = 2;
    public static final Integer LJFF = 3;

    public static int getAudienceDeviceLevel() {
        int i = LIZJ;
        if (i != -1) {
            return i;
        }
        float f = LIZIZ;
        if (f > 0.0f && f <= 7.15d) {
            LIZJ = LIZLLL.intValue();
        }
        if (f > 7.15d && f <= 8.8d) {
            LIZJ = LJ.intValue();
        }
        if (f > 8.8d) {
            LIZJ = LJFF.intValue();
        }
        return LIZJ;
    }

    public static float getScore(boolean z) {
        if (z) {
            return LIZ;
        }
        return LIZIZ;
    }
}
