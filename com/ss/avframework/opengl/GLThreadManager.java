package com.ss.avframework.opengl;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES10;
import android.os.Handler;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class GLThreadManager {
    public static boolean forceUseRealGLVersion = false;
    public static long mDefaultNativeEGLContext = 0;
    public static int realGlVersion = 0;
    public static boolean sFencClientSync = false;
    public static boolean sForceFence = false;
    public static boolean sForceFinish = true;
    public static GLThreadManager sGLThreadManager = null;
    public static int sGLVersion = 2;
    public static String sGPUGLVersion = "";
    public static String sGPURender = "";
    public static String sGPUVendor = "";
    public static boolean sNeedFinish;
    public static EGLContext sSharedEGLContext;
    public EGLContext mEGLContext;
    public ArrayList<String> mGlFinishDeviceList;
    public Handler mHandler;
    public int[] mEGLVersion = {0, 0};
    public AtomicInteger mInteger = new AtomicInteger(1);

    public static native void nativeFixTextureDrawerCrash(boolean z);

    public static native boolean nativeIsEnableGlobalGlContextMutex();

    public static native void nativeLockGlShareContext();

    public static native void nativeSetDefaultSharedContextHandler(long j);

    public static native void nativeSetEnableGlobalGlContextMutex(boolean z);

    public static native void nativeSetForceFence(boolean z, boolean z2);

    public static native void nativeSetForceFinish(boolean z);

    public static native void nativeUnLockGlShareContext();

    public static String getGPUGLVersoin() {
        return sGPUGLVersion;
    }

    public static String getGPURender() {
        return sGPURender;
    }

    public static String getGPUVendor() {
        return sGPUVendor;
    }

    public static long getNativeEGLContext() {
        return mDefaultNativeEGLContext;
    }

    public static boolean isEnableForceGLFence() {
        return sForceFence;
    }

    public static boolean isEnableForceGLFinish() {
        return sForceFinish;
    }

    public static void lockSharedGLContext() {
        nativeLockGlShareContext();
    }

    public static void unlockSharedGLContext() {
        nativeUnLockGlShareContext();
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public static int getConfigGLVersion() {
        return getConfigGLVersion(false);
    }

    public static EGLContext getEGLContext() {
        return get().mEGLContext;
    }

    public static int[] getEGLVersion() {
        return get().mEGLVersion;
    }

    public static Handler getMainGlHandle() {
        return get().mHandler;
    }

    public static boolean isEnableGlobalGlContextMutex() {
        return nativeIsEnableGlobalGlContextMutex();
    }

    public static GLThreadManager get() {
        GLThreadManager gLThreadManager = get(sSharedEGLContext, getConfigGLVersion());
        sSharedEGLContext = null;
        return gLThreadManager;
    }

    public static boolean isNeedFinish() {
        if (!sForceFinish && !sNeedFinish) {
            return false;
        }
        return true;
    }

    public void fillGPUDescription() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLThreadManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    GLThreadManager.sGPUGLVersion = GLES10.glGetString(7938);
                    GLThreadManager.sGPURender = GLES10.glGetString(7937);
                    GLThreadManager.sGPUVendor = GLES10.glGetString(7936);
                    GLThreadManager.sNeedFinish = GLThreadManager.this.isContainVendoOnBlackList(GLThreadManager.sGPURender);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.ope44.GLThreadManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    AVLog.ioe("GLThreadManager", th.getMessage(), th);
                }
                AVLog.ioi("GLThreadManager", "GPU version: " + GLThreadManager.sGPUGLVersion);
                AVLog.ioi("GLThreadManager", "GPU Render: " + GLThreadManager.sGPURender);
                AVLog.ioi("GLThreadManager", "GPU Vendor: " + GLThreadManager.sGPUVendor);
                AVLog.ioi("GLThreadManager", "GPU render with finish: " + GLThreadManager.isNeedFinish());
                AVLog.ioi("GLThreadManager", "GPU render with global mutex: " + GLThreadManager.isEnableGlobalGlContextMutex());
            }
        });
    }

    public class MainGlThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public Handler getHandler() {
            Looper looper = getLooper();
            GLThreadManager gLThreadManager = GLThreadManager.this;
            if (gLThreadManager.mHandler == null && looper != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler, "GLThreadManager$MainGlThread_getHandler");
                gLThreadManager.mHandler = transmitHandler;
            }
            return GLThreadManager.this.mHandler;
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread ");
            sb.append(getName());
            sb.append(" is runing...");
            AVLog.ioi("GLThreadManager", StringBuilderCache.release(sb));
            super.run();
            GlUtil.nativeDetachThreadToOpenGl();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("thread ");
            sb2.append(getName());
            sb2.append(" is exit.");
            AVLog.ioi("GLThreadManager", StringBuilderCache.release(sb2));
            GLTracer.removeTraceStack();
        }

        public MainGlThread(String str) {
            super(str);
            GLTracer.traceStack(this);
        }
    }

    public static synchronized void dispose() {
        AVLog.iow("GLThreadManager", "GLThreadManager dispose");
        GLThreadManager gLThreadManager = sGLThreadManager;
        if (gLThreadManager != null) {
            gLThreadManager.decrementRef();
        }
    }

    private void initNeedGlFinishDeviceList() {
        ArrayList<String> arrayList = new ArrayList<>();
        this.mGlFinishDeviceList = arrayList;
        arrayList.add("Adreno (TM) 506");
        this.mGlFinishDeviceList.add("Mali-T860");
    }

    public void addRef() {
        int iIncrementAndGet = this.mInteger.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRef ");
        sb.append(iIncrementAndGet);
        AVLog.iow("GLThreadManager", StringBuilderCache.release(sb));
    }

    public void decrementRef() {
        Looper looper;
        int iDecrementAndGet = this.mInteger.decrementAndGet();
        if (iDecrementAndGet < 1) {
            AVLog.iow("GLThreadManager", "Release GLManager ...");
            Handler handler = this.mHandler;
            if (handler != null && (looper = handler.getLooper()) != null) {
                sGLThreadManager = null;
                ThreadMethodProxy.quitSafely(looper);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decrementRef ");
        sb.append(iDecrementAndGet);
        AVLog.iow("GLThreadManager", StringBuilderCache.release(sb));
    }

    public static void setForceUseRealGLVersion(boolean z) {
        forceUseRealGLVersion = z;
    }

    public static void setGLVersion(int i) {
        sGLVersion = i;
    }

    public static void enableForceGLFinish(boolean z) {
        sForceFinish = z;
        nativeSetForceFinish(z);
    }

    public static long toNativeEGLContext(EGLContext eGLContext) {
        if (eGLContext != null) {
            return eGLContext.getNativeHandle();
        }
        return 0L;
    }

    public static void enableFixTextureDrawerCrash(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fix TextureDrawer crash: ");
        sb.append(z);
        AVLog.iod("GLThreadManager", StringBuilderCache.release(sb));
        nativeFixTextureDrawerCrash(z);
    }

    public static void enableGlobalGlContextMutex(boolean z) {
        nativeSetEnableGlobalGlContextMutex(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Using global mutex ");
        sb.append(isEnableGlobalGlContextMutex());
        AVLog.iod("GLThreadManager", StringBuilderCache.release(sb));
    }

    public static synchronized void addRefWithEnableAutoGlRecycler(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GLThreadManager start by LiveCore, current instance is ");
        sb.append(sGLThreadManager);
        AVLog.iow("GLThreadManager", StringBuilderCache.release(sb));
        GLThreadManager gLThreadManager = sGLThreadManager;
        if (gLThreadManager != null) {
            gLThreadManager.addRef();
        }
    }

    public static int getConfigGLVersion(boolean z) {
        if (forceUseRealGLVersion) {
            if (z && (ThreadMethodProxy.currentThread() instanceof GLThread)) {
                get().refreshGlVersion(EGL14.eglGetCurrentContext());
            }
            int i = realGlVersion;
            if (i != 0 && i != sGLVersion) {
                return i;
            }
        }
        return sGLVersion;
    }

    public static void setSharedEGLContext(EGLContext eGLContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSharedEGLContext ");
        sb.append(eGLContext);
        sb.append(", call stack:\n");
        sb.append(Log.getStackTraceString(new Throwable()));
        AVLog.iow("GLThreadManager", StringBuilderCache.release(sb));
        sSharedEGLContext = eGLContext;
    }

    public boolean isContainVendoOnBlackList(String str) {
        ArrayList<String> arrayList = this.mGlFinishDeviceList;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it = this.mGlFinishDeviceList.iterator();
            while (it.hasNext()) {
                if (it.next().equals(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void refreshGlVersion(EGLContext eGLContext) {
        int[] iArr = {0, 0};
        if (eGLContext != null) {
            EGL14.eglQueryContext(EGL14.eglGetCurrentDisplay(), eGLContext, 12440, iArr, 0);
            this.mEGLVersion = iArr;
            if (forceUseRealGLVersion) {
                realGlVersion = iArr[0];
            }
        }
    }

    public GLThreadManager(EGLContext eGLContext, int i) {
        MediaEngineFactory.loadLibrary();
        initNeedGlFinishDeviceList();
        setupSharedOpenGlContext(eGLContext, i);
    }

    public static void enableForceGLFence(boolean z, boolean z2) {
        sForceFence = z;
        sFencClientSync = z2;
        nativeSetForceFence(z, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableForceGLFence:");
        sb.append(z);
        sb.append(" , with clientsync:");
        sb.append(z2);
        AVLog.iow("GLThreadManager", StringBuilderCache.release(sb));
    }

    public static GLThreadManager get(EGLContext eGLContext, int i) {
        if (sGLThreadManager == null) {
            synchronized (GLThreadManager.class) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (sGLThreadManager == null) {
                    sGLThreadManager = new GLThreadManager(eGLContext, i);
                } else if (eGLContext != null) {
                    AVLog.iow("GLThreadManager", "OpenGl env already init and ignore shared context");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Create GLThreadManager with context ");
                sb.append(eGLContext);
                sb.append(", cost time ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(" ms. call stack: \n");
                sb.append(Log.getStackTraceString(new Throwable()));
                AVLog.ioi("GLThreadManager", StringBuilderCache.release(sb));
            }
        }
        return sGLThreadManager;
    }

    private void setupSharedOpenGlContext(EGLContext eGLContext, final int i) {
        final int[] iArr = {0};
        MainGlThread mainGlThread = new MainGlThread("LSOpenGlMgrThread");
        ThreadMethodProxy.start(mainGlThread);
        Handler handler = mainGlThread.getHandler();
        this.mHandler = handler;
        if (handler != null) {
            final long nativeEGLContext = toNativeEGLContext(eGLContext);
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.opengl.GLThreadManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Init GLThreadManager with context ");
                    sb.append(nativeEGLContext);
                    sb.append(" version ");
                    sb.append(i);
                    AVLog.ioi("GLThreadManager", StringBuilderCache.release(sb));
                    iArr[0] = GlUtil.nativeAttachThreadToOpenGl(nativeEGLContext, i, 0L);
                    GLThreadManager.this.mEGLContext = EGL14.eglGetCurrentContext();
                    long nativeHandle = GLThreadManager.this.mEGLContext.getNativeHandle();
                    GLThreadManager.mDefaultNativeEGLContext = nativeHandle;
                    GLThreadManager.nativeSetDefaultSharedContextHandler(nativeHandle);
                    if (!GLThreadManager.forceUseRealGLVersion) {
                        GLThreadManager gLThreadManager = GLThreadManager.this;
                        gLThreadManager.refreshGlVersion(gLThreadManager.mEGLContext);
                    }
                    GLThreadManager gLThreadManager2 = GLThreadManager.this;
                    if (gLThreadManager2.mEGLContext != null) {
                        gLThreadManager2.fillGPUDescription();
                    }
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mEGLVersion[0]);
            sb.append(".");
            sb.append(this.mEGLVersion[1]);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EGLClient version ");
            sb2.append(strRelease);
            sb2.append(" result:");
            sb2.append(iArr[0]);
            AVLog.ioi("GLThreadManager", StringBuilderCache.release(sb2));
            return;
        }
        AndroidRuntimeException androidRuntimeException = new AndroidRuntimeException("BUG! not found handler");
        AVLog.ioe("GLThreadManager", androidRuntimeException.getMessage(), androidRuntimeException);
        throw androidRuntimeException;
    }
}
