package com.xiaomi.push;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ca {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f279a;

    /* renamed from: a, reason: collision with other field name */
    public String f280a;
    public long b;
    public long c;

    public int a() {
        return this.a;
    }

    public ca() {
        this(0, 0L, 0L, null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public JSONObject m1291a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f279a);
        jSONObject.put("size", this.c);
        jSONObject.put("ts", this.b);
        jSONObject.put("wt", this.a);
        jSONObject.put("expt", this.f280a);
        return jSONObject;
    }

    public ca a(JSONObject jSONObject) {
        this.f279a = JSONObjectProtectorUtils.getLong(jSONObject, "cost");
        this.c = JSONObjectProtectorUtils.getLong(jSONObject, "size");
        this.b = JSONObjectProtectorUtils.getLong(jSONObject, "ts");
        this.a = JSONObjectProtectorUtils.getInt(jSONObject, "wt");
        this.f280a = jSONObject.optString("expt");
        return this;
    }

    public ca(int i, long j, long j2, Exception exc) {
        this.a = i;
        this.f279a = j;
        this.c = j2;
        this.b = System.currentTimeMillis();
        if (exc != null) {
            this.f280a = exc.getClass().getSimpleName();
        }
    }
}
