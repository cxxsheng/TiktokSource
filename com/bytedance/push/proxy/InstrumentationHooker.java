package com.bytedance.push.proxy;

import X.AbstractC447590Ha6;
import X.C02ZK;
import X.C0HZA;
import X.C440770HAa;
import android.app.Activity;
import android.app.Instrumentation;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.IInstrumentationListener;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class InstrumentationHooker extends AbstractC447590Ha6 implements IInstrumentationListener {
    public static volatile InstrumentationHooker instrumentationHooker;
    public boolean mAddedInstrumentationListener;
    public InstrumentationProxy mInstrumentationProxy = new InstrumentationProxy(this);
    public IPushCommonConfiguration mPushCommonConfiguration;
    public Object sActivityThread;

    @Override // X.AbstractC447590Ha6
    public String getLogTag() {
        return "InstrumentationHooker";
    }

    public static InstrumentationHooker getInstance() {
        if (instrumentationHooker == null) {
            synchronized (InstrumentationHooker.class) {
                if (instrumentationHooker == null) {
                    instrumentationHooker = new InstrumentationHooker();
                }
            }
        }
        return instrumentationHooker;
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
            java.lang.String r0 = "InstrumentationHooker_currentActivityThread"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1     // Catch: java.lang.Throwable -> L64
            X.0H5G r0 = new X.0H5G     // Catch: java.lang.Throwable -> L64
            r0.<init>()     // Catch: java.lang.Throwable -> L64
            r1.post(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r6.sActivityThread     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L73
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L64
            r5.wait()     // Catch: java.lang.Throwable -> L53
            goto L5f
        L53:
            r4 = move-exception
            java.lang.String r3 = "c.b.pus.pro15.InstrumentationHooker"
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
            java.lang.String r3 = "c.b.pus.pro15.InstrumentationHooker"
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.proxy.InstrumentationHooker.currentActivityThread():java.lang.Object");
    }

    @Override // X.AbstractC447590Ha6
    public synchronized boolean doHook() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.pro15.InstrumentationHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(this.TAG, "error when hook IActivityManager ", th);
        }
        if (this.hookSuccess) {
            return true;
        }
        IPushCommonConfiguration iPushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration;
        this.mPushCommonConfiguration = iPushCommonConfiguration;
        if (iPushCommonConfiguration != null) {
            this.mAddedInstrumentationListener = iPushCommonConfiguration.addInstrumentationListener(this);
            C0HZA.LIZIZ(this.TAG, "[doHook]host addInstrumentationListener result:" + this.mAddedInstrumentationListener);
            if (this.mAddedInstrumentationListener) {
                return true;
            }
        }
        Object objCurrentActivityThread = currentActivityThread();
        this.sActivityThread = objCurrentActivityThread;
        if (objCurrentActivityThread != null) {
            try {
                Field fieldLJI = C02ZK.LJI(objCurrentActivityThread.getClass(), "mInstrumentation");
                fieldLJI.setAccessible(true);
                fieldLJI.get(this.sActivityThread);
                Object obj = fieldLJI.get(this.sActivityThread);
                C0HZA.LIZIZ(this.TAG, "[doHook]originInstrumentation:" + obj);
                if (obj instanceof InstrumentationProxy) {
                    C0HZA.LJIIIZ(this.TAG, "[doHook]not duplicate hook field because originInstrumentation is InstrumentationHooker");
                    return true;
                }
                if (obj != null) {
                    this.mInstrumentationProxy.setOriginInstrumentation((Instrumentation) obj);
                    this.mBase = obj;
                }
                fieldLJI.set(this.sActivityThread, this.mInstrumentationProxy);
                C0HZA.LIZIZ(this.TAG, "[doHook]finished hook activity thread Instrumentation,mBase:" + this.mBase);
                Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
                if (topActivity != null) {
                    Field fieldLJI2 = C02ZK.LJI(Activity.class, "mInstrumentation");
                    fieldLJI2.setAccessible(true);
                    fieldLJI2.set(topActivity, this.mInstrumentationProxy);
                }
                C0HZA.LIZIZ(this.TAG, "success replace instrumentation");
                return true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.pro15.InstrumentationHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF(this.TAG, "error when replace instrumentation ", th2);
            }
        } else {
            C0HZA.LJ(this.TAG, "sActivityThread is null!");
        }
        return false;
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public boolean callActivityOnPause(Activity activity) {
        Object[] array;
        synchronized (this.mAbsMethodInvokeProxySet) {
            array = this.mAbsMethodInvokeProxySet.toArray();
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callActivityOnPause]mAbsMethodInvokeProxySet size:");
        sb.append(this.mAbsMethodInvokeProxySet.size());
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        for (Object obj : array) {
            if ((obj instanceof IInstrumentationListener) && ((IInstrumentationListener) obj).callActivityOnPause(activity)) {
                C0HZA.LIZIZ(this.TAG, "[callActivityOnPause]return true to intercept");
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public boolean callActivityOnResume(Activity activity) {
        Object[] array;
        synchronized (this.mAbsMethodInvokeProxySet) {
            array = this.mAbsMethodInvokeProxySet.toArray();
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callActivityOnResume]mAbsMethodInvokeProxySet size:");
        sb.append(this.mAbsMethodInvokeProxySet.size());
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        for (Object obj : array) {
            if ((obj instanceof IInstrumentationListener) && ((IInstrumentationListener) obj).callActivityOnResume(activity)) {
                C0HZA.LIZIZ(this.TAG, "[callActivityOnResume]return true to intercept");
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.common.push.interfaze.IInstrumentationListener
    public boolean callActivityOnStop(Activity activity) {
        Object[] array;
        synchronized (this.mAbsMethodInvokeProxySet) {
            array = this.mAbsMethodInvokeProxySet.toArray();
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callActivityOnStop]mAbsMethodInvokeProxySet size:");
        sb.append(this.mAbsMethodInvokeProxySet.size());
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        for (Object obj : array) {
            if ((obj instanceof IInstrumentationListener) && ((IInstrumentationListener) obj).callActivityOnStop(activity)) {
                C0HZA.LIZIZ(this.TAG, "[callActivityOnStop]return true to intercept");
                return true;
            }
        }
        return false;
    }

    public void compensationOnPause(Activity activity) {
        try {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[compensationOnPause]mAddedInstrumentationListener:");
            sb.append(this.mAddedInstrumentationListener);
            sb.append(" activity:");
            sb.append(activity);
            C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
            if (this.mAddedInstrumentationListener) {
                this.mPushCommonConfiguration.invokeActivityLifeCycleMethod(this.mInstrumentationProxy.getCallActivityOnPause(), activity);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mInstrumentationProxy.getCallActivityOnPause(), this.mBase, new Object[]{activity});
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.pro15.InstrumentationHooker", "compensationOnPause", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            C0HZA.LJFF(this.TAG, "error when compensationOnPause ", e);
            onCompensationError(e, activity);
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.pro15.InstrumentationHooker", "compensationOnPause", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            C0HZA.LJFF(this.TAG, "error when compensationOnPause ", e2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            onCompensationError(e2, activity);
        }
    }

    private void onCompensationError(final Throwable th, final Activity activity) {
        C0HZA.LJFF(this.TAG, "error when compensationOnPause ", th);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0BQq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Ensure.ensureNotReachHere(th, String.format("error when compensation on pause for %s", activity));
            }
        });
    }

    private void hookSysInstrumentation(Object obj, Field field, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hookSysInstrumentation]originInstrumentation:");
        sb.append(obj);
        sb.append(" curField:");
        sb.append(field.getName());
        sb.append(" object:");
        sb.append(obj2);
        C0HZA.LJI(str, StringBuilderCache.release(sb));
        if (obj instanceof InstrumentationProxy) {
            C0HZA.LJI(this.TAG, "[hookSysInstrumentation]do nothing because originInstrumentation is InstrumentationHooker");
            return;
        }
        if (obj == null) {
            field.set(obj2, this.mInstrumentationProxy);
            return;
        }
        if (obj.getClass() == Instrumentation.class) {
            field.set(obj2, this.mInstrumentationProxy);
            this.mInstrumentationProxy.setOriginInstrumentation((Instrumentation) obj);
            this.mBase = obj;
            return;
        }
        for (Field field2 : obj.getClass().getDeclaredFields()) {
            if (Instrumentation.class.isAssignableFrom(field2.getType())) {
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[hookSysInstrumentation]find ");
                sb2.append(obj);
                sb2.append("'s ");
                sb2.append(field2.getName());
                sb2.append(" is instrumentation");
                C0HZA.LJI(str2, StringBuilderCache.release(sb2));
                field2.setAccessible(true);
                hookSysInstrumentation(field2.get(obj), field2, obj);
                return;
            }
        }
        String str3 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[hookSysInstrumentation]backup replace not sys Instrumentation:");
        sb3.append(obj.getClass());
        C0HZA.LJIIIZ(str3, StringBuilderCache.release(sb3));
        field.set(obj2, this.mInstrumentationProxy);
        this.mInstrumentationProxy.setOriginInstrumentation((Instrumentation) obj);
        this.mBase = obj;
    }
}
