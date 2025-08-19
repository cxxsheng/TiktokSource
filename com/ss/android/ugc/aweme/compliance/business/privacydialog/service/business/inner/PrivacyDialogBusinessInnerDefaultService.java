package com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;

/* loaded from: classes50.dex */
public final class PrivacyDialogBusinessInnerDefaultService implements IPrivacyDialogBusinessInnerService {
    public static volatile PrivacyDialogBusinessInnerDefaultService LIZ;

    public static PrivacyDialogBusinessInnerDefaultService LIZ() {
        if (LIZ == null) {
            synchronized (PrivacyDialogBusinessInnerDefaultService.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyDialogBusinessInnerDefaultService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService
    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "enable_privacy_dialog_new", ClientExpManager.enable_privacy_dialog_new());
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService
    public final boolean enableThreeButton() {
        return ABManager.getInstance().getBooleanValue(true, "enable_privacy_dialog_three_button", ClientExpManager.enable_privacy_dialog_three_button());
    }
}
