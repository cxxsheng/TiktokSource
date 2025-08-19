package com.ss.android.ugc.aweme.miniapp_api.listener;

/* loaded from: classes47.dex */
public interface PluginInstallCallback {
    void onCancel(String str, boolean z, int i);

    void onFailed(String str, boolean z, int i);

    void onFailedWithMessage(String str, boolean z, int i, Throwable th);

    void onSuccess(String str, boolean z);
}
