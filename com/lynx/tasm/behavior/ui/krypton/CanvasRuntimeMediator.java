package com.lynx.tasm.behavior.ui.krypton;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes30.dex */
public class CanvasRuntimeMediator {
    public static Class<?> mCanvasManagerClass;
    public static Constructor<?> mCanvasManagerConstructor;
    public ICanvasManager mICanvasManagerInstance;
    public final WeakReference<LynxContext> mLynxContextWeak;
    public long mNativeRuntimeMediatorWeakPtr;
    public String mTemporaryDirectory;
    public final Map<Class<?>, Object> mCachedServiceMap = new ConcurrentHashMap();
    public volatile boolean mIsCanvasEnvReady = false;
    public final ReadWriteLock mTemporaryDirectoryLock = new ReentrantReadWriteLock(true);
    public final ReadWriteLock mRuntimeMediatorLock = new ReentrantReadWriteLock(true);
    public volatile boolean mHasInitCanvasManager = false;

    private native long nativeCreate();

    private native void nativeNotifyCanvasInitializeSuccess(long j);

    private native void nativeReleaseRuntimeMediatorWeakPtr(long j);

    private native long nativeResetToWeakPtr(long j);

    private void onCanvasEnvPrepared() {
        this.mIsCanvasEnvReady = true;
    }

    public ICanvasManager getCanvasManager() {
        return this.mICanvasManagerInstance;
    }

    private void onAppEnterBackground() {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onAppEnterBackground();
        }
    }

    private void onAppEnterForeground() {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onAppEnterForeground();
        }
    }

    private void onRuntimeDetach() {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onRuntimeDetach();
        }
    }

    public void deInit() {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.deInit();
        }
    }

    public long getNativePtr() {
        return nativeCreate();
    }

    private void setupCanvasFromJS() {
        LLog.i("KryptonCanvasRuntimeMediator", "[Krypton] setupCanvasFromJS");
        setupCanvasEnvInternal();
    }

    public void setupCanvasFromUI() {
        LLog.i("KryptonCanvasRuntimeMediator", "[Krypton] setupCanvasFromUI");
        setupCanvasEnvInternal();
    }

    private void notifyCanvasInitializeSuccess() {
        LLog.i("KryptonCanvasRuntimeMediator", "[Krypton] TriggerCanvasEnvReady to execute cached tasks");
        this.mRuntimeMediatorLock.readLock().lock();
        long j = this.mNativeRuntimeMediatorWeakPtr;
        if (j != 0) {
            nativeNotifyCanvasInitializeSuccess(j);
        }
        this.mRuntimeMediatorLock.readLock().unlock();
    }

    private void onRuntimeMediatorDestroy() {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onRuntimeMediatorDestroy();
            this.mRuntimeMediatorLock.writeLock().lock();
            nativeReleaseRuntimeMediatorWeakPtr(this.mNativeRuntimeMediatorWeakPtr);
            this.mNativeRuntimeMediatorWeakPtr = 0L;
            this.mRuntimeMediatorLock.writeLock().unlock();
        }
    }

    private synchronized void setupCanvasEnvInternal() {
        TraceEvent.beginSection("CanvasRuntimeMediator.setupCanvas");
        if (this.mHasInitCanvasManager) {
            return;
        }
        if (this.mICanvasManagerInstance == null) {
            LLog.i("KryptonCanvasRuntimeMediator", "[Krypton] Create and init canvas manager");
            tryCreateCanvasManager();
            if (initCanvasManager() && !this.mIsCanvasEnvReady) {
                notifyCanvasInitializeSuccess();
            }
        }
        this.mHasInitCanvasManager = true;
        TraceEvent.endSection("CanvasRuntimeMediator.setupCanvas");
    }

    private boolean initCanvasManager() {
        LLog.i("KryptonCanvasRuntimeMediator", "[Krypton] Init CanvasManager, load so and create KryptonApp");
        if (this.mICanvasManagerInstance == null) {
            return false;
        }
        if (!this.mICanvasManagerInstance.init(this.mLynxContextWeak.get())) {
            return false;
        }
        this.mTemporaryDirectoryLock.readLock().lock();
        String str = this.mTemporaryDirectory;
        if (str != null && !str.isEmpty()) {
            this.mICanvasManagerInstance.setTemporaryDirectory(this.mTemporaryDirectory);
        }
        this.mTemporaryDirectoryLock.readLock().unlock();
        for (Map.Entry<Class<?>, Object> entry : this.mCachedServiceMap.entrySet()) {
            this.mICanvasManagerInstance.registerService(entry.getKey(), entry.getValue());
        }
        return true;
    }

    private void tryCreateCanvasManager() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            if (mCanvasManagerClass == null) {
                mCanvasManagerClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.canvas.CanvasManager");
            }
            if (mCanvasManagerConstructor == null) {
                mCanvasManagerConstructor = mCanvasManagerClass.getConstructor(new Class[0]);
            }
            Object objNewInstance = mCanvasManagerConstructor.newInstance(new Object[0]);
            if (objNewInstance instanceof ICanvasManager) {
                LLog.e("KryptonCanvasRuntimeMediator", "[Krypton]  create canvasManager success.");
                this.mICanvasManagerInstance = (ICanvasManager) objNewInstance;
            } else {
                LLog.e("KryptonCanvasRuntimeMediator", "[Krypton]  create canvasManager error");
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]  create canvasManager error");
            sb.append(e.toString());
            LLog.e("KryptonCanvasRuntimeMediator", StringBuilderCache.release(sb));
        }
    }

    private void onRuntimeAttach(long j) {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onNapiEnvReady(j);
        }
    }

    private void onRuntimeCreate(long j) {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onRuntimeMediatorReady(j);
        }
    }

    private void setTaskRunner(long j) {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.setTaskRunner(j);
        }
    }

    public void registerCanvasBehavior(BehaviorRegistry behaviorRegistry) {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.registerCanvasBehavior(behaviorRegistry);
        }
    }

    public void resetNativePtr(long j) {
        this.mNativeRuntimeMediatorWeakPtr = nativeResetToWeakPtr(j);
    }

    private void onRuntimeInit(long j) {
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.onRuntimeInit(j);
        }
        onCanvasEnvPrepared();
    }

    public void setTemporaryDirectory(String str) {
        this.mTemporaryDirectoryLock.writeLock().lock();
        this.mTemporaryDirectory = str;
        this.mTemporaryDirectoryLock.writeLock().unlock();
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.setTemporaryDirectory(str);
        }
    }

    public CanvasRuntimeMediator(LynxContext lynxContext) {
        this.mLynxContextWeak = new WeakReference<>(lynxContext);
    }

    public void registerService(Class<?> cls, Object obj) {
        this.mCachedServiceMap.put(cls, obj);
        ICanvasManager iCanvasManager = this.mICanvasManagerInstance;
        if (iCanvasManager != null) {
            iCanvasManager.registerService(cls, obj);
        }
    }
}
