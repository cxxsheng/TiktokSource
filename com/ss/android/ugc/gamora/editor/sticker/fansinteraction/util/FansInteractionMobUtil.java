package com.ss.android.ugc.gamora.editor.sticker.fansinteraction.util;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FansInteractionMobUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoPublishEditModel publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("click_interact_entrance", new ALambdaS893S0100000_9(publishEditModel, 1055));
    }
}
