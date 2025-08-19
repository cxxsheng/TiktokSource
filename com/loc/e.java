package com.loc;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class e {
    public static boolean g;
    public String a;
    public b b;
    public AMapLocation c;
    public a d;
    public Context e;
    public et f;
    public boolean o;
    public boolean p;
    public long q;
    public long r;
    public ey s;

    /* renamed from: t, reason: collision with root package name */
    public long f8233t;
    public int u;
    public j v;
    public List<Messenger> w;
    public HashMap<Messenger, Long> h = new HashMap<>();
    public gb i = null;
    public long j = 0;
    public long k = 0;
    public long x = 0;
    public HashMap<String, Boolean> y = new HashMap<>();
    public String l = null;
    public boolean z = true;
    public String A = "";

    /* renamed from: m, reason: collision with root package name */
    public AMapLocationClientOption f8232m = null;
    public AMapLocationClientOption n = new AMapLocationClientOption();

    public class a extends TransmitHandler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x014a A[Catch: all -> 0x0165, TryCatch #0 {all -> 0x0165, blocks: (B:21:0x0055, B:27:0x0064, B:28:0x0070, B:29:0x007c, B:30:0x0083, B:31:0x008a, B:33:0x008e, B:35:0x0096, B:37:0x00a2, B:39:0x00b7, B:40:0x00be, B:42:0x00c2, B:44:0x00ca, B:46:0x00d6, B:47:0x00df, B:49:0x00e7, B:51:0x00f3, B:52:0x00fb, B:54:0x010a, B:56:0x0110, B:61:0x013b, B:58:0x0124, B:60:0x012a, B:64:0x0155, B:65:0x0161, B:62:0x013f, B:63:0x014a, B:20:0x004e), top: B:70:0x004e }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void com_loc_e$a_fork_by_async_handleMessage(android.os.Message r8) {
            /*
                Method dump skipped, instructions count: 390
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.loc.e.a.com_loc_e$a_fork_by_async_handleMessage(android.os.Message):void");
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_e$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public class b extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public b(String str) {
            super(str);
        }

        public final void com_loc_e$b_fork_by_async_onLooperPrepared() {
            try {
                try {
                    e eVar = e.this;
                    eVar.v = new j(eVar.e);
                } catch (Throwable th) {
                    fv.a(th, "APSManager$ActionThread", "init 2");
                }
                try {
                    fu.b(e.this.e);
                    fu.a(e.this.e);
                } catch (Throwable th2) {
                    fv.a(th2, "APSManager$ActionThread", "init 3");
                }
                e.this.f = new et(false);
                super.onLooperPrepared();
            } catch (Throwable th3) {
                fv.a(th3, "APSManager$ActionThread", "onLooperPrepared");
            }
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_loc_e$b_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                fv.a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    public e(Context context) {
        this.e = context;
    }

    public static ey a(int i, String str) {
        try {
            ey eyVar = new ey("");
            eyVar.setErrorCode(i);
            eyVar.setLocationDetail(str);
            return eyVar;
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        try {
            if (this.o) {
                et etVar = this.f;
                if (etVar != null) {
                    etVar.a();
                    return;
                }
                return;
            }
            fv.a(this.e);
            if (bundle != null) {
                this.n = fv.a(bundle.getBundle("optBundle"));
            }
            this.f.a(this.e);
            this.f.b();
            a(this.n);
            this.f.c();
            this.o = true;
            this.z = true;
            this.A = "";
            List<Messenger> list = this.w;
            if (list == null || list.size() <= 0) {
                return;
            }
            f();
        } catch (Throwable th) {
            this.z = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.A = th.getMessage();
            fv.a(th, "ApsServiceCore", "init");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger) {
        this.h.remove(messenger);
    }

    public static void a(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = i;
                AsyncStackHandler.send(messenger, messageObtain);
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty() || this.p) {
                    return;
                }
                this.p = true;
                b(messenger);
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, AMapLocation aMapLocation, String str, es esVar) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", esVar);
        this.h.put(messenger, Long.valueOf(gd.b()));
        a(messenger, 1, bundle);
    }

    private void a(Messenger messenger, String str, int i) {
        int i2;
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", fu.i() * 3);
        bundle.putInt("I_MIN_GEO_DIS", fu.i());
        bundle.putParcelable("loc", this.c);
        if ("COARSE_LOC".equals(str)) {
            i2 = 103;
        } else {
            if (i != 1) {
                if (i == 12) {
                    a(messenger, 18, bundle);
                    return;
                }
                return;
            }
            i2 = 6;
        }
        a(messenger, i2, bundle);
    }

    private void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            et etVar = this.f;
            if (etVar != null) {
                etVar.a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                g = aMapLocationClientOption.isKillProcess();
                if (this.f8232m != null) {
                    if (aMapLocationClientOption.isOffset() != this.f8232m.isOffset() || aMapLocationClientOption.isNeedAddress() != this.f8232m.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.f8232m.isLocationCacheEnable() || this.f8232m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.r = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.f8232m.isOffset() || this.f8232m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.c = null;
                    }
                }
                this.f8232m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "setExtra");
        }
    }

    public static AMapLocationClientOption b(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOptionA = null;
        try {
            aMapLocationClientOptionA = fv.a(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString("d");
                if (!TextUtils.isEmpty(string)) {
                    p.a(string);
                    return aMapLocationClientOptionA;
                }
            } catch (Throwable th) {
                fv.a(th, "APSManager", "doLocation setUmidToken");
                return aMapLocationClientOptionA;
            }
        } catch (Throwable th2) {
            fv.a(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOptionA;
    }

    public static /* synthetic */ ey b(String str) {
        return a(10, str);
    }

    private void b(Messenger messenger) {
        try {
            this.f.f();
            if (fu.l()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                a(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "initAuth");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Messenger messenger, Bundle bundle) {
        String strK;
        j jVar;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                es esVar = new es();
                esVar.e("conitue");
                AMapLocationClientOption aMapLocationClientOptionB = b(bundle);
                a(aMapLocationClientOptionB);
                if (this.h.containsKey(messenger) && !aMapLocationClientOptionB.isOnceLocation()) {
                    if (gd.b() - this.h.get(messenger).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocationA = null;
                if (!this.z) {
                    this.s = a(9, O.C("init error : ", this.A, "#0901"));
                    esVar.f("#0901");
                    ey eyVar = this.s;
                    a(messenger, eyVar, eyVar.k(), esVar);
                    gb.a((String) null, 2091);
                    return;
                }
                long jB = gd.b();
                if (gd.a(this.s) && jB - this.r < 600) {
                    ey eyVar2 = this.s;
                    a(messenger, eyVar2, eyVar2.k(), esVar);
                    this.f.a(this.s, 3);
                    return;
                }
                esVar.c(gd.b());
                try {
                    ey eyVarA = this.f.a(esVar);
                    this.s = eyVarA;
                    if (eyVarA.getLocationType() == 6 || this.s.getLocationType() == 5) {
                        this.f.a(this.s, 2);
                    } else if (this.s.getLocationType() == 2) {
                        this.f.a(this.s, 3);
                    } else if (this.s.getLocationType() == 4) {
                        this.f.a(this.s, 4);
                    }
                    this.s = this.f.a(this.s);
                } catch (Throwable th) {
                    gb.a((String) null, 2081);
                    esVar.f("#0801");
                    this.s = a(8, O.C("loc error : ", th.getMessage(), "#0801"));
                    fv.a(th, "ApsServiceCore", "run part2");
                }
                if (gd.a(this.s)) {
                    this.r = gd.b();
                }
                if (this.s == null) {
                    this.s = a(8, "loc is null#0801");
                    esVar.f("#0801");
                }
                ey eyVar3 = this.s;
                if (eyVar3 != null) {
                    strK = eyVar3.k();
                    aMapLocationA = this.s.m183clone();
                } else {
                    strK = null;
                }
                try {
                    if (aMapLocationClientOptionB.isLocationCacheEnable() && (jVar = this.v) != null) {
                        aMapLocationA = jVar.a(aMapLocationA, strK, aMapLocationClientOptionB.getLastLocationLifeCycle());
                    }
                } catch (Throwable th2) {
                    fv.a(th2, "ApsServiceCore", "fixLastLocation");
                }
                a(messenger, aMapLocationA, strK, esVar);
            } catch (Throwable th3) {
                fv.a(th3, "ApsServiceCore", "doLocation");
            }
        }
    }

    public static void e() {
        g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (gd.m(this.e)) {
            fx.a();
            return;
        }
        try {
            et etVar = this.f;
            if (etVar != null) {
                etVar.a(this.d);
                this.f.g();
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "startColl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fu.c(this.e);
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final void a() {
        try {
            this.i = new gb();
            b bVar = new b("amapLocCoreThread");
            this.b = bVar;
            ThreadMethodProxy.setPriority(bVar, 5);
            ThreadMethodProxy.start(this.b);
            a aVar = new a(this.b.getLooper());
            QmiHandler.setName2(aVar, "e_a_d");
            this.d = aVar;
            this.w = new ArrayList();
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onCreate");
        }
    }

    public final void a(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra("as")) || (aVar = this.d) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    public final void a(Messenger messenger, Bundle bundle, String str, int i) {
        AMapLocationClientOption aMapLocationClientOptionB;
        AMapLocation aMapLocation;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble("lat");
                double d2 = bundle.getDouble("lon");
                float f = bundle.getFloat("radius");
                long j = bundle.getLong("time");
                if ("FINE_LOC".equals(str)) {
                    if (i == 1) {
                        aMapLocation = new AMapLocation("gps");
                        aMapLocation.setLocationType(1);
                    } else if (i == 12) {
                        aMapLocation = new AMapLocation("network");
                        aMapLocation.setLocationType(12);
                    } else {
                        aMapLocation = null;
                    }
                    aMapLocation.setLatitude(d);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setTime(j);
                    this.f.a(aMapLocation);
                }
                if (fu.h() && (aMapLocationClientOptionB = b(bundle)) != null && aMapLocationClientOptionB.isNeedAddress()) {
                    a(aMapLocationClientOptionB);
                    AMapLocation aMapLocation2 = this.c;
                    if (aMapLocation2 != null) {
                        float fA = gd.a(new double[]{d, d2, aMapLocation2.getLatitude(), this.c.getLongitude()});
                        if (fA < fu.i() * 3) {
                            a(messenger, str, i);
                        }
                        if (fA != -1.0f && (fA <= fu.i() || gd.b() - this.x <= fu.j() * 1000)) {
                            return;
                        }
                    }
                    a(bundle);
                    this.c = this.f.a(d, d2);
                    this.x = gd.b();
                    AMapLocation aMapLocation3 = this.c;
                    if (aMapLocation3 == null || TextUtils.isEmpty(aMapLocation3.getAdCode())) {
                        return;
                    }
                    a(messenger, str, i);
                }
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(this.l)) {
            this.l = fv.b(this.e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.l);
    }

    public final Handler b() {
        return this.d;
    }

    public final void b(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            n.a(this.e, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.a = stringExtra2;
        m.a(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        p.a(stringExtra3);
    }

    public final void c() {
        HashMap<String, Boolean> map;
        if (this.f == null || (map = this.y) == null || map.isEmpty()) {
            return;
        }
        Iterator<Boolean> it = this.y.values().iterator();
        while (it.hasNext()) {
            if (it.next().booleanValue()) {
                this.f.a(true);
                return;
            }
        }
        this.f.a(false);
    }

    public final void d() {
        try {
            HashMap<Messenger, Long> map = this.h;
            if (map != null) {
                map.clear();
                this.h = null;
            }
            try {
                List<Messenger> list = this.w;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                fv.a(th, "apm", "des1");
            }
            j jVar = this.v;
            if (jVar != null) {
                jVar.c();
                this.v = null;
            }
            this.o = false;
            this.p = false;
            this.f.e();
            a aVar = this.d;
            if (aVar != null) {
                QmiHandler.removeCallbacksAndMessages2(aVar, null);
            }
            this.d = null;
            b bVar = this.b;
            if (bVar != null) {
                try {
                    fz.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.b.quit();
                }
            }
            this.b = null;
            if (this.i != null && this.j != 0 && this.k != 0) {
                long jB = gd.b() - this.j;
                gb.a(this.e, this.i.c(this.e), this.i.d(this.e), this.k, jB);
                this.i.e(this.e);
            }
            HashMap<String, Boolean> map2 = this.y;
            if (map2 != null) {
                map2.clear();
                this.y = null;
            }
            gb.a(this.e);
            aw.b();
            if (g) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            fv.a(th2, "apm", "tdest");
        }
    }
}
