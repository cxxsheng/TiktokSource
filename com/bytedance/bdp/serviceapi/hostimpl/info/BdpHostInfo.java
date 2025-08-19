package com.bytedance.bdp.serviceapi.hostimpl.info;

import android.util.SparseArray;

/* loaded from: classes4.dex */
public interface BdpHostInfo {
    SparseArray<String> extraInfo();

    String getAppId();

    String getAppName();

    String getChannel();

    String getDeviceId(String str);

    String getDevicePlatform();

    String getFeedbackKey();

    String getFileProvider();

    String getHostAbi();

    long getHostStartUpElapsedRealtime();

    String getInstallId();

    String getOsVersion();

    String getPluginVersion();

    String getShortcutClassName();

    String getUaName();

    String getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    boolean isDebugMode();
}
