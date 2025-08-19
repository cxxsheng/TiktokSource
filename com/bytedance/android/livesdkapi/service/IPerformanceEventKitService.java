package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdkapi.service.IPerformanceEventKitService")
/* loaded from: classes25.dex */
public interface IPerformanceEventKitService extends IService {
    void trigger(String str, Object obj);
}
