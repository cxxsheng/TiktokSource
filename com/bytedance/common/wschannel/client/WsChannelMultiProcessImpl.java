package com.bytedance.common.wschannel.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.wschannel.SocketHandler;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.WsConstants;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener;
import com.bytedance.common.wschannel.client.WsChannelApi;
import com.bytedance.common.wschannel.model.IntegerParcelable;
import com.bytedance.common.wschannel.model.ServiceParcelable;
import com.bytedance.common.wschannel.model.SsWsApp;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.WsChannelService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingDeque;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WsChannelMultiProcessImpl implements WsChannelApi {
    public static boolean mAsync;
    public WeakReference<Context> sContextRef;
    public Messenger service;
    public ServiceConnection serviceConnection;
    public final Runnable checkConnectionRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            WsChannelMultiProcessImpl wsChannelMultiProcessImpl = WsChannelMultiProcessImpl.this;
            if (wsChannelMultiProcessImpl.service == null) {
                wsChannelMultiProcessImpl.onReportServiceConnect(1, SystemClock.uptimeMillis() - WsChannelMultiProcessImpl.this.bindServiceStartTime);
            }
        }
    };
    public long bindServiceStartTime = 0;
    public long bindServiceConnectedTime = 0;
    public final LinkedBlockingDeque<WsChannelApi.ServiceHolder> mServiceHolderQueue = new LinkedBlockingDeque<>();

    private void startConnectCheckTimeout() {
        this.bindServiceStartTime = SystemClock.uptimeMillis();
        if (WsConstants.getBindWsChannelServiceListener() == null) {
            return;
        }
        SocketHandler.inst().getHandler().postDelayed(this.checkConnectionRunnable, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public static void setAsyncOpt(boolean z) {
        mAsync = z;
    }

    public synchronized void onServiceDisconnected(ComponentName componentName) {
    }

    public class MessengerServiceConnection implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_common_wschannel_client_WsChannelMultiProcessImpl$MessengerServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public MessengerServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (componentName == null) {
                return;
            }
            Logger.debug();
            try {
                WsChannelMultiProcessImpl wsChannelMultiProcessImpl = WsChannelMultiProcessImpl.this;
                wsChannelMultiProcessImpl.service = null;
                wsChannelMultiProcessImpl.mServiceHolderQueue.clear();
                WsChannelMultiProcessImpl.this.onServiceDisconnected(componentName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$MessengerServiceConnection", "onServiceDisconnected", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            WsChannelMultiProcessImpl.this.onReportServiceConnect(2, SystemClock.uptimeMillis() - WsChannelMultiProcessImpl.this.bindServiceConnectedTime);
        }

        public void com_bytedance_common_wschannel_client_WsChannelMultiProcessImpl$MessengerServiceConnection_fork_by_transmit_onServiceConnected(final ComponentName componentName, IBinder iBinder) {
            if (componentName != null && iBinder != null) {
                Logger.debug();
                try {
                    Messenger messenger = new Messenger(iBinder);
                    WsChannelMultiProcessImpl wsChannelMultiProcessImpl = WsChannelMultiProcessImpl.this;
                    wsChannelMultiProcessImpl.service = messenger;
                    if (WsChannelMultiProcessImpl.mAsync) {
                        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.MessengerServiceConnection.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                WsChannelMultiProcessImpl.this.bindOrSendMsg(componentName);
                            }
                        });
                    } else {
                        wsChannelMultiProcessImpl.bindOrSendMsg(componentName);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$MessengerServiceConnection", "com_bytedance_common_wschannel_client_WsChannelMultiProcessImpl$MessengerServiceConnection_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                WsChannelMultiProcessImpl.this.bindServiceConnectedTime = SystemClock.uptimeMillis();
                WsChannelMultiProcessImpl.this.onReportServiceConnect(0, SystemClock.uptimeMillis() - WsChannelMultiProcessImpl.this.bindServiceStartTime);
            }
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void onEnterToBackground(Context context) {
        sendAppState(context, 2);
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void onEnterToForeground(Context context) {
        sendAppState(context, 1);
    }

    private JSONObject getExtra(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("total_duration", j);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "gex", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public synchronized void bindOrSendMsg(ComponentName componentName) {
        if (this.service == null) {
            doBindService(componentName);
        } else {
            onServiceConnected(componentName);
        }
    }

    private void doBindService(ComponentName componentName) {
        WeakReference<Context> weakReference = this.sContextRef;
        if (weakReference != null && weakReference.get() != null) {
            Context context = weakReference.get();
            Logger.debug();
            if (componentName == null) {
                return;
            }
            try {
                Intent intent = new Intent();
                intent.setComponent(componentName);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "doBindService", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Intent intent2 = new Intent();
                intent2.setComponent(componentName);
                MessengerServiceConnection messengerServiceConnection = new MessengerServiceConnection();
                this.serviceConnection = messengerServiceConnection;
                startConnectCheckTimeout();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent2, messengerServiceConnection, 1);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "doBindService", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    private void onServiceConnected(ComponentName componentName) {
        WsChannelApi.ServiceHolder serviceHolderPoll;
        if (componentName == null) {
            return;
        }
        while (this.mServiceHolderQueue.peek() != null && (serviceHolderPoll = this.mServiceHolderQueue.poll()) != null) {
            try {
                Message message = new Message();
                message.what = serviceHolderPoll.what;
                message.getData().putParcelable(serviceHolderPoll.key, serviceHolderPoll.obj);
                try {
                    sendMsg(componentName, message);
                } catch (DeadObjectException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "onServiceConnected", "android/os/DeadObjectException", ProfileManager.VERSION);
                    this.service = null;
                    this.mServiceHolderQueue.offerFirst(serviceHolderPoll);
                    onReportServiceConnect(3, SystemClock.uptimeMillis() - this.bindServiceConnectedTime);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void tryStartPushProcess(Context context, boolean z) {
        tryStartPushProcess(context, z, false);
    }

    private void sendMsg(ComponentName componentName, Message message) throws RemoteException {
        if (componentName == null) {
            return;
        }
        Logger.debug();
        Messenger messenger = this.service;
        if (messenger == null) {
            return;
        }
        AsyncStackHandler.send(messenger, message);
    }

    private void startPushProcess(final Context context, final boolean z) {
        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (context == null) {
                    return;
                }
                WeakReference<Context> weakReference = WsChannelMultiProcessImpl.this.sContextRef;
                if (weakReference == null || weakReference.get() == null) {
                    WsChannelMultiProcessImpl.this.sContextRef = new WeakReference<>(context.getApplicationContext());
                }
                try {
                    ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                    WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
                    if (z) {
                        i = 9;
                    } else {
                        i = 11;
                    }
                    serviceHolder.what = i;
                    WsChannelMultiProcessImpl.this.mServiceHolderQueue.offer(serviceHolder);
                    WsChannelMultiProcessImpl.this.bindOrSendMsg(componentName);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    public void onReportServiceConnect(int i, long j) {
        OnBindWsChannelServiceListener bindWsChannelServiceListener = WsConstants.getBindWsChannelServiceListener();
        if (bindWsChannelServiceListener == null) {
            return;
        }
        bindWsChannelServiceListener.onBindServiceResult(i, j);
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void unRegisterApp(Context context, int i) {
        if (context == null) {
            return;
        }
        Logger.debug();
        unregister(context, i);
    }

    private void sendAppState(final Context context, final int i) {
        if (context != null && i > 0 && i <= 3) {
            WeakReference<Context> weakReference = this.sContextRef;
            if (weakReference == null || weakReference.get() == null) {
                this.sContextRef = new WeakReference<>(context.getApplicationContext());
            }
            Logger.debug();
            if (!WsChannelSettings.inst(context).isEnable()) {
                return;
            }
            ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                        Intent intent = new Intent("com.bytedance.article.wschannel.appstate");
                        intent.setComponent(componentName);
                        intent.putExtra("app_state", i);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void onParameterChange(Context context, SsWsApp ssWsApp) {
        if (context != null && ssWsApp != null) {
            WeakReference<Context> weakReference = this.sContextRef;
            if (weakReference == null || weakReference.get() == null) {
                this.sContextRef = new WeakReference<>(context.getApplicationContext());
            }
            Logger.debug();
            if (!WsChannelSettings.inst(context).isEnable()) {
                return;
            }
            sendParameterChange(context, ssWsApp);
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void onTrimMemory(final Context context, final int i) {
        if (context == null) {
            return;
        }
        WeakReference<Context> weakReference = this.sContextRef;
        if (weakReference == null || weakReference.get() == null) {
            this.sContextRef = new WeakReference<>(context.getApplicationContext());
        }
        Logger.debug();
        if (!WsChannelSettings.inst(context).isEnable()) {
            return;
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                    Intent intent = new Intent("com.bytedance.article.wschannel.mem_trim");
                    intent.setComponent(componentName);
                    intent.putExtra("mem_trim", i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void registerApp(Context context, SsWsApp ssWsApp) {
        if (context == null) {
            return;
        }
        WeakReference<Context> weakReference = this.sContextRef;
        if (weakReference == null || weakReference.get() == null) {
            this.sContextRef = new WeakReference<>(context.getApplicationContext());
        }
        if (WsChannelSettings.inst(context).isEnable() && ssWsApp != null) {
            register(context, ssWsApp);
        }
    }

    private void register(Context context, IWsApp iWsApp) {
        if (context != null && iWsApp != null) {
            WeakReference<Context> weakReference = this.sContextRef;
            if (weakReference == null || weakReference.get() == null) {
                this.sContextRef = new WeakReference<>(context.getApplicationContext());
            }
            Logger.debug();
            if (!WsChannelSettings.inst(context).isEnable()) {
                return;
            }
            try {
                ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
                serviceHolder.key = "ws_app";
                serviceHolder.obj = iWsApp;
                serviceHolder.what = 0;
                this.mServiceHolderQueue.offer(serviceHolder);
                bindOrSendMsg(componentName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private void sendParameterChange(Context context, IWsApp iWsApp) {
        if (context != null && iWsApp != null) {
            WeakReference<Context> weakReference = this.sContextRef;
            if (weakReference == null || weakReference.get() == null) {
                this.sContextRef = new WeakReference<>(context.getApplicationContext());
            }
            Logger.debug();
            if (!WsChannelSettings.inst(context).isEnable()) {
                return;
            }
            try {
                ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
                serviceHolder.key = "ws_app";
                serviceHolder.obj = iWsApp;
                serviceHolder.what = 4;
                this.mServiceHolderQueue.offer(serviceHolder);
                bindOrSendMsg(componentName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "sendParameterChange", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private void unregister(Context context, int i) {
        if (context == null) {
            return;
        }
        WeakReference<Context> weakReference = this.sContextRef;
        if (weakReference == null || weakReference.get() == null) {
            this.sContextRef = new WeakReference<>(context.getApplicationContext());
        }
        Logger.debug();
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
            WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
            serviceHolder.key = "ws_app";
            serviceHolder.obj = new IntegerParcelable(i);
            serviceHolder.what = 1;
            this.mServiceHolderQueue.offer(serviceHolder);
            bindOrSendMsg(componentName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void sendPayload(Context context, WsChannelMsg wsChannelMsg) {
        if (context != null && wsChannelMsg != null) {
            WeakReference<Context> weakReference = this.sContextRef;
            if (weakReference == null || weakReference.get() == null) {
                this.sContextRef = new WeakReference<>(context.getApplicationContext());
            }
            Logger.debug();
            if (!WsChannelSettings.inst(context).isEnable()) {
                return;
            }
            try {
                ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
                WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
                serviceHolder.key = "payload";
                serviceHolder.obj = wsChannelMsg;
                serviceHolder.what = 5;
                this.mServiceHolderQueue.offer(serviceHolder);
                bindOrSendMsg(componentName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "sendPayload", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void tryStartPushProcess(final Context context, boolean z, boolean z2) {
        if (z) {
            startPushProcess(context, z2);
        } else {
            ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, new Intent(context, (Class<?>) WsChannelService.class));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void registerServiceId(Context context, int i, int i2) {
        if (context == null) {
            return;
        }
        Logger.debug();
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
            WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
            serviceHolder.key = "ws_app";
            serviceHolder.obj = new ServiceParcelable(i, i2);
            serviceHolder.what = 12;
            this.mServiceHolderQueue.offer(serviceHolder);
            bindOrSendMsg(componentName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "registerServiceId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.common.wschannel.client.WsChannelApi
    public void unregisterServiceId(Context context, int i, int i2) {
        if (context == null) {
            return;
        }
        Logger.debug();
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) WsChannelService.class);
            WsChannelApi.ServiceHolder serviceHolder = new WsChannelApi.ServiceHolder();
            serviceHolder.key = "ws_app";
            serviceHolder.obj = new ServiceParcelable(i, i2);
            serviceHolder.what = 13;
            this.mServiceHolderQueue.offer(serviceHolder);
            bindOrSendMsg(componentName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.WsChannelMultiProcessImpl", "unregisterServiceId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
