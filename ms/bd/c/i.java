package ms.bd.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i {
    public static i f;
    public SharedPreferences a;
    public ArrayList b = new ArrayList(10);
    public static final String c = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "d27e43", new byte[]{58, 51, 69, 1, 31, 39, 111, 18, 41, 35, 112, 34, 77, 23, 18});
    public static final String d = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "6beb70", new byte[]{104, 112, 23, 5, 27, 55, 58, 81, 32, 125, 42, 111, 20, 31, 4, 34, 122, 78, 59, 48, 46, 108, 19, 41, 11, 38, 39, 71, 11, 62, 40, 103, 31, 24, 71});
    public static final String e = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "6a9dbb", new byte[]{104, 115, 75, 3, 78, 101, 58, 82, 124, 123, 42, 108, 72, 25, 81, 112, 122, 83, 101, 39, 24, 111, 69, 23, 84, 123, 122});
    public static final String g = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "9feb69", new byte[]{58, 97, 17, 19, 17, 17, 55, 72, 48, 55, 23, 104, 31, 5, 29});

    public static class a {
        public String a;
        public String b;

        public a() {
            throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a5f221", new byte[]{89, 57, 29, 79, 15, 47, 118, 17, 51, 35}));
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }
    }

    public i(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.a = defaultSharedPreferences;
        a(defaultSharedPreferences.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "78dde3", new byte[]{52, 63, 16, 21, 66, 27, 57, 22, 49, 49, 25, 54, 30, 3, 78}), ""), false);
        if (this.b.size() < 1) {
            Object objA = u0.a(3);
            Object objA2 = u0.a(2);
            Object objA3 = u0.a(1);
            if (objA != null && ((Integer) objA).intValue() != 0) {
                this.b.add(new a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6b6d6f", new byte[]{104, 99, 68, 0, 29, 114, 61, 66, 40, 34, 34, 114, 76, 22, 16}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3fa838", new byte[]{49, 125, 28, 79})));
            }
            if (objA2 != null && ((Integer) objA2).intValue() == 1) {
                this.b.add(new a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f0cf3e", new byte[]{56, 34, 17, 1, 31, 98, 106, 3, 38, 121, 122, 61, 18, 27, 0, 119, 42, 28, 61, 52, 126, 62, 21, 45, 15, 115, 119, 21, 13, 58, 120, 53, 25, 28, 67}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "0d6103", new byte[]{50, Byte.MAX_VALUE, 75, 70})));
            }
            if (objA3 == null || ((Integer) objA3).intValue() != 1) {
                return;
            }
            this.b.add(new a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9ee491", new byte[]{103, 119, 23, 83, 21, 54, 53, 86, 32, 43, 37, 104, 20, 73, 10, 35, 117, 87, 57, 119, 23, 107, 25, 71, 15, 40, 117}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "729a7c", new byte[]{53, 41, 68, 22})));
        }
    }

    public static synchronized i a(Context context) {
        if (f == null) {
            f = new i(context);
        }
        return f;
    }

    public final synchronized void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(20);
        JSONObject jSONObject = new JSONObject(str);
        String string = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "96c161", new byte[]{62, 49, 2, 86, 0, 41, 52}));
        String string2 = JSONObjectProtectorUtils.getString(jSONObject, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b2a6dd", new byte[]{97, 37, 30, 71, 72}));
        if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1c4d94", new byte[]{113})).equals(string) && string2 != null) {
            for (String str2 : string2.split((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "cbe7eb", new byte[]{78, 124}))) {
                String[] strArrSplit = str2.split((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3b13c6", new byte[]{120}));
                if (strArrSplit != null && strArrSplit.length >= 2) {
                    arrayList.add(new a(new String(h.c(strArrSplit[0])), strArrSplit[1]));
                }
            }
        }
        this.b = arrayList;
        if (z) {
            this.a.edit().putString(g, str).apply();
        }
    }

    public final synchronized a a(String str) {
        boolean z;
        boolean z2;
        if (str == null) {
            return null;
        }
        Object objA = com.bytedance.mobsec.matrix.a.a(33554445, 3, 0L, null, null);
        boolean z3 = false;
        if (objA != null && ((Integer) objA).intValue() == 0) {
            z = false;
        } else {
            z = true;
        }
        Object objA2 = com.bytedance.mobsec.matrix.a.a(33554445, 2, 0L, null, null);
        if (objA2 != null && ((Integer) objA2).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objA3 = com.bytedance.mobsec.matrix.a.a(33554445, 1, 0L, null, null);
        if (objA3 != null && ((Integer) objA3).intValue() == 1) {
            z3 = true;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.b().equals(e) || z3) {
                if (!aVar.b().equals(d) || z2) {
                    if (!aVar.b().equals(c) || z) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(aVar.b()).matcher(str).find()) {
                            return aVar;
                        }
                    }
                }
            }
        }
        return null;
    }
}
