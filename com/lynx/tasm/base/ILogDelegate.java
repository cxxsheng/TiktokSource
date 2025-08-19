package com.lynx.tasm.base;

/* loaded from: classes26.dex */
public interface ILogDelegate {
    void d(String str, String str2);

    void e(String str, String str2);

    int getMinimumLoggingLevel();

    void i(String str, String str2);

    boolean isLoggable(int i);

    boolean isLoggable(LogSource logSource, int i);

    void k(String str, String str2);

    void log(int i, String str, String str2);

    void setMinimumLoggingLevel(int i);

    int type();

    void v(String str, String str2);

    void w(String str, String str2);
}
