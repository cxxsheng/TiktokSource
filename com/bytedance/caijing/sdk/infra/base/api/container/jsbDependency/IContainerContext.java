package com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency;

import java.util.Map;

/* loaded from: classes26.dex */
public interface IContainerContext extends IDependency {
    ContainerName getContaierName();

    String getContainerId();

    ContainerType getContainerType();

    Map<String, String> getReportParams();

    String getSchema();

    Map<String, String> getSecurityHeader();
}
