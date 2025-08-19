package com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService;

/* loaded from: classes12.dex */
public final class ProjectScreenFlavorServiceDefaultImpl implements IProjectScreenFlavorService {
    public static volatile ProjectScreenFlavorServiceDefaultImpl LIZ;

    public static ProjectScreenFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (ProjectScreenFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProjectScreenFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public final boolean canShowCastEntry() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.awemepaas_adapt.service.IProjectScreenFlavorService
    public final boolean canShowMultiDeviceCastEntry() {
        return true;
    }
}
