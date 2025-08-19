package com.dragon.reader.lib.interfaces;

/* loaded from: classes43.dex */
public interface ILogDependency {
    void debug(String str, String str2);

    void error(String str, String str2);

    int getLogLevel();

    void info(String str, String str2);

    void warn(String str, String str2);
}
