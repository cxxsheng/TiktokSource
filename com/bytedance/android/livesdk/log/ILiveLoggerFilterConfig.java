package com.bytedance.android.livesdk.log;

import X.InterfaceC2359281HGx;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.Map;

/* loaded from: classes48.dex */
public interface ILiveLoggerFilterConfig {
    boolean addSendLogFilter(Object obj, InterfaceC2359281HGx interfaceC2359281HGx);

    Map<Class<?>, ILiveLogFilter<?>> getFakeTempMap();

    Map<Class<?>, ILiveLogFilter<?>> getMap();

    Map<Object, InterfaceC2359281HGx> getSendLogFilter();

    void initConfig();

    <T> void register(Class<? extends T> cls, ILiveLogFilter<? extends T> iLiveLogFilter);

    InterfaceC2359281HGx removeSendLogFilter(Object obj);

    <T> void unregister(Class<? extends T> cls);
}
