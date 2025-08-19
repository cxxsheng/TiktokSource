package com.bytedance.geckox.logger;

/* loaded from: classes26.dex */
public interface Logger {
    void d(String str, Object... objArr);

    void e(String str, String str2, Throwable th);

    void w(String str, String str2);

    void w(String str, String str2, Throwable th);
}
