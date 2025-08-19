package com.bytedance.sysoptimizer;

/* loaded from: classes21.dex */
public interface ExceptionCatcher {
    boolean analysis(Throwable th);

    boolean registerCondition();
}
