package com.loc;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.UmidtokenInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes41.dex */
public final class d {

    /* renamed from: J, reason: collision with root package name */
    public static boolean f8228J = true;
    public static boolean L;
    public static AtomicBoolean N = new AtomicBoolean(false);
    public static volatile boolean g;
    public Context E;
    public g G;
    public ey a;
    public c c;
    public j l;
    public Intent o;
    public AMapLocationClientOption b = new AMapLocationClientOption();
    public h d = null;
    public k F = null;
    public boolean H = false;
    public volatile boolean I = false;
    public ArrayList<AMapLocationListener> e = new ArrayList<>();
    public boolean f = false;
    public boolean h = true;
    public boolean i = true;
    public boolean j = true;
    public boolean k = true;

    /* renamed from: m, reason: collision with root package name */
    public Messenger f8230m = null;
    public Messenger n = null;
    public int p = 0;
    public boolean K = true;
    public b q = null;
    public boolean r = false;
    public AMapLocationClientOption.AMapLocationMode s = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* renamed from: t, reason: collision with root package name */
    public Object f8231t = new Object();
    public gb u = null;
    public boolean v = false;
    public e w = null;
    public boolean M = false;

    /* renamed from: O, reason: collision with root package name */
    public AMapLocationClientOption f8229O = new AMapLocationClientOption();
    public i P = null;
    public String x = null;
    public ServiceConnection Q = new ServiceConnection() { // from class: com.loc.d.2
        public AsyncContext _async_context;

        public final void com_loc_d$2_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.this.f8230m = new Messenger(iBinder);
                d.this.H = true;
                d.this.v = true;
            } catch (Throwable th) {
                fv.a(th, "ALManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_d$2_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d dVar = d.this;
            dVar.f8230m = null;
            dVar.H = false;
        }
    };
    public AMapLocationQualityReport y = null;
    public boolean z = false;
    public boolean A = false;
    public volatile boolean R = false;
    public a B = null;
    public String C = null;
    public boolean D = false;

