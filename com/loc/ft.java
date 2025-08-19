package com.loc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class ft {
    public static String I;
    public static String K;
    public short b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f8256m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f8257t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public int z;
    public String a = ProfileManager.VERSION;
    public ArrayList<fc> A = new ArrayList<>();
    public ArrayList<fc> B = new ArrayList<>();
    public String C = null;
    public String D = null;
    public ArrayList<ei> E = new ArrayList<>();
    public String F = null;
    public String G = null;
    public byte[] H = null;
    public byte[] Q = null;
    public int R = 0;

    /* renamed from: J, reason: collision with root package name */
    public String f8254J = null;
    public String L = null;
    public String M = null;
    public String N = null;

    /* renamed from: O, reason: collision with root package name */
    public int f8255O = 0;
    public List<fe> S = null;
    public List<fc> T = Collections.synchronizedList(new ArrayList());
    public final int P = 3;

    public static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            fv.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = NitaOptAB.OPEN_ALL;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }

    public static void a(fc fcVar, List<fc> list) {
        if (fcVar == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(fcVar);
            return;
        }
        long jMin = Long.MAX_VALUE;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            fc fcVar2 = list.get(i2);
            if (fcVar.c() != null && fcVar.c().equals(fcVar2.c())) {
                int i3 = fcVar.s;
                if (i3 != fcVar2.s) {
                    fcVar2.f8248t = fcVar.f8248t;
                    fcVar2.s = i3;
                    return;
                }
                return;
            }
            jMin = Math.min(jMin, fcVar2.f8248t);
            if (jMin == fcVar2.f8248t) {
                i = i2;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                list.add(fcVar);
            } else {
                if (fcVar.f8248t <= jMin || i >= size) {
                    return;
                }
                list.remove(i);
                list.add(fcVar);
            }
        }
    }

    private void a(ArrayList<fc> arrayList, ArrayList<fc> arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<fc> it = arrayList2.iterator();
            while (it.hasNext()) {
                fc next = it.next();
                if (next.r && next.n) {
                    a(next, this.T);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        a(arrayList.get(0), this.T);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000c, B:10:0x001c, B:12:0x001f, B:14:0x0028, B:15:0x0030, B:6:0x000f, B:8:0x0014), top: B:19:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r5 = r7.split(r0)
            r2 = 6
            byte[] r4 = new byte[r2]
            r3 = 0
            if (r5 == 0) goto Lf
            int r0 = r5.length     // Catch: java.lang.Throwable -> L3e
            if (r0 == r2) goto L1b
        Lf:
            java.lang.String[] r5 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L3e
            r1 = 0
        L12:
            if (r1 >= r2) goto L1b
            java.lang.String r0 = "0"
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3e
            int r1 = r1 + 1
            goto L12
        L1b:
            r2 = 0
        L1c:
            int r0 = r5.length     // Catch: java.lang.Throwable -> L3e
            if (r2 >= r0) goto L50
            r0 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L3e
            r1 = 2
            if (r0 <= r1) goto L30
            r0 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r0.substring(r3, r1)     // Catch: java.lang.Throwable -> L3e
            r5[r2] = r0     // Catch: java.lang.Throwable -> L3e
        L30:
            r1 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            r0 = 16
            int r0 = java.lang.Integer.parseInt(r1, r0)     // Catch: java.lang.Throwable -> L3e
            byte r0 = (byte) r0     // Catch: java.lang.Throwable -> L3e
            r4[r2] = r0     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + 1
            goto L1c
        L3e:
            r2 = move-exception
            java.lang.String r0 = "getMacBa "
            java.lang.String r1 = r0.concat(r7)
            java.lang.String r0 = "Req"
            com.loc.fv.a(r2, r0, r1)
            java.lang.String r0 = "00:00:00:00:00:00"
            byte[] r4 = r6.a(r0)
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.ft.a(java.lang.String):byte[]");
    }

    private void b() {
        String[] strArr = new String[27];
        strArr[0] = this.a;
        strArr[1] = this.c;
        strArr[2] = this.d;
        strArr[3] = this.e;
        strArr[4] = this.f;
        strArr[5] = this.g;
        strArr[6] = this.h;
        strArr[7] = this.i;
        strArr[8] = this.l;
        strArr[9] = this.f8256m;
        strArr[10] = this.n;
        strArr[11] = this.o;
        strArr[12] = this.p;
        strArr[13] = this.q;
        strArr[14] = this.r;
        strArr[15] = this.s;
        strArr[16] = this.f8257t;
        strArr[17] = this.u;
        strArr[18] = this.v;
        strArr[19] = this.w;
        strArr[20] = this.x;
        strArr[21] = this.D;
        strArr[22] = this.F;
        strArr[23] = this.G;
        strArr[24] = I;
        strArr[25] = this.M;
        strArr[26] = this.N;
        int i = 0;
        do {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
            i++;
        } while (i < 27);
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !"2".equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !ProfileManager.VERSION.equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.y) || (!ProfileManager.VERSION.equals(this.y) && !"2".equals(this.y))) {
            this.y = "0";
        }
        if (!fd.a(this.z)) {
            this.z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final void a(Context context, boolean z, boolean z2, fd fdVar, fj fjVar, ConnectivityManager connectivityManager, String str, ff ffVar) {
        String str2;
        String str3;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        ConnectivityManager connectivityManager2;
        String strA;
        ArrayList<ei> arrayList;
        String strF = m.f(context);
        int iD = gd.d();
        this.f8254J = str;
        this.S = null;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        StringBuilder sb = new StringBuilder();
        int iG = fdVar.g();
        int iH = fdVar.h();
        TelephonyManager telephonyManagerI = fdVar.i();
        ArrayList<fc> arrayListC = fdVar.c();
        ArrayList<fc> arrayListD = fdVar.d();
        ArrayList<ei> arrayListE = fjVar.e();
        String str4 = ProfileManager.VERSION;
        String str5 = iH == 2 ? ProfileManager.VERSION : "0";
        ConnectivityManager connectivityManager3 = iH;
        if (telephonyManagerI != null) {
            if (TextUtils.isEmpty(fv.g)) {
                try {
                    fv.g = p.k();
                } catch (Throwable th) {
                    fv.a(th, "Aps", "getApsReq part4");
                }
            }
            String str6 = "888888888888888";
            if (TextUtils.isEmpty(fv.g) && Build.VERSION.SDK_INT < 29) {
                fv.g = "888888888888888";
            }
            if (TextUtils.isEmpty(fv.h)) {
                try {
                    fv.h = p.n();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    fv.a(th2, "Aps", "getApsReq part2");
                }
            }
            connectivityManager3 = str6;
            if (TextUtils.isEmpty(fv.h)) {
                connectivityManager3 = str6;
                if (Build.VERSION.SDK_INT < 29) {
                    fv.h = "888888888888888";
                    connectivityManager3 = str6;
                }
            }
        }
        try {
            connectivityManager3 = connectivityManager;
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager3);
            connectivityManager2 = connectivityManager3;
        } catch (Throwable th3) {
            fv.a(th3, "Aps", "getApsReq part");
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
            connectivityManager2 = connectivityManager3;
        }
        boolean zA = fjVar.a(connectivityManager2);
        if (gd.a(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo) != -1) {
            strA = gd.a(connectivityManager2);
            if (zA) {
                str4 = "2";
            }
        } else {
            strA = "";
            str4 = "";
        }
        if ((iG & 4) != 4 || arrayListD.isEmpty()) {
            this.B.clear();
        } else {
            this.B.clear();
            this.B.addAll(arrayListD);
        }
        this.A.clear();
        this.A.addAll(arrayListC);
        StringBuilder sb2 = new StringBuilder();
        if (fjVar.l()) {
            if (zA) {
                fi fiVarN = fjVar.n();
                if (fj.a(fiVarN)) {
                    sb2.append(fiVarN.a());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    int iC = fiVarN.c();
                    if (iC < -128 || iC > 127) {
                        iC = 0;
                    }
                    sb2.append(iC);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    String strB = fiVarN.b();
                    if (strB.getBytes("UTF-8").length >= 32) {
                        strB = "unkwn";
                    }
                    sb2.append(strB.replace("*", "."));
                }
            }
            if (arrayListE != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(arrayListE);
            }
        } else {
            fjVar.g();
            ArrayList<ei> arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str2;
        this.d = str3;
        this.f = Build.MODEL;
        this.g = "android" + Build.VERSION.RELEASE;
        this.h = gd.b(context);
        this.i = str5;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.f8256m = "0";
        this.n = "0";
        this.o = strF;
        this.p = fv.g;
        this.q = fv.h;
        this.s = String.valueOf(iD);
        this.f8257t = gd.i(context);
        this.v = "6.4.5";
        this.w = null;
        this.u = "";
        this.x = strA;
        this.y = str4;
        this.z = iG;
        this.C = fdVar.l();
        this.F = fj.q();
        this.D = sb2.toString();
        this.f8255O = (int) ((gd.b() - fjVar.r()) / 1000);
        try {
            if (TextUtils.isEmpty(I)) {
                I = p.f(context);
            }
        } catch (Throwable unused2) {
        }
        try {
            if (TextUtils.isEmpty(K)) {
                K = p.a(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = p.f();
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = p.e(context);
            }
        } catch (Throwable unused5) {
        }
        try {
            this.S = ffVar.a(this.B, this.E);
            a(this.A, this.B);
        } catch (Throwable th4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:13|17|18|(15:21|(1:23)(1:121)|24|(7:26|(1:28)(1:99)|29|(1:31)(1:98)|32|(1:34)(1:97)|35)(11:100|(1:102)(1:120)|103|(1:105)(1:119)|106|(1:108)(1:118)|109|(1:111)(1:117)|112|(1:114)(1:116)|115)|36|(1:38)(1:96)|(1:41)|42|(1:44)(1:95)|45|(1:47)|48|(1:50)|51|(1:55)(3:61|(11:63|(1:65)(1:93)|66|(1:68)(1:92)|69|(1:71)(1:91)|72|(1:76)|77|(1:375)(8:79|(1:81)(1:90)|82|(1:84)|85|(1:87)|88|374)|89)|373))|56|(1:123)(2:345|122)|124|(1:182)(4:127|(7:129|(3:177|(1:179)|180)(1:(3:135|(1:137)|138)(1:(3:173|(1:175)|176)))|139|(1:143)|144|(2:162|(1:361)(5:164|(1:166)|(1:168)|169|(3:171|160|358)(1:362)))(2:150|(1:360)(6:154|(1:156)|(1:158)|159|160|358))|161)|357|181)|183|(1:205)(12:187|341|188|352|189|(1:191)|192|195|(1:199)|200|(1:202)|206)|207|(1:209)(7:211|(1:213)(1:234)|(1:215)|216|(9:218|335|219|221|(1:225)|226|(1:230)|(2:232|371)(1:372)|233)|370|235)|210|(2:356|236)|(1:238)(3:239|(1:241)|(1:243)(28:244|247|343|248|(1:250)|251|337|252|254|(2:339|256)|257|354|260|261|347|262|263|(1:265)(1:278)|266|(1:268)|269|(5:271|(1:273)(1:277)|274|(5:349|279|(6:282|(3:299|(1:301)|302)(2:287|(3:289|(1:291)|292)(3:293|(4:295|(1:297)|298|366)(1:365)|304))|303|364|304|280)|363|305)|307)|308|(4:310|(1:312)(1:325)|313|(3:315|(6:318|(1:320)|321|(2:323|368)(1:369)|324|316)|367))|326|(1:328)|329|330))|246|247|343|248|(0)|251|337|252|254|(0)|257|354|260|261|347|262|263|(0)(0)|266|(0)|269|(0)|308|(0)|326|(0)|329|330) */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x06e0, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x06f4, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x06f5, code lost:
    
        r3 = r3 + 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0349 A[PHI: r4
      0x0349: PHI (r4v21 int) = (r4v20 int), (r4v20 int), (r4v30 int) binds: [B:57:0x01c1, B:59:0x01c7, B:334:0x0349] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06a0 A[Catch: all -> 0x06bf, TryCatch #11 {all -> 0x06bf, blocks: (B:236:0x069c, B:238:0x06a0, B:239:0x06a3, B:243:0x06af, B:244:0x06b2), top: B:356:0x069c }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06a3 A[Catch: all -> 0x06bf, TryCatch #11 {all -> 0x06bf, blocks: (B:236:0x069c, B:238:0x06a0, B:239:0x06a3, B:243:0x06af, B:244:0x06b2), top: B:356:0x069c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06d1 A[Catch: all -> 0x06f4, TryCatch #4 {all -> 0x06f4, blocks: (B:248:0x06c9, B:250:0x06d1), top: B:343:0x06c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] a() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.ft.a():byte[]");
    }
}
