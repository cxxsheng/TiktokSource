package com.ss.android.ugc.aweme.feed.model.appinfo;

import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;

/* loaded from: classes35.dex */
public final class WhiteBlackColorFilter {
    public static final WhiteBlackColorFilter INSTANCE = new WhiteBlackColorFilter();

    public static int LIZ(Integer num) {
        if (num == null || num.intValue() == 0) {
            return 0;
        }
        int iIntValue = (num.intValue() & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
        int iIntValue2 = (num.intValue() & 65280) >> 8;
        int iIntValue3 = num.intValue() & 255;
        double d = 20;
        if (Math.sqrt(Math.pow(iIntValue - 255, 2.0d) + Math.pow(iIntValue2 - 255, 2.0d) + Math.pow(iIntValue3 - 255, 2.0d)) <= d || Math.sqrt(Math.pow(iIntValue, 2.0d) + Math.pow(iIntValue2, 2.0d) + Math.pow(iIntValue3, 2.0d)) <= d) {
            return 0;
        }
        return num.intValue();
    }
}
