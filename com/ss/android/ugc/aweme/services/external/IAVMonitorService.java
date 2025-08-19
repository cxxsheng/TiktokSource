package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IVideoQualityReportService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.services.performance.ITraceReportService;

/* loaded from: classes5.dex */
public interface IAVMonitorService {
    void cancelRecordFirstFrame(String str);

    IAVPerformance provideAVPerformance();

    ICrashReportService provideCrashReportService();

    IAVMobService provideMobService();

    IPerfStepMonitor providePerfStepMonitor();

    IVideoQualityReportService provideVideoQualityReportService();

    ITraceReportService traceReportService();
}
