package com.bytedance.im.core.report;

import com.bytedance.im.core.model.Conversation;

/* loaded from: classes37.dex */
public interface IIMPerfMonitor {
    void l0(String str, String str2, String str3);

    void monitorBadgeCountInvalid(Conversation conversation);

    void monitorDBDowngrade(int i, int i2);

    void monitorInterceptInsertConv(Throwable th, String str);

    void monitorLocalExtError(String str, Throwable th);

    void s0(long j, String str);
}
