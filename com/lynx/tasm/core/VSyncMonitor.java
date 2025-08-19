package com.lynx.tasm.core;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class VSyncMonitor {
    public static DisplayManager.DisplayListener mDisplayListener = null;
    public static DisplayManager mDisplayManager = null;
    public static long mFrameRefreshTimeNS = -1;
    public static boolean mUseDisplayManager;
    public static WeakReference<WindowManager> mWindowManager;
    public static Choreographer sUIThreadChoreographer;

    public static native void nativeOnVSync(long j, long j2, long j3);

    public static void initUIThreadChoreographer() {
        if (sUIThreadChoreographer != null) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.VSyncMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    VSyncMonitor.sUIThreadChoreographer = Choreographer.getInstance();
                } catch (RuntimeException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initUIThreadChoreographer failed: ");
                    sb.append(CallStackUtil.getStackTraceStringTrimmed(e));
                    LLog.e("VSyncMonitor", StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void updateFreshRate() {
        try {
            mFrameRefreshTimeNS = (long) (1.0E9f / mDisplayManager.getDisplay(0).getRefreshRate());
        } catch (RuntimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDisplayChanged failed: ");
            sb.append(CallStackUtil.getStackTraceStringTrimmed(e));
            LLog.e("VSyncMonitor", StringBuilderCache.release(sb));
        }
    }

    public static long getRefreshRate() {
        if (!mUseDisplayManager) {
            try {
                mFrameRefreshTimeNS = 16666666L;
                if (mWindowManager.get() != null) {
                    mFrameRefreshTimeNS = (long) (1.0E9d / r0.getDefaultDisplay().getRefreshRate());
                }
            } catch (RuntimeException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRefreshRate failed: ");
                sb.append(e.getMessage());
                LLog.e("VSyncMonitor", StringBuilderCache.release(sb));
            }
        }
        return mFrameRefreshTimeNS;
    }

    public static class DisplayListener implements DisplayManager.DisplayListener {
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0 && VSyncMonitor.mDisplayManager != null) {
                VSyncMonitor.updateFreshRate();
            }
        }
    }

    public static void request(final long j) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.lynx.tasm.core.VSyncMonitor.2
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j2) {
                VSyncMonitor.doFrame(j, j2);
            }
        });
    }

    public static void setCurrentWindowManager(WindowManager windowManager) {
        mWindowManager = new WeakReference<>(windowManager);
        mUseDisplayManager = false;
    }

    public static void requestOnUIThread(final long j) {
        Choreographer choreographer = sUIThreadChoreographer;
        if (choreographer == null) {
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.core.VSyncMonitor.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VSyncMonitor.initUIThreadChoreographer();
                    VSyncMonitor.requestOnUIThread(j);
                }
            });
        } else {
            choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: com.lynx.tasm.core.VSyncMonitor.4
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j2) {
                    VSyncMonitor.doFrame(j, j2);
                }
            });
        }
    }

    public static void setCurrentDisplayManager(DisplayManager displayManager) {
        if (displayManager != null) {
            mDisplayManager = displayManager;
            updateFreshRate();
            if (mDisplayListener == null) {
                mDisplayListener = new DisplayListener();
            }
            DisplayManager.DisplayListener displayListener = mDisplayListener;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VSyncMonitor_setCurrentDisplayManager");
            displayManager.registerDisplayListener(displayListener, transmitHandler);
            mUseDisplayManager = true;
        }
    }

    public static void doFrame(long j, long j2) {
        nativeOnVSync(j, j2, j2 + getRefreshRate());
    }
}
