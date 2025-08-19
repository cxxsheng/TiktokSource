package com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.huoshan;

import com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastHSEnableExperiment;

/* loaded from: classes12.dex */
public final class ProjectScreenFlavorServiceImplForHuoshan implements IProjectScreenFlavorService {
    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public boolean canShowMultiDeviceCastEntry() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public boolean canShowCastEntry() {
        return ((Boolean) CastHSEnableExperiment.LIZ.getValue()).booleanValue();
    }
}
