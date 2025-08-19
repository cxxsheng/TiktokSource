package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.oplus.ocs.base.IAuthenticationListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes46.dex */
public class h implements e {
    public final String a = "h";
    public Context b;
    public ServiceConnection c;
    public IAuthenticationListener d;
    public InternalClient e;

    @Override // com.oplus.ocs.base.common.api.e
    public final void d() {
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void c() {
        if (this.c == null) {
            com.oplus.ocs.base.utils.a.d(this.a, "mServiceConnectionImpl is null");
        } else if (this.b.getApplicationContext() != null) {
            try {
                this.b.getApplicationContext().unbindService(this.c);
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.a, String.format("in unbind get an exception %s", e.getMessage()));
            }
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean a() {
        boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
        byte b = 0;
        try {
            if (this.b.getApplicationContext() != null) {
                this.c = new a(this, b);
                Context applicationContext = this.b.getApplicationContext();
                IAuthenticationListener iAuthenticationListener = this.d;
                Intent serviceIntent = this.e.getServiceIntent("com.oplus.ocs.openauthenticate", "com.oplus.ocs", "com.oplus.ocs.service.OpenAuthenticateService");
                if (iAuthenticationListener != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("internal_binder", iAuthenticationListener.asBinder());
                    serviceIntent.putExtra("internal_bundle", bundle);
                }
                zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, serviceIntent, this.c, 1);
                try {
                    com.oplus.ocs.base.utils.a.d(this.a, "connect state - ".concat(String.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService)));
                    if (!zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
                        IAuthenticationListener iAuthenticationListener2 = this.d;
                        if (iAuthenticationListener2 != null) {
                            try {
                                iAuthenticationListener2.onFail(3);
                                return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                            } catch (Exception unused) {
                                return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                            }
                        }
                    }
                    return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                } catch (Exception e) {
                    e = e;
                    com.oplus.ocs.base.utils.a.d(this.a, String.format("in bind get an exception %s", e.getMessage()));
                    return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                }
            }
            IAuthenticationListener iAuthenticationListener3 = this.d;
            if (iAuthenticationListener3 == null) {
                return false;
            }
            iAuthenticationListener3.onFail(1009);
            return false;
        } catch (Exception e2) {
            e = e2;
            zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = false;
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean b() {
        boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
        IAuthenticationListener iAuthenticationListener;
        byte b = 0;
        try {
            if (this.b.getApplicationContext() != null) {
                this.c = new a(this, b);
                zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.b.getApplicationContext(), this.e.getServiceIntent4Stat("com.oplus.ocs.openauthenticate", "com.oplus.ocs", "com.oplus.ocs.service.OpenAuthenticateService"), this.c, 1);
                try {
                    com.oplus.ocs.base.utils.a.d(this.a, "connect stat state - ".concat(String.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService)));
                    if (!zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService && (iAuthenticationListener = this.d) != null) {
                        iAuthenticationListener.onFail(3);
                        return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                    }
                    return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                } catch (Exception e) {
                    e = e;
                    com.oplus.ocs.base.utils.a.d(this.a, String.format("in bind get an exception %s", e.getMessage()));
                    return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
                }
            }
            IAuthenticationListener iAuthenticationListener2 = this.d;
            if (iAuthenticationListener2 == null) {
                return false;
            }
            iAuthenticationListener2.onFail(1009);
            return false;
        } catch (Exception e2) {
            e = e2;
            zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = false;
        }
    }

    public static /* synthetic */ ServiceConnection c(h hVar) {
        hVar.c = null;
        return null;
    }

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_oplus_ocs_base_common_api_h$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            com.oplus.ocs.base.utils.a.b(h.this.a, "onServiceDisconnected()");
            h.c(h.this);
        }

        public /* synthetic */ a(h hVar, byte b) {
            this();
        }

        public final void com_oplus_ocs_base_common_api_h$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (h.this.e != null) {
                    h.this.e.serviceUnbind();
                }
            } catch (Exception unused) {
            }
        }
    }

    public h(Context context, InternalClient internalClient, IAuthenticationListener iAuthenticationListener) {
        this.b = context;
        this.e = internalClient;
        this.d = iAuthenticationListener;
    }
}
