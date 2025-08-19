package com.ss.android.ugc.aweme.tc21.utils;

import android.graphics.Color;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RedPacketUtils {
    @JvmStatic
    public static final void LIZIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("tc21_poi_mask_show", new ALambdaS900S0100000_16(model, 917));
    }

    @JvmStatic
    public static final void LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("tc21_poi_mask_show", new ALambdaS893S0100000_9(creationData, 678));
    }

    @JvmStatic
    public static final int LIZ(int i, int i2) {
        float fAlpha = Color.alpha(i2) / 255.0f;
        float f = 1.0f - fAlpha;
        return Color.argb((int) ((1.0f - ((1.0f - (Color.alpha(i) / 255.0f)) * f)) * 255.0f), (int) ((Color.red(i) * f) + (Color.red(i2) * fAlpha)), (int) ((Color.green(i) * f) + (Color.green(i2) * fAlpha)), (int) ((Color.blue(i) * f) + (fAlpha * Color.blue(i2))));
    }
}
