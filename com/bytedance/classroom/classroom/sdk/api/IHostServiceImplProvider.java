package com.bytedance.classroom.classroom.sdk.api;

import com.bytedance.classroom.sdk.platform.spi.ServiceFinder;

@ServiceFinder(serviceName = "com.bytedance.classroom.classroom.sdk.HostServiceImplProvider")
/* loaded from: classes17.dex */
public interface IHostServiceImplProvider {
    String getServiceName();
}
