package com.bytedance.sysoptimizer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Arrays;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ReceiverRegisterLancet {
    public static String TAG = "ReceiverRegisterLancet";
    public static Handler sMainHandler;
    public static volatile Handler sReceiverHandler;
    public static HandlerThread sReceiverHandlerThread;

    public static int logCat(String str, String str2) {
        return 0;
    }

    public static void initHandler() {
        if (sReceiverHandler == null) {
            synchronized (ReceiverRegisterLancet.class) {
                if (sReceiverHandler == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ReceiverHandler");
                    sReceiverHandlerThread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ReceiverRegisterLancet_initHandler_sMainHandler");
                    sMainHandler = transmitHandler;
                    TransmitHandler transmitHandler2 = new TransmitHandler(sReceiverHandlerThread.getLooper()) { // from class: com.bytedance.sysoptimizer.ReceiverRegisterLancet.1
                        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                        public void dispatchMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                com_bytedance_sysoptimizer_ReceiverRegisterLancet$1_fork_by_async_dispatchMessage(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public void com_bytedance_sysoptimizer_ReceiverRegisterLancet$1_fork_by_async_dispatchMessage(Message message) {
                            Runnable callback = message.getCallback();
                            if (callback != null) {
                                try {
                                    callback.run();
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sys2.ReceiverRegisterLancet$1", "com_bytedance_sysoptimizer_ReceiverRegisterLancet$1_fork_by_async_dispatchMessage", "java/lang/Exception", ProfileManager.VERSION);
                                    ReceiverRegisterLancet.sMainHandler.post(callback);
                                    return;
                                }
                            }
                            super.dispatchMessage(message);
                        }
                    };
                    QmiHandler.setName2(transmitHandler2, "ReceiverRegisterLancet_initHandler_sReceiverHandler");
                    sReceiverHandler = (AnonymousClass1) transmitHandler2;
                }
            }
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        loge(broadcastReceiver, false);
        Origin.callVoid();
    }

    public static void loge(BroadcastReceiver broadcastReceiver, boolean z) {
        String string;
        ReceiverLogInterface receiverLogInterface = ReceiverRegisterCrashOptimizer.sReceiverLogInterface;
        if (receiverLogInterface != null && receiverLogInterface.enable()) {
            if (broadcastReceiver != null) {
                string = broadcastReceiver.toString();
            } else {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                logCat("dy_receiver_monitor", Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace()));
            }
            if (z) {
                ReceiverRegisterCrashOptimizer.sReceiverLogInterface.onRegister(string);
            } else {
                ReceiverRegisterCrashOptimizer.sReceiverLogInterface.onUnRegister(string);
            }
        }
    }

    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                initHandler();
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver((Context) This.get(), broadcastReceiver, intentFilter, null, sReceiverHandler);
            }
            return (Intent) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ReceiverRegisterLancet", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter);
            }
            throw e;
        }
    }

    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                initHandler();
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver((Context) This.get(), broadcastReceiver, intentFilter, null, sReceiverHandler);
            }
            return (Intent) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ReceiverRegisterLancet", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, i);
            }
            throw e;
        }
    }

    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            return (Intent) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ReceiverRegisterLancet", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler);
            }
            throw e;
        }
    }

    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) throws Exception {
        if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
            ReceiverRegisterCrashOptimizer.doHWReceiverFix();
        }
        try {
            return (Intent) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ReceiverRegisterLancet", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
            if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
            }
            throw e;
        }
    }
}
