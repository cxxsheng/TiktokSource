package com.ut.mini.plugin;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.a.b.b;
import com.alibaba.a.b.d.i;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ut.mini.core.appstatus.UTMCAppStatusCallbacks;
import com.ut.mini.core.appstatus.UTMCAppStatusRegHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes41.dex */
public class UTPluginMgr implements UTMCAppStatusCallbacks {
    public static UTPluginMgr a = new UTPluginMgr();
    public HandlerThread b;
    public Handler mHandler;
    public List<UTPlugin> n = new LinkedList();
    public List<String> o = new ArrayList();
    public List<String> p = new ArrayList<String>() { // from class: com.ut.mini.plugin.UTPluginMgr.1
        {
            add("com.ut.mini.perf.UTPerfPlugin");
        }
    };
    public List<UTPlugin> q = new LinkedList();

    public static class a {
        public int L;
        public UTPlugin a;
        public Object g;

        public a() {
        }

        public UTPlugin a() {
            return this.a;
        }

        public void a(UTPlugin uTPlugin) {
            this.a = uTPlugin;
        }

        public void c(Object obj) {
            this.g = obj;
        }

        public void g(int i) {
            this.L = i;
        }

        public Object getMsgObj() {
            return this.g;
        }

        public int i() {
            return this.L;
        }
    }

    public UTPluginMgr() {
        UTMCAppStatusRegHelper.registerAppStatusCallbacks(this);
    }

    private void K() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("UT-PLUGIN-ASYNC");
        this.b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.b.getLooper()) { // from class: com.ut.mini.plugin.UTPluginMgr.2
            public void com_ut_mini_plugin_UTPluginMgr$2_fork_by_async_handleMessage(Message message) {
                if (message.what == 1) {
                    Object obj = message.obj;
                    if (obj instanceof a) {
                        a aVar = (a) obj;
                        UTPlugin uTPluginA = aVar.a();
                        int i = aVar.i();
                        Object msgObj = aVar.getMsgObj();
                        if (uTPluginA != null) {
                            try {
                                if (msgObj instanceof UTPluginMsgDispatchDelegate) {
                                    UTPluginMsgDispatchDelegate uTPluginMsgDispatchDelegate = (UTPluginMsgDispatchDelegate) msgObj;
                                    if (!uTPluginMsgDispatchDelegate.isMatchPlugin(uTPluginA)) {
                                        return;
                                    } else {
                                        msgObj = uTPluginMsgDispatchDelegate.getDispatchObject(uTPluginA);
                                    }
                                }
                                uTPluginA.onPluginMsgArrivedFromSDK(i, msgObj);
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ut_mini_plugin_UTPluginMgr$2_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "UTPluginMgr_K_mHandler");
        this.mHandler = transmitHandler;
    }

    private UTPluginContext a() {
        UTPluginContext uTPluginContext = new UTPluginContext();
        uTPluginContext.setContext(b.a().d());
        if (i.b()) {
            uTPluginContext.setDebugLogFlag(i.b());
        }
        return uTPluginContext;
    }

    private synchronized void a(int i, UTPluginContextValueDispatchDelegate uTPluginContextValueDispatchDelegate) {
        if (uTPluginContextValueDispatchDelegate == null) {
            return;
        }
        for (UTPlugin uTPlugin : this.q) {
            uTPluginContextValueDispatchDelegate.onPluginContextValueChange(uTPlugin.getPluginContext());
            uTPlugin.onPluginContextValueUpdate(i);
        }
    }

    private boolean a(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        boolean z = false;
        for (int i2 : iArr) {
            if (i2 == i) {
                z = true;
            }
        }
        return z;
    }

    public static UTPluginMgr getInstance() {
        return a;
    }

    public synchronized boolean dispatchPluginMsg(int i, Object obj) {
        boolean z;
        List<UTPlugin> list;
        if (this.mHandler == null) {
            K();
        }
        z = false;
        if (this.q.size() > 0) {
            for (UTPlugin uTPlugin : this.q) {
                int[] iArrReturnRequiredMsgIds = uTPlugin.returnRequiredMsgIds();
                if (iArrReturnRequiredMsgIds != null && a(i, iArrReturnRequiredMsgIds)) {
                    try {
                        if (i != 1 && ((list = this.n) == null || !list.contains(uTPlugin))) {
                            a aVar = new a();
                            aVar.g(i);
                            aVar.c(obj);
                            aVar.a(uTPlugin);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            messageObtain.obj = aVar;
                            this.mHandler.sendMessage(messageObtain);
                            z = true;
                        }
                        if (obj instanceof UTPluginMsgDispatchDelegate) {
                            UTPluginMsgDispatchDelegate uTPluginMsgDispatchDelegate = (UTPluginMsgDispatchDelegate) obj;
                            if (uTPluginMsgDispatchDelegate.isMatchPlugin(uTPlugin)) {
                                uTPlugin.onPluginMsgArrivedFromSDK(i, uTPluginMsgDispatchDelegate.getDispatchObject(uTPlugin));
                            }
                        } else {
                            uTPlugin.onPluginMsgArrivedFromSDK(i, obj);
                        }
                        z = true;
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        return z;
    }

    public boolean isPartnerPluginExist(String str) {
        return this.o.contains(str);
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onSwitchBackground() {
        dispatchPluginMsg(2, null);
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onSwitchForeground() {
        dispatchPluginMsg(8, null);
    }

    public synchronized void registerPlugin(UTPlugin uTPlugin, boolean z) {
        if (uTPlugin != null) {
            if (!this.q.contains(uTPlugin)) {
                uTPlugin.a(a());
                this.q.add(uTPlugin);
                if (!z) {
                    this.n.add(uTPlugin);
                }
                uTPlugin.onRegistered();
            }
        }
    }

    public void runPartnerPlugin() throws IllegalAccessException, InstantiationException {
        List<String> list = this.p;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : this.p) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
                    if (objNewInstance instanceof UTPlugin) {
                        registerPlugin((UTPlugin) objNewInstance, true);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("runPartnerPlugin[OK]:");
                        sb.append(str);
                        i.a(StringBuilderCache.release(sb), new String[0]);
                        this.o.add(str);
                    }
                } catch (ClassNotFoundException unused) {
                } catch (IllegalAccessException e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                } catch (InstantiationException e2) {
                    e = e2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public synchronized void unregisterPlugin(UTPlugin uTPlugin) {
        List<UTPlugin> list;
        if (uTPlugin != null) {
            if (this.q.contains(uTPlugin)) {
                this.q.remove(uTPlugin);
                uTPlugin.onUnRegistered();
                uTPlugin.a(null);
            }
            list = this.n;
            if (list != null && list.contains(uTPlugin)) {
                this.n.remove(uTPlugin);
            }
        } else {
            list = this.n;
            if (list != null) {
                this.n.remove(uTPlugin);
            }
        }
    }

    public void updatePluginContextValue(int i) {
        if (i == 1) {
            a(i, new UTPluginContextValueDispatchDelegate() { // from class: com.ut.mini.plugin.UTPluginMgr.3
                @Override // com.ut.mini.plugin.UTPluginContextValueDispatchDelegate
                public void onPluginContextValueChange(UTPluginContext uTPluginContext) {
                    uTPluginContext.setDebugLogFlag(i.b());
                }
            });
        }
    }
}
