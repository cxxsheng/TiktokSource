package com.bytedance.ttcjpaysdk.code.common.api;

import android.content.Context;

/* loaded from: classes44.dex */
public interface ISchemeAbility {

    public interface OpenResultCallback {
        void onResult(boolean z);
    }

    boolean canOpen(String str);

    void openScheme(Context context, SchemeParams schemeParams, OpenResultCallback openResultCallback);
}
