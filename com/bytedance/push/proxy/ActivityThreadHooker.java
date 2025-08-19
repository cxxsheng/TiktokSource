package com.bytedance.push.proxy;

import X.AbstractC447590Ha6;
import X.C02ZK;
import X.C0HZA;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ActivityThreadHooker extends AbstractC447590Ha6 implements Handler.Callback {
    public static volatile ActivityThreadHooker activityThreadHooker;
    public Method mHandleMessageMethod;
    public Object sActivityThread;

    @Override // X.AbstractC447590Ha6
    public String getLogTag() {
        return "ActivityThreadHooker";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_push_proxy_ActivityThreadHooker_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static ActivityThreadHooker getInstance() {
        if (activityThreadHooker == null) {
            synchronized (ActivityThreadHooker.class) {
                if (activityThreadHooker == null) {
                    activityThreadHooker = new ActivityThreadHooker();
                }
            }
        }
        return activityThreadHooker;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:22:0x0073, B:21:0x0065, B:5:0x0005, B:7:0x0023, B:9:0x002d, B:11:0x004e, B:19:0x0063, B:15:0x005f, B:14:0x0054, B:12:0x004f), top: B:33:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized java.lang.Object currentActivityThread() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.Object r0 = r6.sActivityThread     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L73
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "currentActivityThread"
            r1 = 0
            java.lang.Class[] r0 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L64
            java.lang.reflect.Method r2 = X.C02ZK.LJIIIIZZ(r3, r2, r0)     // Catch: java.lang.Throwable -> L64
            r0 = 1
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L64
            r0 = 0
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r0, r1)     // Catch: java.lang.Throwable -> L64
            r6.sActivityThread = r0     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L73
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L64
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L64
            if (r1 == r0) goto L73
            java.lang.Object r5 = new java.lang.Object     // Catch: java.lang.Throwable -> L64
            r5.<init>()     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler     // Catch: java.lang.Throwable -> L64
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L64
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "ActivityThreadHooker_currentActivityThread"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1     // Catch: java.lang.Throwable -> L64
            X.0H5M r0 = new X.0H5M     // Catch: java.lang.Throwable -> L64
            r0.<init>()     // Catch: java.lang.Throwable -> L64
            r1.post(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r6.sActivityThread     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L73
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L64
            r5.wait()     // Catch: java.lang.Throwable -> L53
            goto L5f
        L53:
            r4 = move-exception
            java.lang.String r3 = "c.b.pus.pro15.ActivityThreadHooker"
            java.lang.String r2 = "cuacth"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L61
        L5f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            goto L73
        L61:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r0     // Catch: java.lang.Throwable -> L64
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.b.pus.pro15.ActivityThreadHooker"
            java.lang.String r2 = "cuacth"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L77
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L77
        L73:
            java.lang.Object r0 = r6.sActivityThread     // Catch: java.lang.Throwable -> L77
            monitor-exit(r6)
            return r0
        L77:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.proxy.ActivityThreadHooker.currentActivityThread():java.lang.Object");
    }

    @Override // X.AbstractC447590Ha6
    public synchronized boolean doHook() {
        try {
        } finally {
        }
        if (this.hookSuccess) {
            return true;
        }
        Object objCurrentActivityThread = currentActivityThread();
        this.sActivityThread = objCurrentActivityThread;
        if (objCurrentActivityThread != null) {
            try {
                Field fieldLJI = C02ZK.LJI(objCurrentActivityThread.getClass(), "mH");
                fieldLJI.setAccessible(true);
                Handler handler = (Handler) fieldLJI.get(this.sActivityThread);
                Field fieldLJI2 = C02ZK.LJI(Handler.class, "mCallback");
                fieldLJI2.setAccessible(true);
                Object obj = fieldLJI2.get(handler);
                if (obj instanceof ActivityThreadHooker) {
                    C0HZA.LJIIIZ(this.TAG, "not duplicate hook field because originCallback is ActivityThreadHooker");
                    return true;
                }
                this.mBase = obj;
                this.mHandleMessageMethod = C02ZK.LJIIIIZZ(Handler.Callback.class, "handleMessage", Message.class);
                fieldLJI2.set(handler, this);
                C0HZA.LIZIZ(this.TAG, "success replace ActivityThread#H#mCallback");
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.pro15.ActivityThreadHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF(this.TAG, "error when replace ActivityThread#H#mCallback ", th);
            }
        } else {
            C0HZA.LJ(this.TAG, "sActivityThread is null!");
        }
        return false;
    }

    public boolean com_bytedance_push_proxy_ActivityThreadHooker_fork_by_async_handleMessage(Message message) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage:");
        sb.append(message.what);
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        try {
            Object objInvoke = invoke(this.mBase, this.mHandleMessageMethod, new Object[]{message});
            if (objInvoke == null) {
                return false;
            }
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.ActivityThreadHooker", "com_bytedance_push_proxy_ActivityThreadHooker_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
            throw new RuntimeException(th);
        }
    }
}
