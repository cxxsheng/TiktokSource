package com.ss.android.ugc.gamora.editor.text.util;

import X.C1023170cci;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.jvm.internal.ALambdaS15S1001000_17;
import kotlin.jvm.internal.ALambdaS27S0200100_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextMobKt {
    public static final void LIZIZ(List<C1023170cci> imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        if (imageList.isEmpty()) {
            return;
        }
        int size = imageList.size();
        String strRelease = "";
        for (C1023170cci c1023170cci : imageList) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(c1023170cci.LIZJ);
            sb.append(',');
            strRelease = StringBuilderCache.release(sb);
        }
        CreativeMonitorExperiment.LJII("text_mode_img_msg", new ALambdaS15S1001000_17(size, strRelease, 1));
    }

    public static final void LIZ(VideoPublishEditModel mModel, long j, TextModeQuitType quitType) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(quitType, "quitType");
        CreativeMonitorExperiment.LJII("text_mode_quit_user_perception_time", new ALambdaS27S0200100_12(mModel, j, quitType, 5));
    }
}
