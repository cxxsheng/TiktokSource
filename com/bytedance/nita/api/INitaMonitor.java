package com.bytedance.nita.api;

import android.content.Context;

/* loaded from: classes47.dex */
public interface INitaMonitor {
    void inflateError(INitaView iNitaView, int i, Exception exc, Context context);

    void logAcquireViewTime(long j, INitaView iNitaView, int i, boolean z, boolean z2, Context context);

    void logCacheChange(String str, int i, String str2, int i2);

    void logInflateTime(long j, INitaView iNitaView, int i, Context context);

    void logInflateTime(long j, INitaView iNitaView, int i, Context context, String str);

    void logPreCreateTimeCost(long j, INitaView iNitaView, int i, Context context);
}
