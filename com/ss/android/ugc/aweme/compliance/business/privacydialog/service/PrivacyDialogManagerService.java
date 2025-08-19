package com.ss.android.ugc.aweme.compliance.business.privacydialog.service;

import android.app.Dialog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyDialogManagerService implements IPrivacyDialogManagerService {
    public static volatile PrivacyDialogManagerService LIZ;

    public static PrivacyDialogManagerService LJI() {
        if (LIZ == null) {
            synchronized (PrivacyDialogManagerService.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyDialogManagerService();
                }
            }
        }
        return LIZ;
    }

    public static IPrivacyDialogManagerService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogManagerService.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyDialogManagerService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService
    public final void LIZJ(Dialog dialog) {
        PrivacyDialogManager.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService
    public final void LIZLLL(Dialog dialog) {
        PrivacyDialogManager.LIZ.LJFF(dialog);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService
    public final void LJ(Dialog dialog) {
        PrivacyDialogManager.LIZ.LJ(dialog);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService
    public final void LIZIZ(Dialog dialog, int i) {
        PrivacyDialogManager.LIZ.LIZJ(dialog, i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService
    public final void LIZ(Dialog dialog, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        PrivacyDialogManager.LIZ.LIZLLL(dialog, type);
    }
}
