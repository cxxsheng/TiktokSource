package com.tt.miniapp.cast;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class SimpleCastManagerDialogStateChangedListener implements IOnCastDevicesDialogStateChangedListener {
    @Override // com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
    public void onCastDevicesSelected(CastInfo castInfo) {
        Intrinsics.checkNotNullParameter(castInfo, "castInfo");
    }

    @Override // com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
    public void onDialogDismiss(boolean z) {
    }

    @Override // com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
    public void onDialogShow() {
    }
}
