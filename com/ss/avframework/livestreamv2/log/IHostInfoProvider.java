package com.ss.avframework.livestreamv2.log;

import java.util.Map;

/* loaded from: classes8.dex */
public interface IHostInfoProvider {

    public enum InfoType {
        COMMON_PARAMS,
        PERFORMANCE_PARAMS
    }

    Map<String, Object> get(InfoType infoType);
}
