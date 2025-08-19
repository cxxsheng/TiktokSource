package com.ttnet.org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ttnet.org.chromium.base.ThreadUtils;
import com.ttnet.org.chromium.base.lifetime.DestroyChecker;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class UnownedUserDataHost {
    public final DestroyChecker mDestroyChecker;
    public Handler mHandler;
    public final ThreadUtils.ThreadChecker mThreadChecker;
    public HashMap<UnownedUserDataKey<?>, WeakReference<? extends UnownedUserData>> mUnownedUserDataMap;

    public boolean isDestroyed() {
        return this.mDestroyChecker.isDestroyed();
    }

    private void checkState() {
        this.mThreadChecker.assertOnValidThread();
        this.mDestroyChecker.checkNotDestroyed();
    }

    public static Looper retrieveNonNullLooperOrThrow() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            return looperMyLooper;
        }
        throw new IllegalStateException();
    }

    public int getMapSize() {
        checkState();
        return this.mUnownedUserDataMap.size();
    }

    public UnownedUserDataHost() {
        TransmitHandler transmitHandler = new TransmitHandler(retrieveNonNullLooperOrThrow());
        QmiHandler.setName2(transmitHandler, "UnownedUserDataHost_<init>");
        this(transmitHandler);
    }

    public void destroy() {
        this.mThreadChecker.assertOnValidThread();
        if (this.mDestroyChecker.isDestroyed()) {
            return;
        }
        Iterator it = new HashSet(this.mUnownedUserDataMap.keySet()).iterator();
        while (it.hasNext()) {
            ((UnownedUserDataKey) it.next()).detachFromHost(this);
        }
        this.mUnownedUserDataMap = null;
        this.mHandler = null;
        this.mDestroyChecker.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$remove$0(UnownedUserData unownedUserData) {
        unownedUserData.onDetachedFromHost(this);
    }

    public UnownedUserDataHost(Handler handler) {
        this.mThreadChecker = new ThreadUtils.ThreadChecker();
        this.mDestroyChecker = new DestroyChecker();
        this.mUnownedUserDataMap = new HashMap<>();
        this.mHandler = handler;
    }

    public <T extends UnownedUserData> T get(UnownedUserDataKey<T> unownedUserDataKey) {
        checkState();
        WeakReference<? extends UnownedUserData> weakReference = this.mUnownedUserDataMap.get(unownedUserDataKey);
        if (weakReference == null) {
            return null;
        }
        UnownedUserData unownedUserData = weakReference.get();
        if (unownedUserData == null) {
            unownedUserDataKey.detachFromHost(this);
            return null;
        }
        return unownedUserDataKey.getValueClass().cast(unownedUserData);
    }

    public <T extends UnownedUserData> void remove(UnownedUserDataKey<T> unownedUserDataKey) {
        final UnownedUserData unownedUserData;
        checkState();
        WeakReference<? extends UnownedUserData> weakReferenceRemove = this.mUnownedUserDataMap.remove(unownedUserDataKey);
        if (weakReferenceRemove != null && (unownedUserData = weakReferenceRemove.get()) != null && unownedUserData.informOnDetachmentFromHost()) {
            this.mHandler.post(new Runnable() { // from class: X.0HKF
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$remove$0(unownedUserData);
                }
            });
        }
    }

    public <T extends UnownedUserData> void set(UnownedUserDataKey<T> unownedUserDataKey, T t2) {
        checkState();
        if (this.mUnownedUserDataMap.containsKey(unownedUserDataKey) && !t2.equals(get(unownedUserDataKey))) {
            unownedUserDataKey.detachFromHost(this);
        }
        this.mUnownedUserDataMap.put(unownedUserDataKey, new WeakReference<>(t2));
    }
}
