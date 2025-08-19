package com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt;

/* loaded from: classes12.dex */
public final class DefaultGuideManagerDialogFlavorService implements IGuideManagerDialogFlavorAdaptService {
    public static volatile DefaultGuideManagerDialogFlavorService LIZ;

    public static DefaultGuideManagerDialogFlavorService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultGuideManagerDialogFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultGuideManagerDialogFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt.IGuideManagerDialogFlavorAdaptService
    public final boolean enableLoadPluginInRestoreCheckPointDialog() {
        return true;
    }
}
