package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class an implements ah {
    public static boolean a;

    /* renamed from: a, reason: collision with other field name */
    public volatile int f220a;

    /* renamed from: a, reason: collision with other field name */
    public Context f221a;

    /* renamed from: a, reason: collision with other field name */
    public ServiceConnection f222a;

    /* renamed from: a, reason: collision with other field name */
    public volatile a f223a;

    /* renamed from: a, reason: collision with other field name */
    public final Object f224a = new Object();

    private void a() {
        this.f222a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        int i = 1;
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.f221a, intent, this.f222a, 1)) {
            i = 2;
        }
        this.f220a = i;
    }

    private void a(String str) {
        if (this.f220a != 1 || Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return;
        }
        synchronized (this.f224a) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oppo's ");
                sb.append(str);
                sb.append(" wait...");
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                this.f224a.wait(PageSessionHandleDelay.DEFAULT);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: collision with other method in class */
    public void m1217b() {
        ServiceConnection serviceConnection = this.f222a;
        if (serviceConnection != null) {
            try {
                this.f221a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public boolean mo1211a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() throws NoSuchAlgorithmException {
        try {
            Signature[] signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f221a.getPackageManager(), this.f221a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public String mo1210a() {
        a("getOAID");
        if (this.f223a == null) {
            return null;
        }
        return this.f223a.b;
    }

    public class a {

        /* renamed from: a, reason: collision with other field name */
        public String f225a;
        public String b;
        public String c;
        public String d;

        public a() {
        }
    }

    public class b implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_an$b_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public b() {
        }

        public void com_xiaomi_push_an$b_fork_by_transmit_onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (an.this.f223a != null) {
                return;
            }
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.xiaomi.push.an.b.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String packageName = an.this.f221a.getPackageName();
                        String strB = an.this.b();
                        a aVar = new a();
                        aVar.b = c.a(iBinder, packageName, strB, "OUID");
                        an.this.f223a = aVar;
                        an.this.m1217b();
                        an.this.f220a = 2;
                        synchronized (an.this.f224a) {
                            try {
                                an.this.f224a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        an.this.m1217b();
                        an.this.f220a = 2;
                        synchronized (an.this.f224a) {
                            try {
                                an.this.f224a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        an.this.m1217b();
                        an.this.f220a = 2;
                        synchronized (an.this.f224a) {
                            try {
                                an.this.f224a.notifyAll();
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                    }
                }
            }));
        }
    }

    public an(Context context) {
        this.f221a = context;
        a();
    }

    public static boolean a(Context context) {
        long longVersionCode;
        boolean z;
        boolean z2;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.heytap.openid", 128);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
                } else {
                    longVersionCode = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                }
                if ((packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.flags & 1) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (longVersionCode >= 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a = z2;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static class c {
        public static String a(IBinder iBinder, String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str3);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
