package com.ss.android.ugc.aweme.external.ui;

import com.ss.android.ugc.aweme.external.AVCrashReportServiceImpl;
import com.ss.android.ugc.aweme.external.TraceReportService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IVideoQualityReportService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.services.performance.ITraceReportService;
import com.ss.android.ugc.aweme.servicimpl.AVMobServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AVMonitorServiceImpl implements IAVMonitorService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(801));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(133));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(802));

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final IAVPerformance provideAVPerformance() {
        return AVPerformance.a;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final IPerfStepMonitor providePerfStepMonitor() {
        return PerfStepMonitor.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final IVideoQualityReportService provideVideoQualityReportService() {
        return new IVideoQualityReportService() { // from class: X.0Tn4
            @Override // com.ss.android.ugc.aweme.services.IVideoQualityReportService
            public final void setCreationData(BaseShortVideoContext baseShortVideoContext) {
                VideoQualityChangelogReport.LIZIZ = baseShortVideoContext;
            }

            @Override // com.ss.android.ugc.aweme.services.IVideoQualityReportService
            public final void reportNLEReplacePath(String oldOriginPath, String newOriginPath, RenderChangeFrom changeFrom, String newResourcePath, int i, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(oldOriginPath, "oldOriginPath");
                Intrinsics.checkNotNullParameter(newOriginPath, "newOriginPath");
                Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
                Intrinsics.checkNotNullParameter(newResourcePath, "newResourcePath");
                VideoQualityChangelogReport.LJ(oldOriginPath, newOriginPath, changeFrom, newResourcePath, i, i2, z);
            }

            @Override // com.ss.android.ugc.aweme.services.IVideoQualityReportService
            public final void updateSourceImportParamsForAIGC(BaseShortVideoContext creationData, String newOriginPath, RenderChangeFrom changeFrom, String newResourcePath, int i, int i2, boolean z) {
                String materialPathEdited;
                VideoQualityParams videoQualityParams;
                List<SourceStageImportSceneParams> sourceImportParamsList;
                SourceStageImportSceneParams sourceStageImportSceneParams;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(newOriginPath, "newOriginPath");
                Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
                Intrinsics.checkNotNullParameter(newResourcePath, "newResourcePath");
                VideoQualityChangelogReport.LIZIZ = creationData;
                EditReportModel editReportModel = creationData.getEditReportModel();
                if (editReportModel == null || (videoQualityParams = editReportModel.getVideoQualityParams()) == null || (sourceImportParamsList = videoQualityParams.getSourceImportParamsList()) == null || (sourceStageImportSceneParams = (SourceStageImportSceneParams) CollectionsKt___CollectionsKt.firstOrNull((List) sourceImportParamsList)) == null || (materialPathEdited = sourceStageImportSceneParams.getMaterialPathEdited()) == null) {
                    materialPathEdited = "";
                }
                VideoQualityChangelogReport.LJ(materialPathEdited, newOriginPath, changeFrom, newResourcePath, i, i2, z);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final ICrashReportService provideCrashReportService() {
        return (AVCrashReportServiceImpl) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final IAVMobService provideMobService() {
        return (AVMobServiceImpl) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final ITraceReportService traceReportService() {
        return (TraceReportService) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public final void cancelRecordFirstFrame(String cancelReason) {
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        IPM.LIZ.getClass();
        IPM.LIZIZ("tool_perf_shoot", cancelReason);
    }
}
