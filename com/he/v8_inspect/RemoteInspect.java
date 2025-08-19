package com.he.v8_inspect;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes4.dex */
public class RemoteInspect {
    public boolean mAttached;
    public Delegate mDelegate;
    public long mNative;

    public interface Delegate {
        Handler getHandler();

        void send(String str);
    }

    private native long nativeConnect();

    public static native boolean nativeDispatch(long j, String str);

    public static native void nativeDispose(long j);

    public void dispose() {
        long j = this.mNative;
        this.mNative = 0L;
        if (j != 0) {
            nativeDispose(j);
        }
    }

    public void forceFlushDispachedMessages() {
        long j = this.mNative;
        if (j != 0) {
            nativeDispatch(j, null);
        }
    }

    public boolean connect() {
        if (this.mNative == 0) {
            this.mNative = nativeConnect();
        }
        if (this.mNative != 0) {
            return true;
        }
        return false;
    }

    public void disconnect() {
        if (this.mAttached) {
            this.mAttached = false;
            dispatch("{\"id\":1,\"method\":\"Debugger.disable\"}");
            dispatch("{\"id\":2,\"method\":\"Runtime.disable\"}");
            dispatch("{\"id\":3,\"method\":\"Profiler.disable\"}");
        }
    }

    public RemoteInspect(Delegate delegate) {
        this.mDelegate = delegate;
    }

    public void send(String str) {
        this.mDelegate.send(str);
    }

    public void dispatch(String str) {
        if (this.mNative != 0) {
            if (!this.mAttached && str.contains("\"method\":\"Debugger.enable\"")) {
                this.mAttached = true;
            }
            if (nativeDispatch(this.mNative, str)) {
                this.mDelegate.getHandler().post(new Runnable() { // from class: com.he.v8_inspect.RemoteInspect.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        RemoteInspect.nativeDispatch(RemoteInspect.this.mNative, null);
                    }
                });
            }
        }
    }
}
