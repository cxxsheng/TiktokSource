package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.common.api.Api.ApiOptions;
import com.oplus.ocs.base.internal.ClientSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class l<O extends Api.ApiOptions> implements Handler.Callback {
    public static volatile l f;
    public Context a;
    public com.oplus.ocs.base.common.a b;
    public Looper e;
    public static final String d = "l";
    public static Map<Api.ClientKey, OplusApiClient> c = new ConcurrentHashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_oplus_ocs_base_common_api_l_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static void a(Api.ClientKey clientKey) {
        c.remove(clientKey);
    }

    public static void a(OplusApi oplusApi) {
        CapabilityInfo capabilityInfo = CapabilityApiClient.getCapabilityInfo(oplusApi.getApi());
        if (capabilityInfo != null) {
            oplusApi.checkAuthResult(capabilityInfo);
        }
    }

    public final void a(Api api) {
        Message messageObtainMessage = this.b.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = api;
        this.b.sendMessage(messageObtainMessage);
    }

    public static l a(Context context) {
        if (f == null) {
            synchronized (l.class) {
                if (f == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("OplusApiManager", 9);
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    if (pthreadHandlerThreadV2.getLooper() != null) {
                        f = new l(context, pthreadHandlerThreadV2.getLooper());
                    } else {
                        f = new l(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    }
                }
            }
        }
        return f;
    }

    public static IBinder b(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            return oplusApiClient.getRemoteService();
        }
        return null;
    }

    public static int c(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            return oplusApiClient.getRemoteVersion();
        }
        return 0;
    }

    public static AuthResult d(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            return oplusApiClient.getAuthResult();
        }
        return null;
    }

    public static boolean e(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            return oplusApiClient.isConnected();
        }
        return false;
    }

    public boolean com_oplus_ocs_base_common_api_l_fork_by_async_handleMessage(Message message) {
        OplusApiClient oplusApiClient;
        Api api;
        OplusApiClient oplusApiClient2;
        com.oplus.ocs.base.utils.a.a(d, "handle message " + message.what);
        int i = message.what;
        if (i != 0) {
            if (i == 1 && (api = (Api) message.obj) != null && api.getClientKey() != null && (oplusApiClient2 = c.get(api.getClientKey())) != null) {
                oplusApiClient2.disconnect();
                a(api.getClientKey());
                return false;
            }
            return false;
        }
        Api api2 = (Api) message.obj;
        if (api2 == null || api2.getClientKey() == null || (oplusApiClient = c.get(api2.getClientKey())) == null) {
            return false;
        }
        oplusApiClient.connect();
        return false;
    }

    public l(Context context, Looper looper) {
        if (context.getApplicationContext() != null) {
            this.a = context.getApplicationContext();
        } else {
            this.a = context;
        }
        this.e = looper;
        com.oplus.ocs.base.common.a aVar = new com.oplus.ocs.base.common.a(this.e, this);
        QmiHandler.setName2(aVar, "l_<init>_b");
        this.b = aVar;
    }

    public static <T> void a(OplusApi oplusApi, TaskListenerHolder<T> taskListenerHolder) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.a.a(d, "addQueue ".concat(oplusApi.getClass().getSimpleName()));
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            oplusApiClient.addQueue(taskListenerHolder);
        }
    }

    public final void a(final OplusApi oplusApi, ClientSettings clientSettings) {
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        com.oplus.ocs.base.utils.d.a(clientSettings, "clientsettings not be null");
        if (!c.containsKey(oplusApi.getApi().getClientKey())) {
            m mVar = new m(this.a, oplusApi.getApi(), oplusApi.a, clientSettings);
            mVar.setOnClearListener(new j() { // from class: com.oplus.ocs.base.common.api.l.1
                @Override // com.oplus.ocs.base.common.api.j
                public final void a() {
                    l.a(oplusApi.getApi().getClientKey());
                }
            });
            mVar.setOnCapabilityAuthListener(new i() { // from class: com.oplus.ocs.base.common.api.l.2
                @Override // com.oplus.ocs.base.common.api.i
                public final void a(CapabilityInfo capabilityInfo) {
                    if (capabilityInfo != null) {
                        oplusApi.checkAuthResult(capabilityInfo);
                    }
                }
            });
            c.put(oplusApi.getApi().getClientKey(), mVar);
            a(oplusApi.getApi());
        }
    }

    public static void a(OplusApi oplusApi, OnConnectionFailedListener onConnectionFailedListener, Handler handler) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            oplusApiClient.setOnConnectionFailedListener(onConnectionFailedListener, handler);
        }
    }

    public final void a(OplusApi oplusApi, final OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        OplusApiClient oplusApiClient;
        Looper looper;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (c.containsKey(oplusApi.getApi().getClientKey()) && (oplusApiClient = c.get(oplusApi.getApi().getClientKey())) != null) {
            if (oplusApi.isConnected()) {
                if (handler == null) {
                    looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                } else {
                    looper = handler.getLooper();
                }
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: com.oplus.ocs.base.common.api.l.4
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            com_oplus_ocs_base_common_api_l$4_fork_by_async_handleMessage(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void com_oplus_ocs_base_common_api_l$4_fork_by_async_handleMessage(Message message) {
                        super.handleMessage(message);
                        OnConnectionSucceedListener onConnectionSucceedListener2 = onConnectionSucceedListener;
                        if (onConnectionSucceedListener2 != null) {
                            onConnectionSucceedListener2.onConnectionSucceed();
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "l_a");
                transmitHandler.sendEmptyMessage(0);
                return;
            }
            oplusApiClient.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
        }
    }
}
