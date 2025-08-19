package com.oplus.phonemanager.appselfclean.policy;

import java.util.Map;

/* loaded from: classes42.dex */
public abstract class AbstractAppSelfClean {
    public abstract void cancelSafeCleanUp();

    public abstract void cancelScan(int i);

    public abstract String getAction();

    public abstract boolean isSupport();

    public abstract void onEvent(Map<String, String> map);

    public abstract void safeCleanUp();

    public abstract void scan(int i, SelfScanListener selfScanListener);
}
