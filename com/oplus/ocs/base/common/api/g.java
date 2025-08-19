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
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.IServiceBroker;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.ServiceCheck;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes46.dex */
public final class g implements e {
    public IServiceBroker c;
    public Context d;
    public String e;
    public c f;
    public k g;
    public final String a = "a";
    public a b = null;
    public IBinder.DeathRecipient h = new IBinder.DeathRecipient() { // from class: com.oplus.ocs.base.common.api.g.4
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            IBinder iBinderAsBinder;
            com.oplus.ocs.base.utils.a.d(g.this.a, "binderDied()");
            g gVar = g.this;
            gVar.b = null;
            IServiceBroker iServiceBroker = gVar.c;
            if (iServiceBroker != null && (iBinderAsBinder = iServiceBroker.asBinder()) != null && iBinderAsBinder.isBinderAlive()) {
                iBinderAsBinder.unlinkToDeath(g.this.h, 0);
                g.this.c = null;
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
                this.c.handleAuthentication(this.e, "1.0.11", new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.g.3
                    @Override // com.oplus.ocs.base.IAuthenticationListener
                    public final void onFail(int i) {
                        g.this.a(i);
                    }

                    @Override // com.oplus.ocs.base.IAuthenticationListener
                    public final void onSuccess(CapabilityInfo capabilityInfo) {
                        g.a(g.this, capabilityInfo);
                    }
                });
            }
        } catch (Exception e) {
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: com.oplus.ocs.base.common.api.g.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final g gVar = g.this;
                    Context context = gVar.d;
                    new InternalClient(context, context.getPackageName(), gVar.e, Process.myPid(), true, true, new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.g.2
                        @Override // com.oplus.ocs.base.IAuthenticationListener
                        public final void onSuccess(CapabilityInfo capabilityInfo) {
                            com.oplus.ocs.base.utils.a.b(g.this.a, "handleAsyncAuthenticate, onSuccess");
                            g.a(g.this, capabilityInfo);
                        }

                        @Override // com.oplus.ocs.base.IAuthenticationListener
                        public final void onFail(int i) {
                            com.oplus.ocs.base.utils.a.c(g.this.a, "handleAsyncAuthenticate, onFailed errorCode: ".concat(String.valueOf(i)));
                            g.this.a(i);
                        }
                    }).connect();
                }
            });
        } else {
            byte b = 0;
            try {
                if (this.d.getApplicationContext() != null) {
                    this.b = new a(this, b);
                    Context applicationContext = this.d.getApplicationContext();
                    Intent intent = new Intent("com.oplus.ocs.openauthenticate");
                    intent.setComponent(new ComponentName("com.oplus.ocs", "com.oplus.ocs.service.OpenAuthenticateService"));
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

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_oplus_ocs_base_common_api_g$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            k kVar = g.this.g;
            if (kVar != null) {
                kVar.onStateChange(13);
            }
            g gVar = g.this;
            gVar.b = null;
            gVar.c = null;
        }

        public /* synthetic */ a(g gVar, byte b) {
            this();
        }

        public final void com_oplus_ocs_base_common_api_g$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            com.oplus.ocs.base.utils.a.a(g.this.a, "new ocs onServiceConnected");
            try {
                g.this.c = IServiceBroker.Stub.asInterface(iBinder);
                g.this.c.asBinder().linkToDeath(g.this.h, 0);
                g.this.f.sendEmptyMessage(3);
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void a(int i) {
        com.oplus.ocs.base.utils.a.b(this.a, "errorCode ".concat(String.valueOf(i)));
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i;
        this.f.sendMessage(messageObtain);
    }

    public static /* synthetic */ void a(g gVar, CapabilityInfo capabilityInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = capabilityInfo;
        gVar.f.sendMessage(messageObtain);
    }

    public g(Context context, String str, c cVar, k kVar) {
        this.d = context;
        this.e = str;
        this.f = cVar;
        this.g = kVar;
    }
}
