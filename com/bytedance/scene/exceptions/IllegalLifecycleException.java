package com.bytedance.scene.exceptions;

/* loaded from: classes30.dex */
public final class IllegalLifecycleException extends RuntimeException {
    public IllegalLifecycleException(Throwable th) {
        super(th);
    }

    public IllegalLifecycleException(String str) {
        super(str);
    }

    public IllegalLifecycleException(String str, Throwable th) {
        super(str, th);
    }
}
