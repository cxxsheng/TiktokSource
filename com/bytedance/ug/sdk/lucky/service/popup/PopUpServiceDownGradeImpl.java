package com.bytedance.ug.sdk.lucky.service.popup;

import com.bytedance.ug.sdk.lucky.service.popup.PopUpState;

/* loaded from: classes41.dex */
public final class PopUpServiceDownGradeImpl implements IPopUpService {
    @Override // com.bytedance.ug.sdk.lucky.service.popup.IPopUpService
    public final PopUpState checkState() {
        return PopUpState.Unsafe.LIZ;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.popup.IPopUpService
    public final IDialogProxy registerDialog(String str) {
        return new IDialogProxy() { // from class: X.19nP
            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final boolean isShowing() {
                return false;
            }

            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final void onDismiss() {
            }

            @Override // com.bytedance.ug.sdk.lucky.service.popup.IDialogProxy
            public final void onShow() {
            }
        };
    }
}
