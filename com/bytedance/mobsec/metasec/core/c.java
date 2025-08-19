package com.bytedance.mobsec.metasec.core;

import X.InterfaceC442300HFx;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import ms.bd.c.s1;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class c {
    public String LIZ = "";
    public final String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public final String LJI = "";
    public final String LJII = "";
    public String LJIIIIZZ = "";
    public final String LJIIIZ = "";
    public int LJIIJ = -1;
    public final int LJIIJJI = -1;
    public int LJIIL = 99999;
    public Map<String, String> LJIILIIL = new HashMap();
    public final Map<String, String> LJIILJJIL = new HashMap();
    public InterfaceC442300HFx LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;

    public static abstract class a<T> extends c {
        public a(String str, String str2, int i) {
            this.LIZ = str;
            this.LJIIIIZZ = str2;
            this.LJIIL = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("appID or license must be set.");
            }
        }
    }

    public static String LIZIZ(Object obj) {
        return (obj == null || !(obj instanceof String)) ? "" : ((String) obj).trim();
    }

    public final synchronized String LIZ() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        jSONArray.put(LIZIZ(this.LIZ));
        jSONArray.put(LIZIZ(this.LJII));
        jSONArray.put(LIZIZ(this.LJI));
        jSONArray.put(LIZIZ(this.LJIIIIZZ));
        jSONArray.put(LIZIZ(s1.a()));
        jSONArray.put(LIZIZ(this.LIZIZ));
        jSONArray.put(LIZIZ(this.LIZJ));
        jSONArray.put(LIZIZ(this.LIZLLL));
        jSONArray.put(LIZIZ(this.LJ));
        jSONArray.put(LIZIZ(this.LJFF));
        jSONArray.put(String.valueOf(this.LJIIJ));
        jSONArray.put(String.valueOf(this.LJIIJJI));
        jSONArray.put(String.valueOf(this.LJIIL));
        jSONArray.put(LIZIZ(this.LJIILLIIL));
        jSONArray.put(String.valueOf(this.LJIIZILJ));
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry<String, String> entry : this.LJIILIIL.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                jSONArray2.put(LIZIZ(entry.getKey()));
                jSONArray2.put(LIZIZ(entry.getValue()));
            }
        }
        jSONArray.put(jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (Map.Entry entry2 : ((HashMap) this.LJIILJJIL).entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry2.getKey())) {
                jSONArray3.put(LIZIZ(entry2.getKey()));
                jSONArray3.put(LIZIZ(entry2.getValue()));
            }
        }
        jSONArray.put(jSONArray3);
        return jSONArray.toString();
    }
}
