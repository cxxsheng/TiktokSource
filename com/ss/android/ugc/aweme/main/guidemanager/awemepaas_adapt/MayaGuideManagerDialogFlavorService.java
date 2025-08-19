package com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt;

/* loaded from: classes12.dex */
public final class MayaGuideManagerDialogFlavorService implements IGuideManagerDialogFlavorAdaptService {
    @Override // com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt.IGuideManagerDialogFlavorAdaptService
    public boolean enableLoadPluginInRestoreCheckPointDialog() {
        return ((Boolean) EnableDraftCheckPointForMaya.LIZ.getValue()).booleanValue();
    }
}
