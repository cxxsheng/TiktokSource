package com.ss.android.ugc.gamora.editor.image;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImageEditingLogger {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoPublishEditModel mModel, String name) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(name, "name");
        CreativeMonitorExperiment.LJII("click_filter_tab", new ALambdaS135S1100000_9(mModel, name, 88));
    }
}
