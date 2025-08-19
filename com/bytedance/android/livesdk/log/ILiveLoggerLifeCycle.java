package com.bytedance.android.livesdk.log;

import java.util.Map;

/* loaded from: classes48.dex */
public interface ILiveLoggerLifeCycle {
    void afterExecuteLogFilter();

    void afterSendAppLog(String str, Map<String, String> map);

    void beforeExecuteLogFilter(Map<String, String> map);

    void beforeSendAppLog(String str, Map<String, String> map);

    String onChangeEventName(boolean z, String str);

    void onExecuteLogFilter(Map<String, String> map, Map<String, String> map2, Object... objArr);

    void onSendAppLog(String str, Map<String, String> map);
}
