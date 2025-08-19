package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.app.Activity;
import android.view.ViewGroup;

/* loaded from: classes35.dex */
public interface INfcRootAbility {
    void finishRootPage();

    Activity getActivity();

    NfcLaunchData getLaunchData();

    ViewGroup getRootView();

    void setTranslucent();
}
