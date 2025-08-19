package com.ss.android.ugc.gamora.editor;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EditPageNextStepWatchman {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String errorCode, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("edit_page_next_step_error_code", new ALambdaS21S2000000_9(errorCode, errorMsg, 19));
    }
}
