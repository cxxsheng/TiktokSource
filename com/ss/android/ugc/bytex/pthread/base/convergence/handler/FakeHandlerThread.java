package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

import android.os.HandlerThread;
import android.os.Looper;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.UnifiedHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ReflectHelper;

/* loaded from: classes21.dex */
public class FakeHandlerThread extends HandlerThread {
    public static final Companion Companion = new Companion();
    public static final ThreadLocal<FakeHandlerThread> looperCall = new ThreadLocal<>();

    public static final class Companion {
        public final FakeHandlerThread getStashThread() {
            ThreadLocal<FakeHandlerThread> threadLocal = FakeHandlerThread.looperCall;
            FakeHandlerThread fakeHandlerThread = threadLocal.get();
            threadLocal.remove();
            return fakeHandlerThread;
        }
    }

    public FakeHandlerThread(String str) {
        super(str);
    }

    public FakeHandlerThread(String str, int i) {
        super(str, i);
    }

    private final void updateAliveStatus(boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (isAlive() != z) {
            ReflectHelper.INSTANCE.setFieldLongValue(Thread.class, this, "nativePeer", z ? 1L : 0L);
        }
    }

    @Override // android.os.HandlerThread
    public Looper getLooper() {
        looperCall.set(this);
        return UnifiedHandlerThread.INSTANCE.getLooper();
    }

    @Override // android.os.HandlerThread
    public boolean quit() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        updateAliveStatus(false);
        return false;
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        updateAliveStatus(false);
        return false;
    }

    @Override // java.lang.Thread
    public void start() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        updateAliveStatus(true);
    }
}
