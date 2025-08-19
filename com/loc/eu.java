package com.loc;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.LocationProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.loc.bm;
import com.loc.dc;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* loaded from: classes41.dex */
public final class eu implements eo {
    public static long k;
    public Context a;
    public dy d;
    public bx e;
    public Handler g;
    public LocationManager h;
    public a i;
    public ArrayList<de> f = new ArrayList<>();
    public fj b = null;
    public fd c = null;
    public volatile boolean j = false;

    /* loaded from: classes30.dex */
    public static class a implements LocationListener {
        public AsyncContext _async_context;
        public eu a;

        public a(eu euVar) {
            this.a = euVar;
        }

        public final void a() {
            this.a = null;
        }

        public final void a(eu euVar) {
            this.a = euVar;
        }

        public final void com_loc_eu$a_fork_by_transmit_onLocationChanged(Location location) {
            try {
                eu euVar = this.a;
                if (euVar != null) {
                    euVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(1261565767);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/loc/eu$a", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_eu$a_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public class b extends cu {
        public CallbackRunnable _d_p;
        public int b;
        public Location c;

        public b(int i) {
            this.b = i;
        }

        public b(eu euVar, Location location) {
            this(1);
            this.c = location;
        }

        private void b() {
            try {
                fx.a();
                if (this.c != null && eu.this.j) {
                    if (gd.m(eu.this.a)) {
                        fx.a();
                        return;
                    }
                    Bundle extras = this.c.getExtras();
                    int i = extras != null ? extras.getInt("satellites") : 0;
                    if (gd.a(this.c, i)) {
                        return;
                    }
                    fj fjVar = eu.this.b;
                    if (fjVar != null && !fjVar.s) {
                        fjVar.f();
                    }
                    ArrayList<ei> arrayListA = eu.this.b.a();
                    List<eb> listA = eu.this.c.a();
                    dc.a aVar = new dc.a();
                    eh ehVar = new eh();
                    ehVar.i = this.c.getAccuracy();
                    ehVar.f = this.c.getAltitude();
                    ehVar.d = this.c.getLatitude();
                    ehVar.h = this.c.getBearing();
                    ehVar.e = this.c.getLongitude();
                    ehVar.j = this.c.isFromMockProvider();
                    ehVar.a = this.c.getProvider();
                    ehVar.g = this.c.getSpeed();
                    ehVar.l = (byte) i;
                    ehVar.b = System.currentTimeMillis();
                    ehVar.c = this.c.getTime();
                    ehVar.k = this.c.getTime();
                    aVar.a = ehVar;
                    aVar.b = arrayListA;
                    WifiInfo wifiInfoC = eu.this.b.c();
                    if (wifiInfoC != null) {
                        aVar.c = ei.a(fg.a(wifiInfoC));
                    }
                    aVar.d = fj.z;
                    aVar.f = this.c.getTime();
                    aVar.g = (byte) p.i(eu.this.a);
                    aVar.h = p.n(eu.this.a);
                    aVar.e = eu.this.b.l();
                    aVar.j = gd.a(eu.this.a);
                    aVar.i = listA;
                    de deVarA = dy.a(aVar);
                    if (deVarA == null) {
                        return;
                    }
                    synchronized (eu.this.f) {
                        eu.this.f.add(deVarA);
                        if (eu.this.f.size() >= 5) {
                            eu.this.e();
                        }
                    }
                    eu.this.d();
                }
            } catch (Throwable th) {
                fv.a(th, "cl", "coll");
            }
        }

        private void c() {
            fx.a();
            if (gd.m(eu.this.a)) {
                fx.a();
                return;
            }
            bm bmVarA = null;
            try {
                long unused = eu.k = System.currentTimeMillis();
                if (eu.this.e.f.c()) {
                    bmVarA = bm.a(new File(eu.this.e.a), eu.this.e.b);
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrF = eu.f();
                    if (bArrF == null) {
                        try {
                            bmVarA.close();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    List listB = eu.b(bmVarA, eu.this.e, arrayList, bArrF);
                    if (listB == null || listB.size() == 0) {
                        try {
                            bmVarA.close();
                            return;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    eu.this.e.f.a(true);
                    if (dy.a(y.b(dy.a(fk.a(bArrF), q.b(bArrF, dy.a(), y.c()), listB)))) {
                        eu.b(bmVarA, arrayList);
                    }
                    if (bmVarA != null) {
                        try {
                            bmVarA.close();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    aw.b(th, "leg", "uts");
                    if (bmVarA != null) {
                        try {
                            bmVarA.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th2) {
                    if (bmVarA != null) {
                        try {
                            bmVarA.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    throw th2;
                }
            }
        }

        @Override // com.loc.cu
        public final void a() {
            int i = this.b;
            if (i == 1) {
                b();
            } else if (i == 2) {
                c();
            } else if (i == 3) {
                eu.this.g();
            }
        }
    }

    public eu(Context context) {
        this.a = context;
        bx bxVar = new bx();
        this.e = bxVar;
        cd.a(this.a, bxVar, au.k, 100, 1024000, "0");
        bx bxVar2 = this.e;
        int i = fu.g;
        boolean z = fu.e;
        int i2 = fu.f;
        bxVar2.f = new cp(context, i, "kKey", new cn(context, z, i2, i2 * 10, "carrierLocKey"));
        this.e.e = new bf();
    }

    public static int a(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static byte[] a(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static List<de> b(bm bmVar, bx bxVar, List<String> list, byte[] bArr) {
        String[] list2;
        bm.b bVarA;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            File fileB = bmVar.b();
            if (fileB == null || !fileB.exists() || (list2 = fileB.list()) == null) {
                return arrayList;
            }
            int length = list2.length;
            char c = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = list2[i];
                if (str2.contains(".0")) {
                    InputStream inputStreamA = null;
                    try {
                        str = str2.split("\\.")[c];
                        bVarA = bmVar.a(str);
                    } catch (Throwable unused) {
                        bVarA = null;
                    }
                    if (bVarA != null) {
                        try {
                            inputStreamA = bVarA.a();
                        } catch (Throwable unused2) {
                            if (inputStreamA != null) {
                                try {
                                    inputStreamA.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (bVarA != null) {
                                bVarA.close();
                            }
                            i++;
                            c = 0;
                        }
                        if (inputStreamA == null) {
                            try {
                                bVarA.close();
                            } catch (Throwable unused4) {
                            }
                        } else {
                            byte[] bArr2 = new byte[2];
                            inputStreamA.read(bArr2);
                            int iB = gd.b(bArr2);
                            if (iB != 0 && iB <= 65535) {
                                byte[] bArr3 = new byte[iB];
                                inputStreamA.read(bArr3);
                                byte[] bArr4 = new byte[2];
                                int length2 = 0;
                                while (inputStreamA.read(bArr4) >= 0) {
                                    byte[] bArr5 = new byte[gd.b(bArr4)];
                                    inputStreamA.read(bArr5);
                                    byte[] bArrA = q.a(bArr3, bArr5, y.c());
                                    length2 += bArrA.length;
                                    byte[] bArr6 = new byte[4];
                                    inputStreamA.read(bArr6);
                                    arrayList.add(new de(a(bArr6), q.b(bArr, y.b(bArrA), y.c())));
                                }
                                i2 += length2;
                                list.add(str);
                                if (i2 <= bxVar.f.b()) {
                                    try {
                                        inputStreamA.close();
                                    } catch (Throwable unused5) {
                                    }
                                    bVarA.close();
                                }
                            }
                            try {
                                inputStreamA.close();
                            } catch (Throwable unused6) {
                            }
                            try {
                                bVarA.close();
                                break;
                            } catch (Throwable unused7) {
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i++;
                c = 0;
            }
            return arrayList;
        } catch (Throwable th) {
            aw.b(th, "aps", "upc");
        }
        return arrayList;
    }

    public static void b(bm bmVar, List<String> list) {
        if (bmVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    bmVar.c(it.next());
                }
                bmVar.close();
            } catch (Throwable th) {
                aw.b(th, "aps", "dlo");
            }
        }
    }

    public static byte[] b(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] c(int i) {
        return new byte[]{(byte) ((i & 65280) >> 8), (byte) (i & 255)};
    }

    public static /* synthetic */ byte[] f() {
        return a(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fx.a();
            if (gd.m(this.a)) {
                fx.a();
                return;
            }
            ArrayList<de> arrayList = this.f;
            if (arrayList == null || arrayList.size() == 0) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            synchronized (this.f) {
                arrayList2.addAll(this.f);
                this.f.clear();
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArrA = a(256);
            if (bArrA == null) {
                return;
            }
            byteArrayOutputStream.write(c(bArrA.length));
            byteArrayOutputStream.write(bArrA);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                de deVar = (de) it.next();
                byte[] bArrB = deVar.b();
                if (bArrB.length >= 10 && bArrB.length <= 65535) {
                    byte[] bArrB2 = q.b(bArrA, bArrB, y.c());
                    byteArrayOutputStream.write(c(bArrB2.length));
                    byteArrayOutputStream.write(bArrB2);
                    byteArrayOutputStream.write(b(deVar.a()));
                }
            }
            by.a(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.e);
        } catch (Throwable th) {
            fv.a(th, "clm", "wtD");
        }
    }

    @Override // com.loc.eo
    public final en a(em emVar) {
        try {
            fp fpVar = new fp();
            fpVar.a(emVar.b);
            fpVar.b(emVar.a);
            fpVar.a(emVar.d);
            bp.a();
            bv bvVarA = bp.a(fpVar);
            en enVar = new en();
            enVar.c = bvVarA.a;
            enVar.b = bvVarA.b;
            enVar.a = CameraPositionSearchWaitTime.DEFAULT;
            return enVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a() {
        LocationManager locationManager;
        if (gd.m(this.a)) {
            fx.a();
            return;
        }
        try {
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                locationManager.removeUpdates(aVar);
            }
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (this.j) {
                g();
                this.b.a((eu) null);
                this.c.a((eu) null);
                this.c = null;
                this.b = null;
                this.g = null;
                this.j = false;
            }
        } catch (Throwable th) {
            fv.a(th, "clm", "stc");
        }
    }

    public final void a(Location location) {
        try {
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new b(this, location));
            }
        } catch (Throwable th) {
            aw.b(th, "cl", "olcc");
        }
    }

    public final void a(fd fdVar, fj fjVar, Handler handler) {
        LocationManager locationManager;
        fx.a();
        if (this.j || fdVar == null || fjVar == null || handler == null) {
            return;
        }
        if (gd.m(this.a)) {
            fx.a();
            return;
        }
        this.j = true;
        this.c = fdVar;
        this.b = fjVar;
        fjVar.a(this);
        this.c.a(this);
        this.g = handler;
        try {
            if (this.h == null) {
                this.h = (LocationManager) this.a.getSystemService("location");
            }
            if (this.i == null) {
                this.i = new a(this);
            }
            this.i.a(this);
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                LocationProxy.requestLocationUpdates(locationManager, "passive", 1000L, -1.0f, aVar, TokenCert.with("bpea-auto_create_com_loc_eu_a_android_location_LocationManager_requestLocationUpdates"));
            }
            if (this.d == null) {
                dy dyVar = new dy("6.4.5", m.f(this.a), "S128DF1572465B890OE3F7A13167KLEI", m.c(this.a), this);
                this.d = dyVar;
                dyVar.a(p.k());
                dyVar.b(p.f(this.a));
                dyVar.c(p.a(this.a));
                dyVar.d(p.e(this.a));
                dyVar.e(p.n());
                dyVar.f(p.f());
                dyVar.g(Build.MODEL);
                dyVar.h(Build.MANUFACTURER);
                dyVar.i(Build.BRAND);
                dyVar.a(Build.VERSION.SDK_INT);
                dyVar.j(Build.VERSION.RELEASE);
                dyVar.a(ei.a(p.h()));
                dyVar.k(p.h());
                dy.b();
            }
        } catch (Throwable th) {
            fv.a(th, "col", "init");
        }
    }

    public final void b() {
        try {
            fx.a();
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.loc.eu.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        fj fjVar;
                        try {
                            eu euVar = eu.this;
                            if (euVar.d == null || (fjVar = euVar.b) == null) {
                                return;
                            }
                            dy.b(fjVar.a());
                        } catch (Throwable th) {
                            fv.a(th, "cl", "upwr");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            fv.a(th, "cl", "upw");
        }
    }

    public final void c() {
        fd fdVar;
        try {
            fx.a();
            if (this.d == null || (fdVar = this.c) == null) {
                return;
            }
            dy.a(fdVar.a());
        } catch (Throwable th) {
            fv.a(th, "cl", "upc");
        }
    }

    public final void d() {
        try {
            if (gd.m(this.a)) {
                fx.a();
            } else {
                if (System.currentTimeMillis() - k < 60000) {
                    return;
                }
                ct.a().b(new b(2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        try {
            ct.a().b(new b(3));
        } catch (Throwable unused) {
        }
    }
}
