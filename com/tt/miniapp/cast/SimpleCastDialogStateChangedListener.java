package com.tt.miniapp.cast;

import com.byted.cast.common.source.ServiceInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class SimpleCastDialogStateChangedListener implements IOnCastDialogStateChangedListener {
    @Override // com.tt.miniapp.cast.IOnCastDialogStateChangedListener
    public void onCastDeviceSelected(ServiceInfo serviceInfo) {
    }

    @Override // com.tt.miniapp.cast.IOnCastDialogStateChangedListener
    public void onCastDialogDismiss() {
    }

    @Override // com.tt.miniapp.cast.IOnCastDialogStateChangedListener
    public void onCastDialogShow() {
    }

    @Override // com.tt.miniapp.cast.IOnCastDialogStateChangedListener
    public void onCastError(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    @Override // com.tt.miniapp.cast.IOnCastDialogStateChangedListener
    public void onCastGuideBtnClicked() {
    }
}
