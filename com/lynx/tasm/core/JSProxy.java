package com.lynx.tasm.core;

import X.InterfaceC2292721Ehv;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.JSModule;
import com.lynx.jsbridge.RuntimeLifecycleListenerDelegate;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes46.dex */
public class JSProxy {
    public boolean hasReport;
    public long mArgsId;
    public HashMap<Long, Object> mArgsMap;
    public final WeakReference<LynxContext> mContext;
    public final String mJSGroupThreadName;
    public final ReadWriteLock mLock;
    public long mNativePtr;
    public long mRuntimeId;

    private native void nativeAddLifecycleListener(long j, RuntimeLifecycleListenerDelegate runtimeLifecycleListenerDelegate);

    private native void nativeCallIntersectionObserver(long j, int i, int i2, long j2);

    private native void nativeCallJSApiCallbackWithValue(long j, int i, long j2);

    private native void nativeCallJSFunction(long j, String str, String str2, long j2);

    private native long nativeCreate(long j, String str);

    private native long nativeCreateWithRuntimeActor(long j, String str);

    private native void nativeDestroy(long j, String str);

    public static native void nativeEvaluateScript(long j, String str, byte[] bArr, int i);

    public static native void nativeRejectDynamicComponentLoad(long j, String str, int i, int i2, String str2);

    public static native void nativeRunOnJSThread(long j, Runnable runnable);

    public long getRuntimeId() {
        return this.mRuntimeId;
    }

    public void destroy() {
        this.mLock.writeLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeDestroy(j, this.mJSGroupThreadName);
            this.mNativePtr = 0L;
        }
        this.mArgsMap.clear();
        this.mLock.writeLock().unlock();
    }

    private void setRuntimeId(long j) {
        this.mRuntimeId = j;
    }

    public JSModule getJSModule(String str) {
        return new JSModule(str, this);
    }

    private long putArgs(Object obj) {
        HashMap<Long, Object> map = this.mArgsMap;
        long j = this.mArgsId + 1;
        this.mArgsId = j;
        map.put(Long.valueOf(j), obj);
        return this.mArgsId;
    }

    public void runOnJSThread(Runnable runnable) {
        this.mLock.readLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeRunOnJSThread(j, runnable);
        }
        this.mLock.readLock().unlock();
    }

    private Object getArgs(long j) {
        this.mLock.writeLock().lock();
        try {
            return this.mArgsMap.remove(Long.valueOf(j));
        } finally {
            this.mLock.writeLock().unlock();
        }
    }

    public void addLifecycleListener(InterfaceC2292721Ehv interfaceC2292721Ehv) {
        if (interfaceC2292721Ehv == null) {
            LLog.w("JSProxy", "add a null lifecycle listener.");
            return;
        }
        RuntimeLifecycleListenerDelegate runtimeLifecycleListenerDelegate = new RuntimeLifecycleListenerDelegate(this.mContext, interfaceC2292721Ehv);
        this.mLock.readLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeAddLifecycleListener(j, runtimeLifecycleListenerDelegate);
        }
        this.mLock.readLock().unlock();
    }

    public JSProxy(LynxBackgroundRuntime lynxBackgroundRuntime, String str) {
        this.mLock = new ReentrantReadWriteLock();
        this.mArgsId = 0L;
        this.mArgsMap = new HashMap<>();
        this.hasReport = false;
        this.mContext = new WeakReference<>(null);
        this.mJSGroupThreadName = str;
        this.mNativePtr = nativeCreateWithRuntimeActor(lynxBackgroundRuntime.getNativePtr(), str);
    }

    private void checkArgsCount(int i, String str) {
        WeakReference<LynxContext> weakReference;
        if (!this.hasReport && i > 200 && (weakReference = this.mContext) != null) {
            this.hasReport = true;
            LynxContext lynxContext = weakReference.get();
            if (lynxContext != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Calling [");
                sb.append(str);
                sb.append("] too frequently.This may cause OOM issues.");
                lynxContext.handleLynxError(new LynxError(20201, StringBuilderCache.release(sb)));
            }
        }
    }

    public void callJSApiCallbackWithValue(int i, JavaOnlyMap javaOnlyMap) {
        this.mLock.writeLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeCallJSApiCallbackWithValue(j, i, putArgs(javaOnlyMap));
        }
        int size = this.mArgsMap.size();
        this.mLock.writeLock().unlock();
        checkArgsCount(size, "callJSApiCallbackWithValue");
    }

    public void evaluateScript(String str, byte[] bArr, int i) {
        this.mLock.readLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeEvaluateScript(j, str, bArr, i);
        }
        this.mLock.readLock().unlock();
    }

    public void callIntersectionObserver(int i, int i2, JavaOnlyMap javaOnlyMap) {
        this.mLock.writeLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeCallIntersectionObserver(j, i, i2, putArgs(javaOnlyMap));
        }
        int size = this.mArgsMap.size();
        this.mLock.writeLock().unlock();
        checkArgsCount(size, "callIntersectionObserver");
    }

    public JSProxy(long j, WeakReference<LynxContext> weakReference, String str) {
        this.mLock = new ReentrantReadWriteLock();
        this.mArgsId = 0L;
        this.mArgsMap = new HashMap<>();
        this.hasReport = false;
        this.mContext = weakReference;
        this.mJSGroupThreadName = str;
        this.mNativePtr = nativeCreate(j, str);
    }

    public void callFunction(String str, String str2, JavaOnlyArray javaOnlyArray) {
        this.mLock.writeLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeCallJSFunction(j, str, str2, putArgs(javaOnlyArray));
        }
        int size = this.mArgsMap.size();
        this.mLock.writeLock().unlock();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callFunction:");
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        checkArgsCount(size, StringBuilderCache.release(sb));
    }

    public void rejectDynamicComponentLoad(String str, int i, int i2, String str2) {
        this.mLock.readLock().lock();
        long j = this.mNativePtr;
        if (j != 0) {
            nativeRejectDynamicComponentLoad(j, str, i, i2, str2);
        }
        this.mLock.readLock().unlock();
    }
}
