package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.coloros.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes46.dex */
public class f implements e {
    public Context b;
    public ServiceConnection c;
    public IAuthenticationListener d;
    public InternalClient e;
    public final String a = "f";
    public com.coloros.ocs.base.IAuthenticationListener f = new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.f.1
        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onFail(int i) {
            if (f.this.d != null) {
                f.this.d.onFail(i);
            }
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onSuccess(CapabilityInfo capabilityInfo) {
            if (f.this.d != null) {
                if (capabilityInfo == null) {
                    f.this.d.onFail(7);
                } else {
                    f.this.d.onSuccess(capabilityInfo);
                }
            }
        }
    };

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
        com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener;
        byte b = 0;
        try {
            if (this.b.getApplicationContext() != null) {
                this.c = new a(this, b);
                Context applicationContext = this.b.getApplicationContext();
                com.coloros.ocs.base.IAuthenticationListener iAuthenticationListener2 = this.f;
                Intent serviceIntent = this.e.getServiceIntent("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService");
                if (iAuthenticationListener2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("internal_binder", iAuthenticationListener2.asBinder());
                    serviceIntent.putExtra("internal_bundle", bundle);
                }
                zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, serviceIntent, this.c, 1);
                try {
                    com.oplus.ocs.base.utils.a.d(this.a, "connect state - ".concat(String.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService)));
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
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener3 = this.d;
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
        com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener;
        byte b = 0;
        try {
            if (this.b.getApplicationContext() != null) {
                this.c = new a(this, b);
                zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.b.getApplicationContext(), this.e.getServiceIntent4Stat("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"), this.c, 1);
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
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener2 = this.d;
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

    public static /* synthetic */ ServiceConnection d(f fVar) {
        fVar.c = null;
        return null;
    }

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_oplus_ocs_base_common_api_f$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            com.oplus.ocs.base.utils.a.b(f.this.a, "onServiceDisconnected()");
            f.d(f.this);
        }

        public /* synthetic */ a(f fVar, byte b) {
            this();
        }

        public final void com_oplus_ocs_base_common_api_f$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (f.this.e != null) {
                    f.this.e.serviceUnbind();
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public f(Context context, InternalClient internalClient, com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener) {
        this.b = context;
        this.e = internalClient;
        this.d = iAuthenticationListener;
    }
}
