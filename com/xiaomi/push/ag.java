package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class ag implements ah {
    public static boolean a;

    /* renamed from: a, reason: collision with other field name */
    public volatile int f198a;

    /* renamed from: a, reason: collision with other field name */
    public Context f199a;

    /* renamed from: a, reason: collision with other field name */
    public ServiceConnection f200a;

    /* renamed from: a, reason: collision with other field name */
    public final Object f201a = new Object();

    /* renamed from: a, reason: collision with other field name */
    public volatile String f202a;
    public volatile String b;

    /* renamed from: b, reason: collision with other field name */
    public volatile boolean f203b;

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f200a;
        if (serviceConnection != null) {
            try {
                this.f199a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1211a() {
        return a;
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a, reason: collision with other method in class */
    public String mo1210a() {
        a("getOAID");
        return this.f202a;
    }

    private void a() {
        this.f200a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(HuaweiApiAvailability.SERVICES_PACKAGE);
        int i = 1;
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.f199a, intent, this.f200a, 1)) {
            i = 2;
        }
        this.f198a = i;
    }

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_ag$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public a() {
        }

        public void com_xiaomi_push_ag$a_fork_by_transmit_onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.xiaomi.push.ag.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ag.this.f202a = b.a(iBinder);
                        ag.this.f203b = b.m1212a(iBinder);
                        ag.this.b();
                        ag.this.f198a = 2;
                        synchronized (ag.this.f201a) {
                            try {
                                ag.this.f201a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        ag.this.b();
                        ag.this.f198a = 2;
                        synchronized (ag.this.f201a) {
                            try {
                                ag.this.f201a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        ag.this.b();
                        ag.this.f198a = 2;
                        synchronized (ag.this.f201a) {
                            try {
                                ag.this.f201a.notifyAll();
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                    }
                }
            }));
        }
    }

    public ag(Context context) {
        this.f199a = context;
        a();
    }

    public static class b {
        /* renamed from: a, reason: collision with other method in class */
        public static boolean m1212a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                boolean z = false;
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                if (parcelObtain2.readInt() != 0) {
                    z = true;
                }
                return z;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public static String a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    private void a(String str) {
        if (this.f198a == 1 && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            synchronized (this.f201a) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("huawei's ");
                    sb.append(str);
                    sb.append(" wait...");
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    this.f201a.wait(PageSessionHandleDelay.DEFAULT);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static boolean a(Context context) {
        boolean z;
        boolean z2;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), HuaweiApiAvailability.SERVICES_PACKAGE, 128);
            if ((packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.flags & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode >= 20602000) {
                z2 = true;
            } else {
                z2 = false;
            }
            a = z2;
        } catch (Exception unused) {
        }
        if (!z) {
            return false;
        }
        return true;
    }
}
