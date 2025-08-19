package com.bytedance.apm.core;

import java.util.Map;

/* loaded from: classes21.dex */
public interface IDynamicParams {
    Map<String, String> getCommonParams();

    String getSessionId();

    long getUid();
}
