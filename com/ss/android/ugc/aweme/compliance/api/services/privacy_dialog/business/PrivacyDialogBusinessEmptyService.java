package com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business;

import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PrivacyDialogBusinessEmptyService implements IPrivacyDialogBusinessService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final Dialog LIZ(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final void LIZIZ(InterfaceC833600WgF component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final boolean enable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService
    public final boolean enableThreeButton() {
        return false;
    }
}
