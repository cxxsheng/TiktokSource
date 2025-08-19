package com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.jingxuan;

import com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastJXEnableExperiment;

/* loaded from: classes18.dex */
public final class ProjectScreenFlavorServiceImplForJingxuan implements IProjectScreenFlavorService {
    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public boolean canShowMultiDeviceCastEntry() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public boolean canShowCastEntry() {
        return CastJXEnableExperiment.LIZ();
    }
}
