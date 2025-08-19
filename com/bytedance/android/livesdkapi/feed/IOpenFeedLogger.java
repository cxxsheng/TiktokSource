package com.bytedance.android.livesdkapi.feed;

import X.C0AOG;
import X.C499940JcL;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes5.dex */
public interface IOpenFeedLogger {
    @Deprecated(message = "建议使用logShow(openRoom: OpenRoom, enterParams: EnterParams, extra: Map<String, String>?)")
    void logShow(C0AOG c0aog);

    void logShow(C0AOG c0aog, C499940JcL c499940JcL, Map<String, String> map);

    @Deprecated(message = "建议使用logWindowDuration(openRoom: OpenRoom, duration: Long, enterParams: EnterParams, extra:Map<String, String>?)")
    void logWindowDuration(C0AOG c0aog, long j);

    void logWindowDuration(C0AOG c0aog, long j, C499940JcL c499940JcL, Map<String, String> map);
}
