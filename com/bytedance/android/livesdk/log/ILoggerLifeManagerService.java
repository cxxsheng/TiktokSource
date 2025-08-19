package com.bytedance.android.livesdk.log;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.Map;

/* loaded from: classes39.dex */
public interface ILoggerLifeManagerService extends ILiveLoggerLifeCycle, ILiveLoggerFilterConfig, IService {
    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    /* synthetic */ Map<Class<?>, ILiveLogFilter<?>> getFakeTempMap();

    /* synthetic */ boolean needDropEventBySampling(String str);
}
