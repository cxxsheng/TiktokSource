package com.dragon.reader.lib.interfaces;

import java.util.List;

/* loaded from: classes43.dex */
public interface IReaderDependency {
    int getAppId();

    String getChannelName();

    List<String> getConfigUrl();

    String getDeviceId();

    List<String> getReportUrl();

    int getUpdateVersionCode();
}
