package com.ss.android.ugc.aweme.shortvideo.expand;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ExpandMobUtilsKt {
    public static final void LIZIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("enter_again_post_inputbox", new ALambdaS893S0100000_9(model, 538));
    }

    public static final void LIZJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("pre_add_text", new ALambdaS893S0100000_9(publishData, 540));
    }

    public static final void LIZLLL(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("exceed_title_limit_show", new ALambdaS902S0100000_18(shortVideoContext, 131));
    }

    public static final void LIZ(PublishData publishData, boolean z) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("expand_title_edit_click", new ALambdaS87S0110000_17(publishData, z, 5));
    }
}
