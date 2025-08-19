package com.loc;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class u {
    public static volatile long j;
    public static volatile long k;
    public static volatile boolean l;
    public static volatile b a = b.Unknow;
    public static volatile d b = d.Unknow;
    public static volatile String c = "";
    public static volatile String d = "";
    public static volatile long e = -1;
    public static volatile a f = a.Unknow;
    public static volatile long g = -1;
    public static volatile String h = "";
    public static volatile String i = "";

    /* renamed from: m, reason: collision with root package name */
    public static volatile boolean f8280m = true;

    public enum a {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);

        public int d;

        a(int i) {
            this.d = i;
        }

        public static a a(int i) {
            a aVar = NotAgree;
            if (i == aVar.a()) {
                return aVar;
            }
            a aVar2 = DidAgree;
            return i == aVar2.a() ? aVar2 : Unknow;
        }

        public final int a() {
            return this.d;
        }
    }

    public enum b {
        Unknow(-1),
        NotContain(0),
        DidContain(1);

        public int d;

        b(int i) {
            this.d = i;
        }

        public static b a(int i) {
            b bVar = NotContain;
            if (i == bVar.a()) {
                return bVar;
            }
            b bVar2 = DidContain;
            return i == bVar2.a() ? bVar2 : Unknow;
        }

        public final int a() {
            return this.d;
        }
    }

    public enum c {
        SuccessCode(0),
        ShowUnknowCode(555570),
        ShowNoShowCode(555571),
        InfoUnknowCode(555572),
        InfoNotContainCode(555573),
        AgreeUnknowCode(555574),
        AgreeNotAgreeCode(555575),
        InvaildUserKeyCode(10001),
        IllegalArgument(20001);

        public final int j;

        c(int i) {
            this.j = i;
        }

        public final int a() {
            return this.j;
        }
    }

    public enum d {
        Unknow(-1),
        NotShow(0),
        DidShow(1);

        public int d;

        d(int i) {
            this.d = i;
        }

        public static d a(int i) {
            d dVar = NotShow;
            if (i == dVar.a()) {
                return dVar;
            }
            d dVar2 = DidShow;
            return i == dVar2.a() ? dVar2 : Unknow;
        }

        public final int a() {
            return this.d;
        }
    }

    public static synchronized v a(final Context context, x xVar) {
        boolean z;
        ct ctVarA;
        cu cuVar;
        if (context == null || xVar == null) {
            return new v(c.IllegalArgument, xVar);
        }
        if (!l) {
            e(context);
            l = true;
        }
        v vVar = null;
        if (b != d.DidShow) {
            if (b == d.Unknow) {
                vVar = new v(c.ShowUnknowCode, xVar);
            } else if (b == d.NotShow) {
                vVar = new v(c.ShowNoShowCode, xVar);
            }
            z = false;
        } else {
            z = true;
            if (a != b.DidContain) {
                if (a == b.Unknow) {
                    vVar = new v(c.InfoUnknowCode, xVar);
                } else if (a == b.NotContain) {
                    vVar = new v(c.InfoNotContainCode, xVar);
                }
                z = false;
            } else if (f != a.DidAgree) {
                if (f == a.Unknow) {
                    vVar = new v(c.AgreeUnknowCode, xVar);
                } else if (f == a.NotAgree) {
                    vVar = new v(c.AgreeNotAgreeCode, xVar);
                }
                z = false;
            }
        }
        if (k != j) {
            final long j2 = j;
            k = j;
            try {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("privacyInfo", a.a());
                jSONObject.put("privacyShow", b.a());
                jSONObject.put("showTime", e);
                jSONObject.put("show2SDK", c);
                jSONObject.put("show2SDKVer", d);
                jSONObject.put("privacyAgree", f.a());
                jSONObject.put("agreeTime", g);
                jSONObject.put("agree2SDK", h);
                jSONObject.put("agree2SDKVer", i);
                final boolean z2 = f8280m;
                ctVarA = ct.a();
                cuVar = new cu() { // from class: com.loc.u.2
                    public CallbackRunnable _d_p;

                    @Override // com.loc.cu
                    public final void a() {
                        if (z2) {
                            Iterator it = u.b(u.f(context)).iterator();
                            while (it.hasNext()) {
                                u.a(context, ((File) it.next()).getName());
                            }
                        }
                        u.d(context);
                        u.a(context, jSONObject, j2);
                        boolean zB = u.b(context, jSONObject);
                        if (zB) {
                            u.b(context, u.b(j2));
                        }
                        if (z2) {
                            u.b(context);
                        }
                        if (zB) {
                            return;
                        }
                        u.a(context, u.b(j2));
                    }
                };
                ctVarA.b(cuVar);
            } catch (Throwable unused) {
            }
        } else if (f8280m) {
            ctVarA = ct.a();
            cuVar = new cu() { // from class: com.loc.u.1
                public CallbackRunnable _d_p;

                @Override // com.loc.cu
                public final void a() {
                    Iterator it = u.b(u.f(context)).iterator();
                    while (it.hasNext()) {
                        u.a(context, ((File) it.next()).getName());
                    }
                    u.b(context);
                }
            };
            ctVarA.b(cuVar);
        }
        f8280m = false;
        String strF = m.f(context);
        if (strF == null || strF.length() <= 0) {
            vVar = new v(c.InvaildUserKeyCode, xVar);
        }
        if (z) {
            vVar = new v(c.SuccessCode, xVar);
        }
        return vVar;
    }

    public static synchronized void a(Context context, a aVar, x xVar) {
        if (context == null || xVar == null) {
            return;
        }
        if (!l) {
            e(context);
            l = true;
        }
        if (aVar != f) {
            f = aVar;
            h = xVar.a();
            i = xVar.b();
            long jCurrentTimeMillis = System.currentTimeMillis();
            g = jCurrentTimeMillis;
            j = jCurrentTimeMillis;
            d(context);
        }
    }

    public static synchronized void a(Context context, d dVar, b bVar, x xVar) {
        if (context == null || xVar == null) {
            return;
        }
        if (!l) {
            e(context);
            l = true;
        }
        Boolean bool = Boolean.FALSE;
        if (dVar != b) {
            bool = Boolean.TRUE;
            b = dVar;
        }
        if (bVar != a) {
            bool = Boolean.TRUE;
            a = bVar;
        }
        if (bool.booleanValue()) {
            c = xVar.a();
            d = xVar.b();
            long jCurrentTimeMillis = System.currentTimeMillis();
            e = jCurrentTimeMillis;
            j = jCurrentTimeMillis;
            d(context);
        }
    }

    public static /* synthetic */ void a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            String strF = f(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strF);
            sb.append("/");
            sb.append(str);
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                String strG = g(context);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strG);
                sb2.append("/");
                sb2.append(str);
                File file2 = new File(StringBuilderCache.release(sb2));
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static /* synthetic */ void a(Context context, JSONObject jSONObject, long j2) {
        FileOutputStream fileOutputStream = null;
        try {
            byte[] bArrA = be.a(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes());
            String strB = b(j2);
            String strF = f(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strF);
            sb.append("/");
            sb.append(strB);
            File file = new File(StringBuilderCache.release(sb));
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArrA);
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                    }
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static void a(Context context, boolean z, x xVar) {
        a(context, z ? a.DidAgree : a.NotAgree, xVar);
    }

    public static void a(Context context, boolean z, boolean z2, x xVar) {
        a(context, z2 ? d.DidShow : d.NotShow, z ? b.DidContain : b.NotContain, xVar);
    }

    public static String b(long j2) {
        return String.format("%d-%s", Long.valueOf(j2), "privacy.data");
    }

    public static ArrayList<File> b(String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                return arrayList;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void b(Context context) {
        String name;
        try {
            Iterator<File> it = b(g(context)).iterator();
            while (it.hasNext()) {
                File next = it.next();
                try {
                    name = next.getName();
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (name.endsWith("-privacy.data")) {
                    String[] strArrSplit = name.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    if (strArrSplit == null) {
                        throw new NullPointerException("array-length");
                    }
                    if (Long.parseLong(strArrSplit[0]) > 0) {
                        FileInputStream fileInputStream = new FileInputStream(next);
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        if (b(context, new JSONObject(new String(be.b(context, bArr))))) {
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(next);
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static /* synthetic */ void b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            String strF = f(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strF);
            sb.append("/");
            sb.append(str);
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static boolean b(Context context, JSONObject jSONObject) {
        try {
            ay ayVar = new ay();
            ayVar.b = context;
            ayVar.a = jSONObject;
            new bp();
            bv bvVarA = bp.a(ayVar);
            if (bvVarA == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(y.a(bvVarA.a));
            if (jSONObject2.has("status")) {
                return JSONObjectProtectorUtils.getInt(jSONObject2, "status") == 1;
            }
            return false;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static synchronized void d(Context context) {
        if (context == null) {
            return;
        }
        if (!l) {
            e(context);
            l = true;
        }
        try {
            be.a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(a.a()), Integer.valueOf(b.a()), Long.valueOf(e), c, d, Integer.valueOf(f.a()), Long.valueOf(g), h, i, Long.valueOf(j), Long.valueOf(k)));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String strA = be.a(context, "AMap.privacy.data", "AMap.privacy.data");
            if (strA != null) {
                String[] strArrSplit = strA.split("&");
                if (strArrSplit.length != 11) {
                    return;
                }
                try {
                    a = b.a(Integer.parseInt(strArrSplit[0]));
                    b = d.a(Integer.parseInt(strArrSplit[1]));
                    e = Long.parseLong(strArrSplit[2]);
                    d = strArrSplit[3];
                    d = strArrSplit[4];
                    f = a.a(Integer.parseInt(strArrSplit[5]));
                    g = Long.parseLong(strArrSplit[6]);
                    h = strArrSplit[7];
                    i = strArrSplit[8];
                    j = Long.parseLong(strArrSplit[9]);
                    k = Long.parseLong(strArrSplit[10]);
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static String f(Context context) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/AMap/Privacy/Upload");
        return StringBuilderCache.release(sb);
    }

    public static String g(Context context) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/AMap/Privacy/Reload");
        return StringBuilderCache.release(sb);
    }
}
