package com.ss.android.ugc.aweme.im.service;

import com.bytedance.im.core.model.metrics.TraceLog;

/* loaded from: classes31.dex */
public interface DmtSameLogicProxy {
    void postAllUnreadCount(int i, int i2, int i3, TraceLog traceLog);

    void postStrangerDot(int i);

    void postUnreadCount(int i, String str, TraceLog traceLog);

    void postUnreadDot(int i, String str, TraceLog traceLog);

    void strangerMarkRead(String str);
}
