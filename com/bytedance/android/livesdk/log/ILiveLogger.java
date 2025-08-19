package com.bytedance.android.livesdk.log;

import X.InterfaceC2359281HGx;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.Map;

/* loaded from: classes25.dex */
public interface ILiveLogger {
    boolean addSendLogFilter(Object obj, InterfaceC2359281HGx interfaceC2359281HGx);

    ILiveLogFilter getFilter(Class cls);

    Map<Object, InterfaceC2359281HGx> getSendLogFilter();

    <T> void register(Class<? extends T> cls, ILiveLogFilter<? extends T> iLiveLogFilter);

    InterfaceC2359281HGx removeSendLogFilter(Object obj);

    void sendFeedClickLog(int i);

    void sendLog(String str);

    void sendLog(String str, Map<String, String> map, Object... objArr);

    void sendLog(String str, Object... objArr);

    void sendLogAsync(String str, Map<String, String> map, Object... objArr);

    void sendLogNoPrefix(String str, Map<String, String> map, Object... objArr);

    void sendLogTotallyAsync(String str, Map<String, String> map, Object... objArr);

    void sendLogWithPrefixCheck(String str, boolean z, Map<String, String> map, Object... objArr);

    void sendLogWithPrefixCheck(String str, boolean z, boolean z2, Map<String, String> map, Object... objArr);
}
