package com.oplus.phonemanager.appselfclean.policy;

/* loaded from: classes43.dex */
public interface SelfScanListener {
    void onSafeCleanUpCancel();

    void onSafeCleanUpFinish(long j);

    void onSafeCleanUpStart();

    void onScanCancel(int i);

    void onScanFinish(int i, long j);

    void onScanProgress(String str, long j, int i);

    void onScanStart(int i);
}
