package com.ss.android.ugc.gamora.editor.image.mob;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS12S1110000_9;
import kotlin.jvm.internal.ALambdaS3S1111000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoverEditMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(VideoPublishEditModel model, String enterFrom, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            str = "enter_cover_editor";
        } else {
            str = "exit_cover_editor";
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS12S1110000_9(model, enterFrom, z, 5));
    }

    public static void LIZ(VideoPublishEditModel model, String enterFrom, int i, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("save_cover_edit", new ALambdaS3S1111000_9(model, enterFrom, z, i, 2));
    }
}
