package com.tt.miniapp.cast;

import com.byted.cast.common.source.ServiceInfo;

/* loaded from: classes13.dex */
public interface IOnCastDialogStateChangedListener {
    void onCastDeviceSelected(ServiceInfo serviceInfo);

    void onCastDialogDismiss();

    void onCastDialogShow();

    void onCastError(int i, String str);

    void onCastGuideBtnClicked();
}
