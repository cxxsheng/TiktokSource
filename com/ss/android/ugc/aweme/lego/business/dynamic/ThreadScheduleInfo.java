package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;

/* loaded from: classes21.dex */
public interface ThreadScheduleInfo {
    CpuScheduleInfo cpuInfo();

    CpuScheduleInfo cpuInfoAfter();

    boolean sessionStart();

    SessionStrategy sessionStrategy();
}
