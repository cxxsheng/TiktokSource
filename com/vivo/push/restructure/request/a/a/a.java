package com.vivo.push.restructure.request.a.a;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.vivo.push.restructure.request.a.a.c;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class a {
    public int a;
    public int b;
    public JSONArray c;

    public a() {
        this.c = new JSONArray();
    }

    public final String d() {
        JSONArray jSONArray = this.c;
        if (jSONArray != null) {
            return jSONArray.toString();
        }
        return "";
    }

    public final long b() {
        int i = this.a;
        if (i < this.b) {
            JSONArray jSONArray = this.c;
            this.a = i + 1;
            return JSONArrayProtectorUtils.getLong(jSONArray, i);
        }
        return 0L;
    }

    public final String c() {
        int i = this.a;
        if (i < this.b) {
            JSONArray jSONArray = this.c;
            this.a = i + 1;
            return JSONArrayProtectorUtils.getString(jSONArray, i);
        }
        return null;
    }

    public final int a() {
        int i = this.a;
        if (i < this.b) {
            JSONArray jSONArray = this.c;
            this.a = i + 1;
            return JSONArrayProtectorUtils.getInt(jSONArray, i);
        }
        return 0;
    }

    public final void a(long j) {
        this.c.put(j);
    }

    public final void a(String str) {
        this.c.put(str);
    }

    public a(String str) {
        JSONArray jSONArray = new JSONArray(str);
        this.c = jSONArray;
        this.a = 0;
        this.b = jSONArray.length();
    }

    public final void a(int i) {
        this.c.put(i);
    }

    public final <T extends c> void a(List<T> list) {
        if (list != null) {
            this.c.put(list.size());
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.c.put(it.next().a());
            }
            return;
        }
        this.c.put((Object) null);
    }

    public final <T extends c> void a(c.a<T> aVar, List<T> list) {
        T tA;
        int i = this.a;
        if (i < this.b && !this.c.isNull(i)) {
            JSONArray jSONArray = this.c;
            int i2 = this.a;
            this.a = i2 + 1;
            int i3 = JSONArrayProtectorUtils.getInt(jSONArray, i2);
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = this.a;
                if (i5 < this.b) {
                    JSONArray jSONArray2 = this.c;
                    this.a = i5 + 1;
                    tA = aVar.a(JSONArrayProtectorUtils.getString(jSONArray2, i5));
                } else {
                    tA = null;
                }
                list.add(tA);
            }
            return;
        }
        this.a++;
    }
}
