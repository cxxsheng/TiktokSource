package com.bytedance.common.jato.memory;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.jato.util.JNIHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class BitmapOpt {
    public static int FLUSH_COMPRESS_INTERVAL = 2000;
    public static int mMode;
    public static BitmapOpt sInstance;
    public JatoListener mBitmapOptListener;
    public boolean mIsInited;
    public MyHandler mMyHandler;
    public HandlerThread mWorkingThread;
    public Method mth_Bitmap_getNativeInstance;

    public static native int getEngineType();

    public static native int getSupport();

    public static native int nativeAddBitmap(Bitmap bitmap, long j);

    public static native void nativeFlushBmpCompress();

    public static native int nativeInit(Method[] methodArr, int i);

    public static synchronized BitmapOpt getInstance() {
        return sInstance;
    }

    private synchronized void init() {
        if (this.mIsInited) {
            return;
        }
        if (!JatoNativeLoader.loadLibrary()) {
            this.mIsInited = false;
            return;
        }
        JNIHook.init();
        try {
            DoubleReflector.getClass("sun.misc.Cleaner").getDeclaredMethod("create", Object.class, Runnable.class).setAccessible(true);
            Method method = DoubleReflector.getMethod(Bitmap.class, "getNativeInstance", new Class[0]);
            this.mth_Bitmap_getNativeInstance = method;
            method.setAccessible(true);
            Method method2 = DoubleReflector.getMethod(Bitmap.class, "nativeRecycle", Long.TYPE);
            method2.setAccessible(true);
            Method method3 = DoubleReflector.getMethod(Bitmap.class, "nativeGetNativeFinalizer", new Class[0]);
            method3.setAccessible(true);
            int iNativeInit = nativeInit(new Method[]{method2, method3}, mMode);
            if (iNativeInit != 0) {
                this.mIsInited = false;
                return;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ZBMPWorkingThread");
            this.mWorkingThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            MyHandler myHandler = new MyHandler(this.mWorkingThread.getLooper());
            QmiHandler.setName2(myHandler, "BitmapOpt_init_mMyHandler");
            this.mMyHandler = myHandler;
            this.mIsInited = true;
            JatoListener jatoListener = this.mBitmapOptListener;
            if (jatoListener != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BitmapOpt init:");
                sb.append(iNativeInit);
                jatoListener.onDebugInfo(StringBuilderCache.release(sb));
            }
            this.mMyHandler.sendEmptyMessageDelayed(100, FLUSH_COMPRESS_INTERVAL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.BitmapOpt", "in", "java/lang/Exception", ProfileManager.VERSION);
            this.mIsInited = false;
            JatoListener jatoListener2 = this.mBitmapOptListener;
            if (jatoListener2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BitmapOpt init hook failed: ");
                sb2.append(e.getMessage());
                jatoListener2.onDebugInfo(StringBuilderCache.release(sb2));
            }
        }
    }

    public static void setCompressInterval(int i) {
        FLUSH_COMPRESS_INTERVAL = i;
    }

    public static void setCompressMode(int i) {
        mMode = i;
    }

    public class MyHandler extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_bytedance_common_jato_memory_BitmapOpt$MyHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_bytedance_common_jato_memory_BitmapOpt$MyHandler_fork_by_async_handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 100) {
                BitmapOpt.nativeFlushBmpCompress();
                QmiHandler.removeMessages2(BitmapOpt.this.mMyHandler, 100);
                BitmapOpt.this.mMyHandler.sendEmptyMessageDelayed(100, BitmapOpt.FLUSH_COMPRESS_INTERVAL);
            }
        }

        public MyHandler(Looper looper) {
            super(looper);
        }
    }

    public void addBitmap(final Bitmap bitmap) {
        if (this.mIsInited && bitmap != null) {
            final long bmpNativePtr = getBmpNativePtr(bitmap);
            if (bmpNativePtr != 0) {
                this.mMyHandler.post(new Runnable() { // from class: com.bytedance.common.jato.memory.BitmapOpt.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        int iNativeAddBitmap = BitmapOpt.nativeAddBitmap(bitmap, bmpNativePtr);
                        JatoListener jatoListener = BitmapOpt.this.mBitmapOptListener;
                        if (jatoListener != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("BitmapOpt add:");
                            sb.append(iNativeAddBitmap);
                            jatoListener.onDebugInfo(StringBuilderCache.release(sb));
                        }
                    }
                });
            }
        }
    }

    private long getBmpNativePtr(Bitmap bitmap) {
        long jLongValue = 0;
        try {
            Long l = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mth_Bitmap_getNativeInstance, bitmap, new Object[0]);
            if (l != null) {
                jLongValue = l.longValue();
                return jLongValue;
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.BitmapOpt", "getBmpNativePtr", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.mem.BitmapOpt", "getBmpNativePtr", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            return jLongValue;
        }
        return jLongValue;
    }

    public BitmapOpt(ExecutorService executorService, JatoListener jatoListener) {
        this.mBitmapOptListener = jatoListener;
    }

    public static synchronized void initialize(ExecutorService executorService, JatoListener jatoListener) {
        if (sInstance == null) {
            BitmapOpt bitmapOpt = new BitmapOpt(executorService, jatoListener);
            sInstance = bitmapOpt;
            bitmapOpt.init();
        }
    }
}
