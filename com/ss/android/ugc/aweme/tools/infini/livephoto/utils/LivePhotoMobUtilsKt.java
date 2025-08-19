package com.ss.android.ugc.aweme.tools.infini.livephoto.utils;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS3S0102100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LivePhotoMobUtilsKt {
    public static final void LIZ(int i, int i2, CreationData creationData, InfiniPackData pack, long j) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        CreativeMonitorExperiment.LJII("click_live_type_button", new ALambdaS3S0102100_16(i, i2, creationData, j, 1));
    }
}
