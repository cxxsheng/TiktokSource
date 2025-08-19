package com.ss.android.ugc.aweme.crash.ahook.proxy;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ProxyHandler extends TransmitHandler {
    public static boolean sEnableLog = false;
    public static boolean sInit = false;
    public static final Handler sMainThreadHandler;
    public static final ConcurrentHashMap<Class, Boolean> sMonitorRunnableMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, Boolean> sRemoveRunnableMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, Boolean> sSwitchToMainThreadRunnableMap = new ConcurrentHashMap<>();
    public static boolean sTransparentTransmission = true;

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public void dispatchMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_ss_android_ugc_aweme_crash_ahook_proxy_ProxyHandler_fork_by_async_dispatchMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProxyHandler_<clinit>_sMainThreadHandler");
        sMainThreadHandler = transmitHandler;
    }

    public void com_ss_android_ugc_aweme_crash_ahook_proxy_ProxyHandler_fork_by_async_dispatchMessage(Message message) {
        if (sTransparentTransmission) {
            super.dispatchMessage(message);
            return;
        }
        if (sEnableLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchMessage() called with: msg = [");
            sb.append(message);
            sb.append("]");
            callback.e("ProxyHandler", StringBuilderCache.release(sb), new Throwable());
        }
        Runnable callback2 = message.getCallback();
        if (callback2 != null && sMonitorRunnableMap.containsKey(callback2.getClass())) {
            ProxyInstance.ICallback callback3 = ProxyInstance.getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatchMessage() MonitorRunnable: callback = [");
            sb2.append(callback2);
            sb2.append("]");
            callback3.e("ProxyHandler", StringBuilderCache.release(sb2), new Throwable());
        }
        super.dispatchMessage(message);
    }

    public static void init(List<String> list, ConcurrentHashMap<Class, Boolean> concurrentHashMap) {
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    concurrentHashMap.put(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it.next()), Boolean.TRUE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cr.aho.pro15.pro172", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    ProxyInstance.getCallback().e("ProxyHandler", "init() called with: runnableClass = [" + list + "], runnableClassMap = [" + concurrentHashMap + "]", th);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        if (sTransparentTransmission) {
            return super.sendMessageAtTime(message, j);
        }
        if (sEnableLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMessageAtTime() called with: msg = [");
            sb.append(message);
            sb.append("], uptimeMillis = [");
            sb.append(j);
            sb.append("]");
            callback.e("ProxyHandler", StringBuilderCache.release(sb), new Throwable());
        }
        Runnable callback2 = message.getCallback();
        if (callback2 != null) {
            Class<?> cls = callback2.getClass();
            if (sMonitorRunnableMap.containsKey(cls)) {
                ProxyInstance.ICallback callback3 = ProxyInstance.getCallback();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendMessageAtTime() MonitorRunnable: getCallback = [");
                sb2.append(callback2);
                sb2.append("], uptimeMillis = [");
                sb2.append(j);
                sb2.append("]");
                callback3.e("ProxyHandler", StringBuilderCache.release(sb2), new Throwable());
            }
            if (getLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && sSwitchToMainThreadRunnableMap.containsKey(cls)) {
                ProxyInstance.ICallback callback4 = ProxyInstance.getCallback();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sendMessageAtTime() SwitchToMainThreadRunnable runnable = [");
                sb3.append(callback2);
                sb3.append("]");
                callback4.e("ProxyHandler", StringBuilderCache.release(sb3), new Throwable());
                return sMainThreadHandler.sendMessage(message);
            }
            if (sRemoveRunnableMap.containsKey(cls)) {
                ProxyInstance.ICallback callback5 = ProxyInstance.getCallback();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("sendMessageAtTime() RemoveRunnable: runnable = [");
                sb4.append(callback2);
                sb4.append("]");
                callback5.e("ProxyHandler", StringBuilderCache.release(sb4), new Throwable());
                return true;
            }
        }
        return super.sendMessageAtTime(message, j);
    }

    public static void init(boolean z, boolean z2, List<String> list, List<String> list2, List<String> list3) {
        if (sInit) {
            return;
        }
        sInit = true;
        sTransparentTransmission = z;
        sEnableLog = z2;
        init(list, sMonitorRunnableMap);
        init(list2, sRemoveRunnableMap);
        init(list3, sSwitchToMainThreadRunnableMap);
    }
}
