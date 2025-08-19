package ms.bd.c;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class k {
    public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "0375dc", new byte[]{17, 35, 75, 66, 94, 103, 32, 29, 116});
    public static final String b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "e3a25c", new byte[]{92, 48, 0, 66, 29, 117, 116, 23});
    public static final String c = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "397c94", new byte[]{4, 62, 69, 3, 19, 49, 53, 11});
    public static final String d = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "eafcb3", new byte[]{100, 96});
    public static final String e = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "82ea3c", new byte[]{33, 39});
    public static final String f = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "12cd0f", new byte[]{38, 36});
    public static final String g = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "afae6c", new byte[]{125, 101, 10});
    public static final String h = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "8383ee", new byte[]{36, 56, 69});
    public static final String i = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "ab7b5f", new byte[]{115, 111, 86, 19});
    public static final FileFilter j = new a();

    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5608b6", new byte[]{39, 36, 86, 119, 13, 108, 111, 42}), file.getName());
        }
    }

    public static int a() {
        try {
            return new File((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4a5735", new byte[]{106, 112, 95, 80, 67, 38, 50, 86, 109, 100, 32, 112, 9, 80, 21, 49, 35, 69, 105, 40, 38, 115, 83, 12})).listFiles(j).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:7|(2:28|8)|(3:31|9|(2:35|10))|26|16|(2:18|19)(2:20|21)) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r10) {
        /*
            r6 = 0
            r4 = 1
            r3 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L36
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L36
            boolean r0 = r2.exists()     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L22
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            java.lang.String r9 = "fdeaf4"
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L36
            r0 = 39
            r10[r6] = r0     // Catch: java.lang.Throwable -> L36
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L36
            return r0
        L22:
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L36
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L36
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Throwable -> L38
            r0.close()     // Catch: java.lang.Throwable -> L3f
            goto L3f
        L34:
            r0 = r3
            goto L38
        L36:
            r1 = r3
            r0 = r3
        L38:
            if (r0 == 0) goto L3d
            r0.close()     // Catch: java.lang.Throwable -> L3d
        L3d:
            if (r1 == 0) goto L42
        L3f:
            r1.close()     // Catch: java.lang.Throwable -> L42
        L42:
            if (r3 != 0) goto L58
            byte[] r10 = new byte[r4]
            r0 = 121(0x79, float:1.7E-43)
            r10[r6] = r0
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            java.lang.String r9 = "8a5241"
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r5, r6, r7, r9, r10)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L58:
            java.lang.String r0 = r3.trim()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.k.a(java.lang.String):java.lang.String");
    }

    public static HashMap<String, String> b() {
        FileReader fileReader;
        HashMap<String, String> map = new HashMap<>();
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "62fc00", new byte[]{104, 32, 7, 24, 12, 104, 54, 3, 34, 58, 41, 54, 26}));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a2d09a", new byte[]{42}), 2);
                        if (strArrSplit.length >= 2) {
                            String strTrim = strArrSplit[0].trim();
                            String strTrim2 = strArrSplit[1].trim();
                            if (map.get(strTrim) == null) {
                                map.put(strTrim, strTrim2);
                            }
                        }
                    } catch (Throwable unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (fileReader != null) {
                            fileReader.close();
                        }
                        return map;
                    }
                }
                try {
                    bufferedReader2.close();
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            fileReader = null;
        }
        try {
            fileReader.close();
        } catch (Throwable unused6) {
        }
        return map;
    }

    public static String c() {
        String str;
        String strTrim;
        String str2;
        String strTrim2;
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> mapB = b();
            jSONObject.put(i, a());
            String str3 = null;
            try {
                str = mapB.get(a);
            } catch (Throwable unused) {
                str = null;
            }
            String strTrim3 = "";
            if (str == null) {
                strTrim = "";
            } else {
                strTrim = str.trim();
            }
            jSONObject.put(d, strTrim);
            try {
                str2 = mapB.get(b);
            } catch (Throwable unused2) {
                str2 = null;
            }
            if (str2 == null) {
                strTrim2 = "";
            } else {
                strTrim2 = str2.trim();
            }
            jSONObject.put(e, strTrim2);
            jSONObject.put(g, a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2ceebb", new byte[]{108, 114, 15, 2, 18, 113, 52, 84, 61, 54, 38, 114, 89, 2, 68, 102, 37, 71, 57, 122, 32, 113, 3, 94, 94, 101, 36, 18, 123, 54, 51, 116, 16, 3, 88, 100, 126, 65, 36, 32, 42, 111, 16, 30, 98, 120, 48, 90, 11, 51, 49, 100, 7})));
            jSONObject.put(h, a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "51b524", new byte[]{107, 32, 8, 82, 66, 39, 51, 6, 58, 102, 33, 32, 94, 82, 20, 48, 34, 21, 62, 42, 39, 35, 4, 14, 14, 51, 35, 64, 124, 102, 52, 38, 23, 83, 8, 50, 121, 19, 35, 112, 45, 61, 23, 78, 50, 46, 63, 30, 12, 99, 54, 54, 0})));
            try {
                str3 = mapB.get(c);
            } catch (Throwable unused3) {
            }
            if (str3 != null) {
                strTrim3 = str3.trim();
            }
            jSONObject.put(f, strTrim3);
        } catch (Throwable unused4) {
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bb7e03", new byte[]{104, 125});
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.trim();
    }
}
