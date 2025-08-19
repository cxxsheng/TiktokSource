package com.oplus.ocs.base.common.api;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.coloros.ocs.base.IAuthenticationListener;
import com.coloros.ocs.base.IServiceBroker;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.ServiceCheck;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes46.dex */
public class a implements e {
    public IServiceBroker c;
    public Context d;
    public String e;
    public c f;
    public k g;
    public final String a = "a";
    public ServiceConnectionC0187a b = null;
    public IBinder.DeathRecipient h = new IBinder.DeathRecipient() { // from class: com.oplus.ocs.base.common.api.a.4
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            IBinder iBinderAsBinder;
            com.oplus.ocs.base.utils.a.d(a.this.a, "binderDied()");
            a.g(a.this);
            if (a.this.c != null && (iBinderAsBinder = a.this.c.asBinder()) != null && iBinderAsBinder.isBinderAlive()) {
                iBinderAsBinder.unlinkToDeath(a.this.h, 0);
                a.this.c = null;
            }
        }
    };

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void c() {
        if (this.b != null && this.d.getApplicationContext() != null) {
            try {
                this.d.getApplicationContext().unbindService(this.b);
                this.c = null;
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.a, String.format("out unbind get an exception %s", e.getMessage()));
            }
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void d() {
        IBinder iBinderAsBinder;
        try {
            IServiceBroker iServiceBroker = this.c;
            if (iServiceBroker != null && (iBinderAsBinder = iServiceBroker.asBinder()) != null && iBinderAsBinder.isBinderAlive()) {
                this.c.handleAuthentication(this.e, "1.0.11", new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.a.3
                    @Override // com.coloros.ocs.base.IAuthenticationListener
                    public final void onFail(int i) {
                        a.this.a(i);
                    }

                    @Override // com.coloros.ocs.base.IAuthenticationListener
                    public final void onSuccess(CapabilityInfo capabilityInfo) {
                        if (capabilityInfo != null) {
                            a.a(a.this, capabilityInfo);
                        } else {
                            a.this.a(7);
                        }
                    }
                });
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            com.oplus.ocs.base.utils.a.d(this.a, O.C("the exception that service broker authenticates is", e.getMessage()));
            a(7);
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean a() {
        k kVar = this.g;
        if (kVar != null) {
            kVar.onStateChange(2);
        }
        if (ServiceCheck.b(this.d)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: com.oplus.ocs.base.common.api.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a.a(a.this);
                }
            });
        } else {
            byte b = 0;
            try {
                if (this.d.getApplicationContext() != null) {
                    this.b = new ServiceConnectionC0187a(this, b);
                    Context applicationContext = this.d.getApplicationContext();
                    Intent intent = new Intent("com.coloros.opencapabilityservice");
                    intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
                    boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, this.b, 1);
                    com.oplus.ocs.base.utils.a.b(this.a, "connect state ".concat(String.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService)));
                    if (!zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
                        a(3);
                        return true;
                    }
                } else {
                    k kVar2 = this.g;
                    if (kVar2 != null) {
                        kVar2.onStateChange(2);
                    }
                    a(1009);
                    return true;
                }
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.a, String.format("out bind get an exception %s", e.getMessage()));
                return true;
            }
        }
        return true;
    }

    public static /* synthetic */ ServiceConnectionC0187a g(a aVar) {
        aVar.b = null;
        return null;
    }

    /* renamed from: com.oplus.ocs.base.common.api.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0187a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_oplus_ocs_base_common_api_a$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public ServiceConnectionC0187a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (a.this.g != null) {
                a.this.g.onStateChange(13);
            }
            a.g(a.this);
            a.this.c = null;
        }

        public /* synthetic */ ServiceConnectionC0187a(a aVar, byte b) {
            this();
        }

        public final void com_oplus_ocs_base_common_api_a$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            com.oplus.ocs.base.utils.a.a(a.this.a, "onServiceConnected");
            try {
                a.this.c = IServiceBroker.Stub.asInterface(iBinder);
                a.this.c.asBinder().linkToDeath(a.this.h, 0);
                a.this.f.sendEmptyMessage(3);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static /* synthetic */ void a(a aVar) {
        Context context = aVar.d;
        new InternalClient(context, context.getPackageName(), aVar.e, Process.myPid(), true, true, new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.a.2
            @Override // com.oplus.ocs.base.IAuthenticationListener
            public final void onFail(int i) {
                com.oplus.ocs.base.utils.a.c(a.this.a, "handleAsyncAuthenticate, onFailed errorCode: ".concat(String.valueOf(i)));
                a.this.a(i);
            }

            @Override // com.oplus.ocs.base.IAuthenticationListener
            public final void onSuccess(CapabilityInfo capabilityInfo) {
                com.oplus.ocs.base.utils.a.b(a.this.a, "handleAsyncAuthenticate, onSuccess");
                a.a(a.this, capabilityInfo);
            }
        }).connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.oplus.ocs.base.utils.a.b(this.a, "errorCode ".concat(String.valueOf(i)));
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i;
        this.f.sendMessage(messageObtain);
    }

    public static /* synthetic */ void a(a aVar, CapabilityInfo capabilityInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = capabilityInfo;
        aVar.f.sendMessage(messageObtain);
    }

    public a(Context context, String str, c cVar, k kVar) {
        this.d = context;
        this.e = str;
        this.f = cVar;
        this.g = kVar;
    }
}
