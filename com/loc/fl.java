package com.loc;

import O.O;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class fl {
    public Hashtable<String, ArrayList<a>> a = new Hashtable<>();
    public long i = 0;
    public boolean j = false;
    public String k = "2.0.201501131131".replace(".", "");
    public String l = null;
    public boolean b = true;
    public long c = 0;
    public String d = null;
    public fc e = null;

    /* renamed from: m, reason: collision with root package name */
    public String f8253m = null;
    public long n = 0;
    public boolean f = true;
    public boolean g = true;
    public String h = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    public static class a {
        public ey a;
        public String b;

        public final ey a() {
            return this.a;
        }

        public final void a(ey eyVar) {
            this.a = eyVar;
        }

        public final void a(String str) {
            this.b = TextUtils.isEmpty(str) ? null : str.replace("##", "#");
        }

        public final String b() {
            return this.b;
        }
    }

    private ey a(String str, StringBuilder sb, boolean z) {
        a aVarA;
        try {
        } catch (Throwable th) {
            fv.a(th, "Cache", "get1");
        }
        if (!str.contains("cgiwifi") && !str.contains("wifi")) {
            if (str.contains("cgi") && this.a.containsKey(str) && this.a.get(str).size() > 0) {
                aVarA = this.a.get(str).get(0);
            }
            return null;
        }
        aVarA = a(sb, str);
        if (aVarA != null && gd.a(aVarA.a())) {
            ey eyVarA = aVarA.a();
            eyVarA.e("mem");
            eyVarA.h(aVarA.b());
            if (z || fu.a(eyVarA.getTime())) {
                if (gd.a(eyVarA)) {
                    this.c = 0L;
                }
                eyVarA.setLocationType(4);
                return eyVarA;
            }
            Hashtable<String, ArrayList<a>> hashtable = this.a;
            if (hashtable != null && hashtable.containsKey(str)) {
                this.a.get(str).remove(aVarA);
                return null;
            }
        }
        return null;
    }

    private a a(StringBuilder sb, String str) {
        a aVar;
        boolean z;
        if (this.a.isEmpty() || TextUtils.isEmpty(sb) || !this.a.containsKey(str)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        ArrayList<a> arrayList = this.a.get(str);
        char c = 1;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                aVar = null;
                break;
            }
            aVar = arrayList.get(size);
            if (!TextUtils.isEmpty(aVar.b())) {
                if (!a(aVar.b(), sb)) {
                    z = false;
                } else {
                    if (gd.a(aVar.b(), sb.toString())) {
                        break;
                    }
                    z = true;
                }
                a(aVar.b(), (Hashtable<String, String>) hashtable);
                a(sb.toString(), (Hashtable<String, String>) hashtable2);
                hashtable3.clear();
                Iterator it = hashtable.keySet().iterator();
                while (it.hasNext()) {
                    hashtable3.put(it.next(), "");
                }
                Iterator it2 = hashtable2.keySet().iterator();
                while (it2.hasNext()) {
                    hashtable3.put(it2.next(), "");
                }
                Set setKeySet = hashtable3.keySet();
                double[] dArr = new double[setKeySet.size()];
                double[] dArr2 = new double[setKeySet.size()];
                Iterator it3 = setKeySet.iterator();
                int i = 0;
                if (it3 != null) {
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        double d = 1.0d;
                        dArr[i] = hashtable.containsKey(next) ? 1.0d : 0.0d;
                        if (!hashtable2.containsKey(next)) {
                            d = 0.0d;
                        }
                        dArr2[i] = d;
                        i++;
                    }
                }
                setKeySet.clear();
                double[] dArrA = a(dArr, dArr2);
                if (dArrA[0] >= 0.800000011920929d || dArrA[c] >= Math.min(fu.g(), 0.618d) || (z && dArrA[0] >= Math.min(fu.g(), 0.618d))) {
                    break;
                }
            }
            size--;
            c = 1;
        }
        hashtable.clear();
        hashtable2.clear();
        hashtable3.clear();
        return aVar;
    }

    private String a(String str, StringBuilder sb, Context context) {
        String strSubstring;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.l = gd.l(context);
            if (str.contains("&")) {
                str = str.substring(0, str.indexOf("&"));
            }
            String strSubstring2 = str.substring(str.lastIndexOf("#") + 1);
            if (strSubstring2.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (strSubstring2.length() + 9)));
                String[] strArrSplit = sb.toString().split(",access");
                if (strArrSplit[0].contains("#")) {
                    String str2 = strArrSplit[0];
                    strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
                } else {
                    strSubstring = strArrSplit[0];
                }
                jSONObject.put("mmac", strSubstring);
            }
            return q.b(fk.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"), this.l));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0280 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0285 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0245 A[EDGE_INSN: B:129:0x0245->B:79:0x0245 BREAK  A[LOOP:0: B:35:0x00c4->B:80:0x0255], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c A[Catch: all -> 0x0258, TryCatch #2 {all -> 0x0258, blocks: (B:31:0x00b6, B:38:0x00db, B:40:0x00f5, B:41:0x00f9, B:42:0x00fc, B:44:0x010c, B:63:0x01ab, B:65:0x01b1, B:67:0x01db, B:68:0x01e7, B:69:0x01ec, B:45:0x0111, B:47:0x0117, B:54:0x015f, B:55:0x0172, B:59:0x0194, B:53:0x0154), top: B:120:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0194 A[Catch: all -> 0x0258, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0258, blocks: (B:31:0x00b6, B:38:0x00db, B:40:0x00f5, B:41:0x00f9, B:42:0x00fc, B:44:0x010c, B:63:0x01ab, B:65:0x01b1, B:67:0x01db, B:68:0x01e7, B:69:0x01ec, B:45:0x0111, B:47:0x0117, B:54:0x015f, B:55:0x0172, B:59:0x0194, B:53:0x0154), top: B:120:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0255 A[LOOP:0: B:35:0x00c4->B:80:0x0255, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.content.Context r25, java.lang.String r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.fl.a(android.content.Context, java.lang.String, boolean):void");
    }

    /* JADX WARN: Finally extract failed */
    private void a(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) {
        if (context == null) {
            return;
        }
        if (this.l == null) {
            this.l = gd.l(context);
        }
        String strA = a(str, sb, context);
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb2.append("CREATE TABLE IF NOT EXISTS hist");
            sb2.append(this.k);
            sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
            sb2.delete(0, sb2.length());
            sb2.append("REPLACE INTO ");
            sb2.append("hist");
            sb2.append(this.k);
            sb2.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = strA;
            int i = 1;
            objArr[1] = fk.a(sb.toString().getBytes("UTF-8"), this.l);
            objArr[2] = fk.a(aMapLocation.toStr().getBytes("UTF-8"), this.l);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            do {
                objArr[i] = q.b((byte[]) objArr[i]);
                i++;
            } while (i < 3);
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString(), objArr);
            sb2.delete(0, sb2.length());
            sb2.delete(0, sb2.length());
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th) {
            try {
                fv.a(th, "DB", "updateHist");
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th2) {
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th2;
            }
        }
    }

    public static void a(String str, Hashtable<String, String> hashtable) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains("|")) {
                hashtable.put(str2, "");
            }
        }
    }

    private boolean a(ey eyVar, boolean z) {
        if (a(z)) {
            return eyVar == null || fu.a(eyVar.getTime()) || z;
        }
        return false;
    }

    public static boolean a(String str, ey eyVar) {
        if (TextUtils.isEmpty(str) || !gd.a(eyVar) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    public static boolean a(String str, StringBuilder sb) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb) || !str.contains(",access") || sb.indexOf(",access") == -1) {
            return false;
        }
        String[] strArrSplit = str.split(",access");
        if (strArrSplit[0].contains("#")) {
            String str2 = strArrSplit[0];
            strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
        } else {
            strSubstring = strArrSplit[0];
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strSubstring);
        sb2.append(",access");
        return string.contains(StringBuilderCache.release(sb2));
    }

    private boolean a(boolean z) {
        if (fu.e() || z) {
            return this.b || fu.f() || z;
        }
        return false;
    }

    public static double[] a(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        int i = 0;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < dArr.length; i4++) {
            double d4 = dArr[i4];
            d2 += d4 * d4;
            double d5 = dArr2[i4];
            d3 += d5 * d5;
            d += d4 * d5;
            if (d5 == 1.0d) {
                i3++;
                if (d4 == 1.0d) {
                    i2++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d6 = i2;
        dArr3[1] = (d6 * 1.0d) / i3;
        dArr3[2] = d6;
        do {
            if (dArr3[i] > 1.0d) {
                dArr3[i] = 1.0d;
            }
            i++;
        } while (i < 2);
        return dArr3;
    }

    private boolean b() {
        long jB = gd.b();
        long j = this.i;
        long j2 = jB - j;
        if (j != 0) {
            return this.a.size() > 360 || j2 > 172800000;
        }
        return false;
    }

    private void c() {
        this.i = 0L;
        if (!this.a.isEmpty()) {
            this.a.clear();
        }
        this.j = false;
    }

    private void c(Context context) {
        boolean zIsOpen;
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!gd.a(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase != null) {
                    if (zIsOpen) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.delete(O.C("hist", this.k), "time<?", new String[]{String.valueOf(gd.a() - 172800000)});
            } catch (Throwable th) {
                fv.a(th, "DB", "clearHist");
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    message.contains("no such table");
                }
                if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                    return;
                }
            }
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th2) {
            try {
                fv.a(th2, "DB", "clearHist p2");
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } finally {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
            }
        }
    }

    public final ey a(Context context, String str, StringBuilder sb, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || !fu.e()) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&");
        sb2.append(this.f);
        sb2.append("&");
        sb2.append(this.g);
        sb2.append("&");
        sb2.append(this.h);
        String strRelease = StringBuilderCache.release(sb2);
        if (strRelease.contains("gps") || !fu.e() || sb == null) {
            return null;
        }
        if (b()) {
            c();
            return null;
        }
        if (z && !this.j) {
            try {
                String strA = a(strRelease, sb, context);
                c();
                a(context, strA, z2);
            } catch (Throwable unused) {
            }
        }
        if (this.a.isEmpty()) {
            return null;
        }
        return a(strRelease, sb, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008a A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:5:0x0010, B:7:0x0016, B:17:0x002a, B:28:0x004f, B:32:0x0057, B:34:0x0065, B:40:0x0077, B:42:0x007d, B:47:0x0091, B:48:0x0093, B:50:0x0097, B:52:0x009d, B:54:0x00a8, B:67:0x00cc, B:68:0x00d6, B:73:0x00e1, B:55:0x00ab, B:59:0x00b8, B:56:0x00b0, B:58:0x00b4, B:60:0x00bd, B:46:0x008a, B:9:0x001a, B:11:0x001e), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:5:0x0010, B:7:0x0016, B:17:0x002a, B:28:0x004f, B:32:0x0057, B:34:0x0065, B:40:0x0077, B:42:0x007d, B:47:0x0091, B:48:0x0093, B:50:0x0097, B:52:0x009d, B:54:0x00a8, B:67:0x00cc, B:68:0x00d6, B:73:0x00e1, B:55:0x00ab, B:59:0x00b8, B:56:0x00b0, B:58:0x00b4, B:60:0x00bd, B:46:0x008a, B:9:0x001a, B:11:0x001e), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4 A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:5:0x0010, B:7:0x0016, B:17:0x002a, B:28:0x004f, B:32:0x0057, B:34:0x0065, B:40:0x0077, B:42:0x007d, B:47:0x0091, B:48:0x0093, B:50:0x0097, B:52:0x009d, B:54:0x00a8, B:67:0x00cc, B:68:0x00d6, B:73:0x00e1, B:55:0x00ab, B:59:0x00b8, B:56:0x00b0, B:58:0x00b4, B:60:0x00bd, B:46:0x008a, B:9:0x001a, B:11:0x001e), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:5:0x0010, B:7:0x0016, B:17:0x002a, B:28:0x004f, B:32:0x0057, B:34:0x0065, B:40:0x0077, B:42:0x007d, B:47:0x0091, B:48:0x0093, B:50:0x0097, B:52:0x009d, B:54:0x00a8, B:67:0x00cc, B:68:0x00d6, B:73:0x00e1, B:55:0x00ab, B:59:0x00b8, B:56:0x00b0, B:58:0x00b4, B:60:0x00bd, B:46:0x008a, B:9:0x001a, B:11:0x001e), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.loc.ey a(com.loc.fd r20, boolean r21, com.loc.ey r22, com.loc.fj r23, java.lang.StringBuilder r24, java.lang.String r25, android.content.Context r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.fl.a(com.loc.fd, boolean, com.loc.ey, com.loc.fj, java.lang.StringBuilder, java.lang.String, android.content.Context, boolean):com.loc.ey");
    }

    public final void a() {
        this.c = 0L;
        this.d = null;
    }

    public final void a(Context context) {
        if (this.j) {
            return;
        }
        try {
            c();
            a(context, (String) null, false);
        } catch (Throwable th) {
            fv.a(th, "Cache", "loadDB");
        }
        this.j = true;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.g = aMapLocationClientOption.isNeedAddress();
        this.f = aMapLocationClientOption.isOffset();
        this.b = aMapLocationClientOption.isLocationCacheEnable();
        this.h = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    public final void a(fc fcVar) {
        this.e = fcVar;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final void a(String str, StringBuilder sb, ey eyVar, Context context, boolean z) {
        try {
            if (gd.a(eyVar)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("&");
                sb2.append(eyVar.isOffset());
                sb2.append("&");
                sb2.append(eyVar.i());
                sb2.append("&");
                sb2.append(eyVar.j());
                String strRelease = StringBuilderCache.release(sb2);
                if (!a(strRelease, eyVar) || eyVar.e().equals("mem") || eyVar.e().equals("file") || eyVar.e().equals("wifioff") || "-3".equals(eyVar.d())) {
                    return;
                }
                if (b()) {
                    c();
                }
                JSONObject jSONObjectF = eyVar.f();
                if (gd.a(jSONObjectF, "offpct")) {
                    jSONObjectF.remove("offpct");
                    eyVar.a(jSONObjectF);
                }
                if (strRelease.contains("wifi")) {
                    if (TextUtils.isEmpty(sb)) {
                        return;
                    }
                    if (eyVar.getAccuracy() >= 300.0f) {
                        int i = 0;
                        for (String str2 : sb.toString().split("#")) {
                            if (str2.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                i++;
                            }
                        }
                        if (i >= 8) {
                            return;
                        }
                    } else if (eyVar.getAccuracy() <= 3.0f) {
                        return;
                    }
                    if (strRelease.contains("cgiwifi") && !TextUtils.isEmpty(eyVar.g())) {
                        String strReplace = strRelease.replace("cgiwifi", "cgi");
                        ey eyVarH = eyVar.h();
                        if (gd.a(eyVarH)) {
                            a(strReplace, new StringBuilder(), eyVarH, context, true);
                        }
                    }
                } else if (strRelease.contains("cgi") && ((sb != null && sb.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP) != -1) || "4".equals(eyVar.d()))) {
                    return;
                }
                ey eyVarA = a(strRelease, sb, false);
                if (gd.a(eyVarA) && eyVarA.toStr().equals(eyVar.toStr(3))) {
                    return;
                }
                this.i = gd.b();
                a aVar = new a();
                aVar.a(eyVar);
                aVar.a(TextUtils.isEmpty(sb) ? null : sb.toString());
                if (this.a.containsKey(strRelease)) {
                    this.a.get(strRelease).add(aVar);
                } else {
                    ArrayList<a> arrayList = new ArrayList<>();
                    arrayList.add(aVar);
                    this.a.put(strRelease, arrayList);
                }
                if (z) {
                    try {
                        a(strRelease, eyVar, sb, context);
                    } catch (Throwable th) {
                        fv.a(th, "Cache", "add");
                    }
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "Cache", "add");
        }
    }

    public final void b(Context context) {
        try {
            c();
            c(context);
            this.j = false;
            this.d = null;
            this.n = 0L;
        } catch (Throwable th) {
            fv.a(th, "Cache", "destroy part");
        }
    }
}
