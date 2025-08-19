package com.ss.android.ugc.aweme.simkit.api;

import java.util.HashMap;

/* loaded from: classes36.dex */
public interface ISimReporterListener {
    boolean canUseSimReport();

    boolean canUseSimReportVideoPlayBuffering();

    boolean canUseSimReportVideoPlayEnd();

    boolean canUseSimReportVideoPlayFailed();

    boolean canUseSimReportVideoPlayQuality();

    boolean canUseSimReportVideoPlayRequest();

    HashMap onReportPlayFailed(int i, String str);

    HashMap<String, Object> onReportPlayResponse(String str);

    HashMap<String, Object> onReportPlayStop(String str);

    HashMap<String, Object> onReportPreparePlay(String str);

    HashMap<String, Object> onReportRenderFirstFrame(String str);

    HashMap<String, Object> onReportVideoBuffering(String str, boolean z);
}
