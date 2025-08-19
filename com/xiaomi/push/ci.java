package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ci implements Comparable<ci> {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f299a;

    /* renamed from: a, reason: collision with other field name */
    public String f300a;

    /* renamed from: a, reason: collision with other field name */
    public final LinkedList<ca> f301a;

    public ci() {
        this(null, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f300a);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f299a);
        jSONObject.put("wt", this.a);
        jSONObject.put("host", this.f300a);
        JSONArray jSONArray = new JSONArray();
        Iterator<ca> it = this.f301a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m1291a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    public ci(String str) {
        this(str, 0);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ci ciVar) {
        if (ciVar == null) {
            return 1;
        }
        return ciVar.a - this.a;
    }

    public synchronized ci a(JSONObject jSONObject) {
        this.f299a = JSONObjectProtectorUtils.getLong(jSONObject, "tt");
        this.a = JSONObjectProtectorUtils.getInt(jSONObject, "wt");
        this.f300a = JSONObjectProtectorUtils.getString(jSONObject, "host");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            LinkedList<ca> linkedList = this.f301a;
            ca caVar = new ca();
            caVar.a(jSONObject2);
            linkedList.add(caVar);
        }
        return this;
    }

    public synchronized void a(ca caVar) {
        if (caVar != null) {
            this.f301a.add(caVar);
            int iA = caVar.a();
            if (iA > 0) {
                this.a += caVar.a();
            } else {
                int i = 0;
                for (int size = this.f301a.size() - 1; size >= 0 && this.f301a.get(size).a() < 0; size--) {
                    i++;
                }
                this.a += iA * i;
            }
            if (this.f301a.size() > 30) {
                this.a -= this.f301a.remove().a();
            }
        }
    }

    public ci(String str, int i) {
        this.f301a = new LinkedList<>();
        this.f299a = 0L;
        this.f300a = str;
        this.a = i;
    }
}
