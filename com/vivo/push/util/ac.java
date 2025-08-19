package com.vivo.push.util;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public final class ac extends c {
    public static ac b;
    public static com.vivo.push.e.a d;
    public Map<String, byte[]> c = new ConcurrentHashMap();

    public static synchronized ac c() {
        if (b == null) {
            b = new ac();
        }
        if (d == null) {
            d = new com.vivo.push.e.a();
        }
        return b;
    }

    public final byte[] d() {
        byte[] bArr = this.c.get("com.vivo.push.c");
        if (bArr == null || bArr.length <= 0) {
            return d.a(this.a);
        }
        return bArr;
    }

    public final byte[] e() {
        byte[] bArr = this.c.get("com.vivo.push.d");
        if (bArr == null || bArr.length <= 0) {
            return d.b(this.a);
        }
        return bArr;
    }

    public static byte[] d(String str) {
        int length;
        byte[] bArr = null;
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                bArr = new byte[strArrSplit.length];
                length = strArrSplit.length;
            } else {
                length = 0;
            }
            for (int i = 0; i < length; i++) {
                bArr[i] = Byte.parseByte(strArrSplit[i].trim());
            }
        } catch (Exception e) {
            t.a("SharePreferenceManager", O.C("getCodeBytes error:", e.getMessage()));
        }
        return bArr;
    }

    private synchronized void b(Context context) {
        if (!b("data_clear") && context != null) {
            Iterator<Map.Entry<String, ?>> it = a().getAll().entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!TextUtils.isEmpty(key) && (key.contains("_sub_") || key.contains("_cache_"))) {
                    c(key);
                }
            }
            t.c("SharePreferenceManager", " old data clear ");
            a("data_clear");
        }
    }

    private List<String> e(String str) {
        Object objA;
        String[] strArrSplit;
        if (this.a == null) {
            t.c("SharePreferenceManager", " parsLocalIv error mContext is null ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context = this.a;
            objA = ag.a(context, context.getPackageName(), str);
        } catch (Exception e) {
            t.c("SharePreferenceManager", O.C(" parsLocalIv error e =", e.getMessage()));
        }
        if (objA == null) {
            return null;
        }
        String str2 = new String(Base64.decode(objA.toString(), 2));
        if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split(",#@")) != null && strArrSplit.length >= 4) {
            for (String str3 : strArrSplit) {
                arrayList.add(str3.replace(",#@", ""));
            }
            if (arrayList.size() >= 4) {
                return arrayList;
            }
        }
        return null;
    }

    public final synchronized void a(Context context) {
        if (this.a == null) {
            this.a = context;
            a(context, "com.vivo.push_preferences");
            List<String> listE = e("local_iv");
            if (listE != null && listE.size() >= 4) {
                this.c.put("com.vivo.push.a", d(listE.get(1)));
                this.c.put("com.vivo.push.b", d(listE.get(2)));
                this.c.put("com.vivo.push.c", d(listE.get(3)));
                this.c.put("com.vivo.push.d", d(listE.get(0)));
            } else {
                t.a("SharePreferenceManager", " initSecureCode error list is null ");
            }
            b(this.a);
        }
    }
}
