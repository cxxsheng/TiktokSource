package com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business;

import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.PrivacyDialogBusinessInnerDefaultService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogManageUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyDialogBusinessService implements IPrivacyDialogBusinessService {
    public static volatile PrivacyDialogBusinessService LIZ;

    public static PrivacyDialogBusinessService LIZLLL() {
        if (LIZ == null) {
            synchronized (PrivacyDialogBusinessService.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyDialogBusinessService();
                }
            }
        }
        return LIZ;
    }

    public static IPrivacyDialogBusinessService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyDialogBusinessService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final boolean enable() {
        if (!(!PrivacyDialogManageUtil.LIZ.getBoolean("shouldShowPrivacyPolicyDialog", true))) {
            PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
            if (PrivacyDialogManager.LJII()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final boolean enableThreeButton() {
        IPrivacyDialogBusinessInnerService iPrivacyDialogBusinessInnerServiceLIZ;
        SharedPreferences sharedPreferences = PrivacyDialogManageUtil.LIZ;
        boolean zEnableThreeButton = false;
        try {
            ALog.i("PrivacyDialogManageUtil", String.valueOf(false));
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogBusinessInnerService.class, false);
            if (serviceFromMap != null) {
                iPrivacyDialogBusinessInnerServiceLIZ = (IPrivacyDialogBusinessInnerService) serviceFromMap;
            } else {
                iPrivacyDialogBusinessInnerServiceLIZ = PrivacyDialogBusinessInnerDefaultService.LIZ();
            }
            zEnableThreeButton = iPrivacyDialogBusinessInnerServiceLIZ.enableThreeButton();
            return zEnableThreeButton;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.privacydialog.uti.PrivacyDialogManageUtil", "enableThreeButton", "java/lang/Exception", ProfileManager.VERSION);
            return zEnableThreeButton;
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final void LIZIZ(InterfaceC833600WgF component) {
        Intrinsics.checkNotNullParameter(component, "component");
        synchronized (PrivacyDialogManager.LIZ) {
            PrivacyDialogManager.LJIJI(component, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final Dialog LIZ(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PrivacyDialogManager.LIZ.LJIL(context, interfaceC833600WgF);
    }
}
