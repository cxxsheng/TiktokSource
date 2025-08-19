package com.ss.android.ugc.aweme.simreporter.api;

import com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService;

/* loaded from: classes36.dex */
public interface ISimReporterConfig {

    public enum BlockReportStrategy {
        STRATEGY_1,
        STRATEGY_2,
        STRATEGY_3
    }

    BlockReportStrategy getBlockReportStrategy();

    int getCodecBufferingThreshold();

    int getNetBufferingThreshold();

    int getReportVideoResponseCount();

    IPlayerEventReportService.ReporterType getReporterType();

    Boolean isReportBlockV2();

    Boolean isReportTotalBlock();

    /* renamed from: com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
    }
}
