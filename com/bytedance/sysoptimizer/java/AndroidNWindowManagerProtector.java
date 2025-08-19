package com.bytedance.sysoptimizer.java;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* loaded from: classes21.dex */
public class AndroidNWindowManagerProtector {
    public static GuardListener guardListener;
    public static int retryCount;

    public interface GuardListener {
        void onGuardFailed();

        void onGuardSuccess();
    }

    public static void resetRetryCount() {
        if (retryCount > 0) {
            retryCount = 0;
        }
        GuardListener guardListener2 = guardListener;
        if (guardListener2 != null) {
            guardListener2.onGuardSuccess();
        }
    }

    public static void takeOverSystemCallback() throws IllegalAccessException, IllegalArgumentException {
        Handler handler;
        Object objInvokeStaticMethod = ReflectionUtils.invokeStaticMethod("android.app.ActivityThread", "currentActivityThread");
        if (objInvokeStaticMethod != null && (handler = (Handler) ReflectionUtils.getFieldObject("android.app.ActivityThread", "mH", objInvokeStaticMethod)) != null) {
            ReflectionUtils.setFieldObject(handler, "mCallback", new CrashGuardCallback(handler, (Handler.Callback) ReflectionUtils.getFieldObject("android.app.ActivityThread$H", "mCallback", handler)));
        }
    }

    public static void install(GuardListener guardListener2) throws IllegalAccessException, IllegalArgumentException {
        int i = Build.VERSION.SDK_INT;
        if (i == 24 || i == 25) {
            takeOverSystemCallback();
            guardListener = guardListener2;
        }
    }

    public static class CrashGuardCallback implements Handler.Callback {
        public Handler.Callback originCallBack;
        public Handler systemHandler;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_bytedance_sysoptimizer_java_AndroidNWindowManagerProtector$CrashGuardCallback_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public boolean com_bytedance_sysoptimizer_java_AndroidNWindowManagerProtector$CrashGuardCallback_fork_by_async_handleMessage(Message message) {
            try {
                Handler.Callback callback = this.originCallBack;
                if (callback != null && callback.handleMessage(message)) {
                    AndroidNWindowManagerProtector.resetRetryCount();
                    return true;
                }
                Handler handler = this.systemHandler;
                if (handler != null) {
                    handler.handleMessage(message);
                    AndroidNWindowManagerProtector.resetRetryCount();
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.AndroidNWindowManagerProtector$CrashGuardCallback", "com_bytedance_sysoptimizer_java_AndroidNWindowManagerProtector$CrashGuardCallback_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof StackOverflowError) {
                    if (message != null && message.what == 100 && !AndroidNWindowManagerProtector.retryWhenWindowManagerStackOverFlow(message, this.systemHandler)) {
                        GuardListener guardListener = AndroidNWindowManagerProtector.guardListener;
                        if (guardListener != null) {
                            guardListener.onGuardFailed();
                        }
                        throw th;
                    }
                    return false;
                }
                throw th;
            }
        }

        public CrashGuardCallback(Handler handler, Handler.Callback callback) {
            this.systemHandler = handler;
            this.originCallBack = callback;
        }
    }

    public static boolean retryWhenWindowManagerStackOverFlow(Message message, Handler handler) throws InterruptedException {
        if (retryCount <= 3) {
            try {
                Thread.sleep(20L);
                Message message2 = new Message();
                message2.copyFrom(message);
                handler.sendMessage(message2);
                retryCount++;
                return true;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.AndroidNWindowManagerProtector", "retryWhenWindowManagerStackOverFlow", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }
}
