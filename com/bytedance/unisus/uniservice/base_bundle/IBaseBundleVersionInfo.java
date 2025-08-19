package com.bytedance.unisus.uniservice.base_bundle;

/* loaded from: classes4.dex */
public interface IBaseBundleVersionInfo {
    String getAnnieUpdateVersionStr();

    long getDownloadFinishTime();

    long getDownloadStartTime();

    String getExternalVersionStr();

    long getUpdateVersionInt();

    String getUpdateVersionStr();

    boolean isUrgent();
}