    /* renamed from: com.loc.d$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class a extends TransmitHandler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0205: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:95:0x0205 */
        public final void com_loc_d$a_fork_by_async_handleMessage(Message message) {
            String str;
            String str2 = null;
            try {
                super.handleMessage(message);
                if (fu.h) {
                }
                int i = message.what;
                if (i == 11) {
                    d.this.a(message.getData());
                    return;
                }
                if (i == 12) {
                    d.this.b(message);
                    return;
                }
                if (i == 16) {
                    d.this.c(message);
                    return;
                }
                if (i == 1011) {
                    d.this.a(14, (Bundle) null);
                    d.this.g();
                    return;
                }
                try {
                    switch (i) {
                        case 1002:
                            d.this.c((AMapLocationListener) message.obj);
                            break;
                        case 1003:
                            d.this.j();
                            d.this.a(13, (Bundle) null);
                            break;
                        case 1004:
                            d.this.l();
                            d.this.a(14, (Bundle) null);
                            break;
                        case 1005:
                            d.this.d((AMapLocationListener) message.obj);
                            break;
                        default:
                            switch (i) {
                                case 1014:
                                    d.this.a(message);
                                    break;
                                case 1015:
                                    d dVar = d.this;
                                    dVar.d.a(dVar.b);
                                    d.this.a(1025, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                                    break;
                                case 1016:
                                    if (!gd.m(d.this.E)) {
                                        if (!d.this.d.b()) {
                                            d.this.n();
                                            break;
                                        } else {
                                            d.this.a(1016, (Object) null, 1000L);
                                            break;
                                        }
                                    } else {
                                        fx.a();
                                        d.this.r();
                                        break;
                                    }
                                case 1017:
                                    d.this.d.a();
                                    d.this.a(1025);
                                    break;
                                case 1018:
                                    d dVar2 = d.this;
                                    AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                    dVar2.b = aMapLocationClientOption;
                                    if (aMapLocationClientOption != null) {
                                        dVar2.s();
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 1023:
                                            d.this.d(message);
                                            break;
                                        case 1024:
                                            d.this.e(message);
                                            break;
                                        case 1025:
                                            if (d.this.d.f()) {
                                                d.this.d.a();
                                                d dVar3 = d.this;
                                                dVar3.d.a(dVar3.b);
                                            }
                                            d.this.a(1025, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                                            break;
                                        case 1026:
                                            fx.b();
                                            d.this.G.a(d.this.b);
                                            break;
                                        case 1027:
                                            d.this.G.a();
                                            break;
                                        case 1028:
                                            d.this.g((AMapLocation) message.obj);
                                            break;
                                        case 1029:
                                            Bundle bundle = new Bundle();
                                            bundle.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(16, bundle);
                                            break;
                                        case 1030:
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(17, bundle2);
                                            break;
                                        case 1031:
                                            if (d.this.b.isSysNetworkLocEnable()) {
                                                d.this.F.a(d.this.b);
                                                d.this.a(1033, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                                                break;
                                            }
                                            break;
                                        case 1032:
                                            d.this.F.a();
                                            d.this.a(1033);
                                            break;
                                        case 1033:
                                            if (d.this.F.b()) {
                                                d.this.F.a();
                                                d.this.F.a(d.this.b);
                                            }
                                            d.this.a(1033, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                                            break;
                                        case 1034:
                                            Bundle data = message.getData();
                                            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("mapLoc");
                                            es esVar = (es) data.getParcelable("entity");
                                            data.getSerializable("ex");
                                            d.this.a(aMapLocation, esVar);
                                            break;
                                    }
                            }
                    }
                } catch (Throwable th) {
                    th = th;
                    str2 = str;
                    fv.a(th, "AMapLocationManage$MHandlerr", str2);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 == 0) {
                    str2 = "handleMessage";
                }
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_d$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public static class b extends TransmitHandlerThread {
        public CallbackRunnable _d_p;
        public d a;

        public b(String str, d dVar) {
            super(str);
            this.a = dVar;
        }

        public final void com_loc_d$b_fork_by_async_onLooperPrepared() {
            try {
                this.a.l.a();
                ga.a(this.a.E);
                this.a.p();
                d dVar = this.a;
                if (dVar != null && dVar.E != null) {
                    fu.b(this.a.E);
                    fu.a(this.a.E);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_loc_d$b_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public class c extends TransmitHandler {
        public c() {
        }

        public c(Looper looper) {
            super(looper);
        }

        public final void com_loc_d$c_fork_by_async_handleMessage(Message message) {
            c cVar;
            c cVar2;
            try {
                super.handleMessage(message);
                d dVar = d.this;
                if (dVar.r) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Message messageObtainMessage = dVar.B.obtainMessage();
                    messageObtainMessage.what = 11;
                    messageObtainMessage.setData(message.getData());
                    d.this.B.sendMessage(messageObtainMessage);
                    return;
                }
                if (i != 2) {
                    if (i != 17) {
                        if (i == 18) {
                            Bundle data = message.getData();
                            if (d.this.F != null) {
                                d.this.F.a(data);
                                return;
                            }
                            return;
                        }
                        switch (i) {
                            case 5:
                                Bundle data2 = message.getData();
                                data2.putBundle("optBundle", fv.a(d.this.b));
                                d.this.a(10, data2);
                                break;
                            case 6:
                                Bundle data3 = message.getData();
                                h hVar = d.this.d;
                                if (hVar != null) {
                                    hVar.a(data3);
                                    break;
                                }
                                break;
                            case 7:
                                d.this.K = message.getData().getBoolean("ngpsAble");
                                break;
                            case 8:
                                gb.a((String) null, 2141);
                                break;
                            case 9:
                                boolean unused = d.L = message.getData().getBoolean("installMockApp");
                                break;
                            case 10:
                                dVar.a((AMapLocation) message.obj);
                                break;
                            default:
                                switch (i) {
                                    case 13:
                                        ey eyVar = dVar.a;
                                        if (eyVar == null) {
                                            AMapLocation aMapLocation = new AMapLocation("LBS");
                                            aMapLocation.setErrorCode(33);
                                            d.this.a(aMapLocation);
                                            break;
                                        } else {
                                            dVar.a(eyVar);
                                            break;
                                        }
                                    case 14:
                                        Bundle data4 = message.getData();
                                        data4.putBundle("optBundle", fv.a(d.this.b));
                                        d.this.a(18, data4);
                                        break;
                                    case 15:
                                        break;
                                    default:
                                        switch (i) {
                                            case 100:
                                                gb.a((String) null, 2155);
                                                break;
                                            case 102:
                                                Bundle data5 = message.getData();
                                                data5.putBundle("optBundle", fv.a(d.this.b));
                                                d.this.a(15, data5);
                                                break;
                                            case 103:
                                                Bundle data6 = message.getData();
                                                if (d.this.G != null) {
                                                    d.this.G.a(data6);
                                                    break;
                                                }
                                                break;
                                        }
                                        Message messageObtain = Message.obtain();
                                        messageObtain.what = 1028;
                                        messageObtain.obj = message.obj;
                                        d.this.B.sendMessage(messageObtain);
                                        if (d.this.f8229O != null && d.this.f8229O.getCacheCallBack() && (cVar2 = d.this.c) != null) {
                                            QmiHandler.removeMessages2(cVar2, 13);
                                            break;
                                        }
                                        break;
                                }
                        }
                        return;
                    }
                    gb.a((String) null, 2131);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 16;
                    messageObtain2.obj = message.obj;
                    d.this.B.sendMessage(messageObtain2);
                    return;
                }
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 12;
                messageObtain3.obj = message.obj;
                d.this.B.sendMessage(messageObtain3);
                if (d.this.f8229O == null || !d.this.f8229O.getCacheCallBack() || (cVar = d.this.c) == null) {
                    return;
                }
                QmiHandler.removeMessages2(cVar, 13);
            } catch (Throwable th) {
                fv.a(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_d$c_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public d(Context context, Intent intent, Looper looper) {
        this.o = null;
        this.E = context;
        this.o = intent;
        b(looper);
    }

    private a a(Looper looper) {
        a aVar;
        synchronized (this.f8231t) {
            a aVar2 = new a(looper);
            QmiHandler.setName2(aVar2, "d_a_B");
            aVar = aVar2;
            this.B = aVar;
        }
        return aVar;
    }

    private ey a(et etVar, boolean z) {
        if (!this.b.isLocationCacheEnable()) {
            return null;
        }
        try {
            return etVar.b(z);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        synchronized (this.f8231t) {
            a aVar = this.B;
            if (aVar != null) {
                QmiHandler.removeMessages2(aVar, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.f8230m = null;
                    this.H = false;
                }
                fv.a(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = fv.b(this.E);
        }
        bundle.putString("c", this.x);
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = this.n;
        Messenger messenger = this.f8230m;
        if (messenger != null) {
            AsyncStackHandler.send(messenger, messageObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Object obj, long j) {
        synchronized (this.f8231t) {
            if (this.B != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = i;
                if (obj instanceof Bundle) {
                    messageObtain.setData((Bundle) obj);
                } else {
                    messageObtain.obj = obj;
                }
                this.B.sendMessageDelayed(messageObtain, j);
            }
        }
    }

    public static void a(final Context context) {
        if (N.compareAndSet(false, true)) {
            ct.a().b(new cu() { // from class: com.loc.d.1
                public CallbackRunnable _d_p;

                @Override // com.loc.cu
                public final void a() {
                    p.l();
                    p.a(context);
                    p.f(context);
                }
            });
        }
    }

    private void a(Intent intent) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.E, intent, this.Q, 1);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startServiceImpl");
        }
    }

    private void a(Intent intent, boolean z) {
        Context context = this.E;
        if (context != null) {
            if (Build.VERSION.SDK_INT < 26 || !z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            } else {
                if (!t()) {
                    return;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.E.getClass().getMethod("startForegroundService", Intent.class), this.E, new Object[]{intent});
                } catch (Throwable unused) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.E, intent);
                }
            }
            this.D = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.os.Bundle r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L33
            java.lang.Class<com.amap.api.location.AMapLocation> r0 = com.amap.api.location.AMapLocation.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L84
            r7.setClassLoader(r0)     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = "loc"
            android.os.Parcelable r3 = r7.getParcelable(r0)     // Catch: java.lang.Throwable -> L84
            com.amap.api.location.AMapLocation r3 = (com.amap.api.location.AMapLocation) r3     // Catch: java.lang.Throwable -> L84
            r3.getLongitude()     // Catch: java.lang.Throwable -> L84
            r3.getLatitude()     // Catch: java.lang.Throwable -> L84
            com.loc.fx.c()     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = "lbs"
            r3.setProvider(r0)     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = "nb"
            java.lang.String r0 = r7.getString(r0)     // Catch: java.lang.Throwable -> L84
            r6.C = r0     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = "statics"
            android.os.Parcelable r2 = r7.getParcelable(r0)     // Catch: java.lang.Throwable -> L84
            com.loc.es r2 = (com.loc.es) r2     // Catch: java.lang.Throwable -> L84
            goto L36
        L33:
            r2 = r4
            r3 = r4
            goto L51
        L36:
            int r0 = r3.getErrorCode()     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L51
            com.loc.h r0 = r6.d     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L51
            r0.c()     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r3.getAdCode()     // Catch: java.lang.Throwable -> L82
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L51
            com.loc.h.y = r3     // Catch: java.lang.Throwable -> L82
            com.loc.k.y = r3     // Catch: java.lang.Throwable -> L82
        L51:
            com.loc.h r1 = r6.d     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L5b
            java.lang.String r0 = r6.C     // Catch: java.lang.Throwable -> L82
            com.amap.api.location.AMapLocation r3 = r1.a(r3, r0)     // Catch: java.lang.Throwable -> L82
        L5b:
            com.loc.k r0 = r6.F     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7f
            boolean r0 = com.loc.gd.a(r3)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L77
            com.amap.api.location.AMapLocationClientOption r0 = r6.b     // Catch: java.lang.Throwable -> L82
            boolean r0 = r0.isNeedAddress()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7f
            java.lang.String r0 = r3.getAdCode()     // Catch: java.lang.Throwable -> L82
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7f
        L77:
            com.loc.k r1 = r6.F     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r6.C     // Catch: java.lang.Throwable -> L82
            com.amap.api.location.AMapLocation r3 = r1.a(r3, r0)     // Catch: java.lang.Throwable -> L82
        L7f:
            r5 = r4
            r4 = r3
            goto L8d
        L82:
            r5 = move-exception
            goto L86
        L84:
            r5 = move-exception
            r2 = r4
        L86:
            java.lang.String r1 = "AmapLocationManager"
            java.lang.String r0 = "resultLbsLocationSuccess"
            com.loc.fv.a(r5, r1, r0)
        L8d:
            boolean r0 = com.loc.gd.a(r4)
            if (r0 == 0) goto L9a
            r0 = 0
            r6.M = r0
            r6.a(r4, r2)
            return
        L9a:
            r0 = 1
            r6.M = r0
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "mapLoc"
            r3.putParcelable(r0, r4)
            java.lang.String r0 = "entity"
            r3.putParcelable(r0, r2)
            java.lang.String r0 = "ex"
            r3.putSerializable(r0, r5)
            r2 = 1034(0x40a, float:1.449E-42)
            r0 = 10000(0x2710, double:4.9407E-320)
            r6.a(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.d.a(android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            f(aMapLocation);
            if (this.l.a(aMapLocation, string)) {
                this.l.d();
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doSaveLastLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    gb.a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.d.b() || "network".equalsIgnoreCase(aMapLocation.getProvider()) || !this.F.c()) {
                aMapLocation.setAltitude(gd.c(aMapLocation.getAltitude()));
                aMapLocation.setBearing(gd.a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(gd.a(aMapLocation.getSpeed()));
                c(aMapLocation);
                b(aMapLocation);
                aMapLocation.getProvider();
                aMapLocation.getLongitude();
                aMapLocation.getLatitude();
                fx.c();
                Iterator<AMapLocationListener> it = this.e.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(AMapLocation aMapLocation, es esVar) {
        try {
            fx.c();
            if (aMapLocation == null) {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            }
            if (this.y == null) {
                this.y = new AMapLocationQualityReport();
            }
            this.y.setLocationMode(this.b.getLocationMode());
            h hVar = this.d;
            if (hVar != null) {
                this.y.setGPSSatellites(hVar.e());
                this.y.setGpsStatus(this.d.d());
            }
            this.y.setWifiAble(gd.g(this.E));
            this.y.setNetworkType(gd.h(this.E));
            if (aMapLocation.getLocationType() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
                this.y.setNetUseTime(0L);
            }
            if (esVar != null) {
                this.y.setNetUseTime(esVar.a());
            }
            this.y.setInstallHighDangerMockApp(L);
            aMapLocation.setLocationQualityReport(this.y);
            try {
                if (this.I) {
                    a(aMapLocation, this.C);
                    if (esVar != null) {
                        esVar.d(gd.b());
                    }
                    gb.a(this.E, aMapLocation, esVar);
                    gb.a(this.E, aMapLocation);
                    d(aMapLocation.m183clone());
                    ga.a(this.E).a(aMapLocation);
                    ga.a(this.E).b();
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "handlerLocation part2");
            }
            if (this.r) {
                return;
            }
            if (this.b.isOnceLocation()) {
                l();
                a(14, (Bundle) null);
            }
        } catch (Throwable th2) {
            fv.a(th2, "ALManager", "handlerLocation part3");
        }
    }

    private void a(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        a(1014, bundle, 0L);
    }

    public static void a(et etVar) {
        try {
            etVar.d();
            AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
            aMapLocationClientOption.setNeedAddress(false);
            etVar.a(aMapLocationClientOption);
            etVar.a(true, new es());
        } catch (Throwable th) {
            fv.a(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    private void a(et etVar, es esVar) {
        try {
            etVar.a(this.E);
            etVar.a(this.b);
            etVar.b(esVar);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "initApsBase");
        }
    }

    public static void a(et etVar, ey eyVar) {
        if (eyVar != null) {
            try {
                if (eyVar.getErrorCode() == 0) {
                    etVar.b(eyVar);
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(11:95|3|89|4|(1:6)|99|9|(1:11)|14|96|15)|(5:17|(1:31)(2:19|(3:21|(2:23|(1:27))|31))|101|81|82)(1:28)|32|(21:(1:35)(1:36)|93|37|(2:39|(1:43))|44|(1:46)|111|51|(1:55)|97|58|(1:62)|103|63|(1:65)|66|(1:68)|(1:75)|101|81|82)(1:49)|91|50|111|51|(2:53|55)|97|58|(2:60|62)|103|63|(0)|66|(0)|(2:73|75)|101|81|82|(2:(0)|(1:108))) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|95|3|89|4|(1:6)|99|9|(1:11)|14|96|15|(5:17|(1:31)(2:19|(3:21|(2:23|(1:27))|31))|101|81|82)(1:28)|32|(21:(1:35)(1:36)|93|37|(2:39|(1:43))|44|(1:46)|111|51|(1:55)|97|58|(1:62)|103|63|(1:65)|66|(1:68)|(1:75)|101|81|82)(1:49)|91|50|111|51|(2:53|55)|97|58|(2:60|62)|103|63|(0)|66|(0)|(2:73|75)|101|81|82|(2:(0)|(1:108))) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00dd, code lost:
    
        com.loc.fv.a(r1, "ALManager", "fixLastLocation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0116, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0117, code lost:
    
        com.loc.fv.a(r1, "ALManager", "apsLocation:callback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012a, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fa A[Catch: all -> 0x0116, TryCatch #8 {all -> 0x0116, blocks: (B:63:0x00f3, B:65:0x00fa, B:66:0x010d, B:68:0x0112), top: B:103:0x00f3, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0112 A[Catch: all -> 0x0116, TRY_LEAVE, TryCatch #8 {all -> 0x0116, blocks: (B:63:0x00f3, B:65:0x00fa, B:66:0x010d, B:68:0x0112), top: B:103:0x00f3, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.loc.ey b(com.loc.et r13) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.d.b(com.loc.et):com.loc.ey");
    }

    private void b(Looper looper) {
        c cVar;
        try {
            if (looper != null) {
                c cVar2 = new c(looper);
                QmiHandler.setName2(cVar2, "d_b_c");
                cVar = cVar2;
            } else if (Looper.myLooper() == null) {
                c cVar3 = new c(this.E.getMainLooper());
                QmiHandler.setName2(cVar3, "d_b_c");
                cVar = cVar3;
            } else {
                c cVar4 = new c();
                QmiHandler.setName2(cVar4, "d_b_c");
                cVar = cVar4;
            }
            this.c = cVar;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "init 1");
        }
        try {
            try {
                this.l = new j(this.E);
            } catch (Throwable th2) {
                fv.a(th2, "ALManager", "init 2");
            }
            b bVar = new b("amapLocManagerThread", this);
            this.q = bVar;
            ThreadMethodProxy.setPriority(bVar, 5);
            ThreadMethodProxy.start(this.q);
            this.B = a(this.q.getLooper());
        } catch (Throwable th3) {
            fv.a(th3, "ALManager", "init 5");
        }
        try {
            this.d = new h(this.E, this.c);
            this.F = new k(this.E, this.c);
            this.G = new g(this.E, this.c);
        } catch (Throwable th4) {
            fv.a(th4, "ALManager", "init 3");
        }
        if (this.u == null) {
            this.u = new gb();
        }
        a(this.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            fx.c();
            if (this.h && this.f8230m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.h = false;
            }
            a(aMapLocation, (es) null);
            a(1025);
            a(1025, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    public static void b(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.getLocationType() || 4 == aMapLocation.getLocationType()) {
                long time = aMapLocation.getTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > time) {
                    aMapLocation.setTime(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            fx.c();
            if (this.j && this.f8230m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.j = false;
            }
            if (this.M) {
                a(1034);
                a(aMapLocation, (es) null);
            }
            a(1033);
            a(1033, (Object) null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultNetworkLocationSuccess");
        }
    }

    private void c(AMapLocation aMapLocation) {
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                StringBuilder sb = TextUtils.isEmpty(locationDetail) ? new StringBuilder() : new StringBuilder(locationDetail);
                boolean zC = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean zC2 = gd.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean zC3 = gd.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean zC4 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean zC5 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean zC6 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(zC ? "#pm1" : "#pm0");
                String str = ProfileManager.VERSION;
                sb.append(zC2 ? ProfileManager.VERSION : "0");
                sb.append(zC3 ? ProfileManager.VERSION : "0");
                sb.append(zC4 ? ProfileManager.VERSION : "0");
                sb.append(zC5 ? ProfileManager.VERSION : "0");
                if (!zC6) {
                    str = "0";
                }
                sb.append(str);
                aMapLocation.setLocationDetail(sb.toString());
            } catch (Throwable unused) {
                fx.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener == null) {
            throw new IllegalArgumentException("listener参数不能为null");
        }
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        if (this.e.contains(aMapLocationListener)) {
            return;
        }
        this.e.add(aMapLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt("i", 0);
            Notification notification = (Notification) data.getParcelable("h");
            Intent intentQ = q();
            intentQ.putExtra("i", i);
            intentQ.putExtra("h", notification);
            intentQ.putExtra("g", 1);
            a(intentQ, true);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    private void d(AMapLocation aMapLocation) {
        Message messageObtainMessage = this.c.obtainMessage();
        messageObtainMessage.what = 10;
        messageObtainMessage.obj = aMapLocation;
        this.c.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AMapLocationListener aMapLocationListener) {
        if (!this.e.isEmpty() && this.e.contains(aMapLocationListener)) {
            this.e.remove(aMapLocationListener);
        }
        if (this.e.isEmpty()) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean("j", true);
            Intent intentQ = q();
            intentQ.putExtra("j", z);
            intentQ.putExtra("g", 2);
            a(intentQ, false);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    private synchronized void e(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                fv.a(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.y == null) {
            this.y = new AMapLocationQualityReport();
        }
        this.y.setLocationMode(this.b.getLocationMode());
        if (this.G != null) {
            this.y.setGPSSatellites(aMapLocation.getSatellites());
            this.y.setGpsStatus(this.G.b());
        }
        this.y.setWifiAble(gd.g(this.E));
        this.y.setNetworkType(gd.h(this.E));
        this.y.setNetUseTime(0L);
        this.y.setInstallHighDangerMockApp(L);
        aMapLocation.setLocationQualityReport(this.y);
        try {
            if (this.I) {
                gb.a(this.E, aMapLocation);
                d(aMapLocation.m183clone());
                ga.a(this.E).a(aMapLocation);
                ga.a(this.E).b();
            }
        } catch (Throwable th2) {
            fv.a(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.r) {
            return;
        }
        if (this.G != null) {
            l();
        }
        a(14, (Bundle) null);
    }

    private void f(AMapLocation aMapLocation) {
        AMapLocation aMapLocationA;
        if (aMapLocation == null) {
            return;
        }
        try {
            fm fmVar = j.b;
            if (fmVar == null) {
                j jVar = this.l;
                aMapLocationA = jVar != null ? jVar.b() : null;
            } else {
                aMapLocationA = fmVar.a();
            }
            gb.a(aMapLocationA, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(AMapLocation aMapLocation) {
        try {
            if (this.i && this.f8230m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.i = false;
            }
            e(aMapLocation);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    private void h() {
        synchronized (this.f8231t) {
            a aVar = this.B;
            if (aVar != null) {
                QmiHandler.removeCallbacksAndMessages2(aVar, null);
            }
            this.B = null;
        }
    }

    private boolean i() {
        int i = 0;
        while (this.f8230m == null) {
            try {
                Thread.sleep(100L);
                i++;
                if (i >= 50) {
                    break;
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.f8230m != null) {
            return true;
        }
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(10);
        aMapLocation.setLocationDetail(!gd.k(this.E.getApplicationContext()) ? "请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003" : "启动ApsServcie失败#1001");
        bundle.putParcelable("loc", aMapLocation);
        messageObtain.setData(bundle);
        messageObtain.what = 1;
        this.c.sendMessage(messageObtain);
        gb.a((String) null, !gd.k(this.E.getApplicationContext()) ? 2103 : 2101);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 ? !(i >= 31 ? gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O") : i < 29 || ((this.E.getApplicationInfo().targetSdkVersion < 29 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (this.E.getApplicationInfo().targetSdkVersion >= 29 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) : !(gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O"))) {
            k();
            return;
        }
        if (this.b == null) {
            this.b = new AMapLocationClientOption();
        }
        if (this.I) {
            return;
        }
        this.I = true;
        fx.c();
        long gpsFirstTimeout = 0;
        a(1029, (Object) null, 0L);
        int i2 = AnonymousClass3.a[this.b.getLocationMode().ordinal()];
        if (i2 == 1) {
            a(1027, (Object) null, 0L);
            a(1017, (Object) null, 0L);
            a(1016, (Object) null, 0L);
            a(1031, (Object) null, 0L);
            return;
        }
        if (i2 == 2) {
            if (gd.m(this.E)) {
                a(1016);
                a(1017, (Object) null, 0L);
                a(1032, (Object) null, 0L);
                a(1026, (Object) null, 0L);
                return;
            }
            a(1016);
            a(1027, (Object) null, 0L);
            a(1032, (Object) null, 0L);
            a(1015, (Object) null, 0L);
            return;
        }
        if (i2 == 3) {
            if (gd.m(this.E)) {
                a(1016);
                a(1017, (Object) null, 0L);
                a(1032, (Object) null, 0L);
                a(1026, (Object) null, 0L);
                return;
            }
            a(1027, (Object) null, 0L);
            a(1015, (Object) null, 0L);
            if (this.b.isGpsFirst() && this.b.isOnceLocation()) {
                gpsFirstTimeout = this.b.getGpsFirstTimeout();
            }
            a(1016, (Object) null, gpsFirstTimeout);
            a(1031, (Object) null, gpsFirstTimeout);
        }
    }

    private void k() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.y == null) {
            this.y = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.y = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.y.setGPSSatellites(0);
        this.y.setLocationMode(this.b.getLocationMode());
        this.y.setWifiAble(gd.g(this.E));
        this.y.setNetworkType(gd.h(this.E));
        this.y.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.y);
        gb.a((String) null, 2121);
        d(aMapLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            fx.c();
            a(1025);
            a(1033);
            h hVar = this.d;
            if (hVar != null) {
                hVar.a();
            }
            k kVar = this.F;
            if (kVar != null) {
                kVar.a();
            }
            g gVar = this.G;
            if (gVar != null) {
                gVar.a();
            }
            a(1016);
            a(1030, (Object) null, 0L);
            this.I = false;
            this.p = 0;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopLocation");
        }
    }

    private void m() {
        ey eyVarB = b(new et(true));
        if (i()) {
            Bundle bundle = new Bundle();
            String str = (eyVarB == null || !(eyVarB.getLocationType() == 2 || eyVarB.getLocationType() == 4)) ? "0" : ProfileManager.VERSION;
            bundle.putBundle("optBundle", fv.a(this.b));
            bundle.putString("isCacheLoc", str);
            a(0, bundle);
            if (this.I) {
                a(13, (Bundle) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            if (f8228J || !(this.v || this.R)) {
                f8228J = false;
                this.R = true;
                m();
            } else {
                try {
                    if (this.v && !a() && !this.A) {
                        this.A = true;
                        p();
                    }
                } catch (Throwable th) {
                    this.A = true;
                    fv.a(th, "ALManager", "doLBSLocation reStartService");
                }
                if (i()) {
                    this.A = false;
                    Bundle bundle = new Bundle();
                    bundle.putBundle("optBundle", fv.a(this.b));
                    bundle.putString("d", UmidtokenInfo.getUmidtoken());
                    if (!this.d.b()) {
                        a(1, bundle);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                fv.a(th2, "ALManager", "doLBSLocation");
                try {
                    if (this.b.isOnceLocation()) {
                        return;
                    }
                    o();
                } catch (Throwable unused) {
                }
            } finally {
                try {
                    if (!this.b.isOnceLocation()) {
                        o();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private void o() {
        if (this.b.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            a(1016, (Object) null, this.b.getInterval() >= 1000 ? this.b.getInterval() : 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        try {
            if (this.n == null) {
                this.n = new Messenger(this.c);
            }
            a(q());
        } catch (Throwable unused) {
        }
    }

    private Intent q() {
        String apikey;
        if (this.o == null) {
            this.o = new Intent(this.E, (Class<?>) APSService.class);
        }
        try {
            apikey = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : m.f(this.E);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startServiceImpl p2");
            apikey = "";
        }
        this.o.putExtra("a", apikey);
        this.o.putExtra("b", m.c(this.E));
        this.o.putExtra("d", UmidtokenInfo.getUmidtoken());
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            new es().f("#2001");
            gb.a((String) null, 2153);
            ey eyVar = new ey("");
            eyVar.setErrorCode(20);
            eyVar.setLocationDetail("模糊权限下不支持低功耗定位#2001");
            g(eyVar);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "apsLocation:callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        gb gbVar;
        Context context;
        int i;
        this.d.b(this.b);
        this.G.b(this.b);
        if (this.I && !this.b.getLocationMode().equals(this.s)) {
            l();
            j();
        }
        this.s = this.b.getLocationMode();
        if (this.u != null) {
            if (this.b.isOnceLocation()) {
                gbVar = this.u;
                context = this.E;
                i = 0;
            } else {
                gbVar = this.u;
                context = this.E;
                i = 1;
            }
            gbVar.a(context, i);
            this.u.a(this.E, this.b);
        }
    }

    private boolean t() {
        if (gd.j(this.E)) {
            if (fz.b(((Application) this.E.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE") != 0) {
                return false;
            }
        }
        return true;
    }

    public final void a(int i, Notification notification) {
        if (i == 0 || notification == null) {
            return;
        }
        try {
            if (this.k && this.f8230m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.b));
                a(0, bundle);
                this.k = false;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("i", i);
            bundle2.putParcelable("h", notification);
            a(1023, bundle2, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final void a(WebView webView) {
        if (this.P == null) {
            this.P = new i(this.E, webView);
        }
        this.P.a();
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.f8229O = aMapLocationClientOption.m184clone();
            a(1018, aMapLocationClientOption.m184clone(), 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "setLocationOption");
        }
    }

    public final void a(AMapLocationListener aMapLocationListener) {
        try {
            a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "setLocationListener");
        }
    }

    public final void a(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("j", z);
            a(1024, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final boolean a() {
        return this.H;
    }

    public final void b() {
        c cVar;
        try {
            if (this.f8229O.getCacheCallBack() && (cVar = this.c) != null) {
                cVar.sendEmptyMessageDelayed(13, this.f8229O.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startLocation");
        }
    }

    public final void b(AMapLocationListener aMapLocationListener) {
        try {
            a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "unRegisterLocationListener");
        }
    }

    public final void c() {
        try {
            a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopLocation");
        }
    }

    public final void d() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
            a(1011, (Object) null, 0L);
            this.r = true;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "onDestroy");
        }
    }

    public final AMapLocation e() {
        AMapLocation aMapLocationB = null;
        try {
            j jVar = this.l;
            if (jVar != null && (aMapLocationB = jVar.b()) != null) {
                aMapLocationB.setTrustedLevel(3);
                return aMapLocationB;
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "getLastKnownLocation");
        }
        return aMapLocationB;
    }

    public final void f() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopAssistantLocation");
        }
    }

    public final void g() {
        a(12, (Bundle) null);
        this.h = true;
        this.j = true;
        this.i = true;
        this.k = true;
        this.H = false;
        this.v = false;
        l();
        gb gbVar = this.u;
        if (gbVar != null) {
            gbVar.b(this.E);
        }
        ga.a(this.E).a();
        gb.a(this.E);
        e eVar = this.w;
        if (eVar != null) {
            eVar.b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.Q;
            if (serviceConnection != null) {
                this.E.unbindService(serviceConnection);
            }
        }
        try {
            if (this.D) {
                this.E.stopService(q());
            }
        } catch (Throwable unused) {
        }
        this.D = false;
        ArrayList<AMapLocationListener> arrayList = this.e;
        if (arrayList != null) {
            arrayList.clear();
            this.e = null;
        }
        this.Q = null;
        h();
        b bVar = this.q;
        if (bVar != null) {
            try {
                fz.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.q.quit();
            }
        }
        this.q = null;
        c cVar = this.c;
        if (cVar != null) {
            QmiHandler.removeCallbacksAndMessages2(cVar, null);
        }
        j jVar = this.l;
        if (jVar != null) {
            jVar.c();
            this.l = null;
        }
    }
}
