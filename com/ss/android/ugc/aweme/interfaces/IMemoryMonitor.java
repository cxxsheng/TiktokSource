package com.ss.android.ugc.aweme.interfaces;

/* loaded from: classes21.dex */
public interface IMemoryMonitor {

    public enum Type {
        JavaAlloc,
        NativeAlloc,
        JavaAllocGC,
        JavaAllocAnr,
        ViewNumberReporter,
        ViewLeakChecker,
        ViewInfoDumper
    }

    Type start(String str);

    Type startForce(String str, Type type);

    void stop(Type type);
}
