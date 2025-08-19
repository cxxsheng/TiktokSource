package com.bytedance.ies.xbridge.base.runtime.depend;

import java.util.Map;

/* loaded from: classes21.dex */
public interface IHostNetworkDepend {
    XIRetrofit createRetrofit(String str, boolean z);

    Map<String, Object> getAPIParams();
}
