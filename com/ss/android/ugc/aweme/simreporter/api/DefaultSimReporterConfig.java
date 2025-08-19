package com.ss.android.ugc.aweme.simreporter.api;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* loaded from: classes50.dex */
public class DefaultSimReporterConfig implements ISimReporterConfig {
    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ ISimReporterConfig.BlockReportStrategy getBlockReportStrategy() {
        return ISimReporterConfig.BlockReportStrategy.STRATEGY_1;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ int getCodecBufferingThreshold() {
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ int getNetBufferingThreshold() {
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ int getReportVideoResponseCount() {
        return PlayerSettingCenter.getVideoRequestResponseCount().intValue();
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ Boolean isReportBlockV2() {
        return Boolean.TRUE;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final /* synthetic */ Boolean isReportTotalBlock() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig
    public final IPlayerEventReportService.ReporterType getReporterType() {
        return IPlayerEventReportService.ReporterType.DT;
    }
}
