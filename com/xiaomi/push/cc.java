package com.xiaomi.push;

import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cc {
    public String a;

    /* renamed from: a, reason: collision with other field name */
    public final ArrayList<cb> f285a = new ArrayList<>();

    /* renamed from: a, reason: collision with other method in class */
    public String m1296a() {
        return this.a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public ArrayList<cb> m1297a() {
        return this.f285a;
    }

    public cc() {
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m1298a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cb> it = this.f285a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m1293a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("\n");
        Iterator<cb> it = this.f285a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    public synchronized cb a() {
        for (int size = this.f285a.size() - 1; size >= 0; size--) {
            cb cbVar = this.f285a.get(size);
            if (cbVar.m1295a()) {
                cf.a().m1306a(cbVar.a());
                return cbVar;
            }
        }
        return null;
    }

    public cc(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a = str;
            return;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    public synchronized cc a(JSONObject jSONObject) {
        this.a = JSONObjectProtectorUtils.getString(jSONObject, "host");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            ArrayList<cb> arrayList = this.f285a;
            cb cbVar = new cb(this.a);
            cbVar.a(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
            arrayList.add(cbVar);
        }
        return this;
    }

    public synchronized void a(cb cbVar) {
        int i = 0;
        while (true) {
            if (i >= this.f285a.size()) {
                break;
            }
            if (this.f285a.get(i).a(cbVar)) {
                this.f285a.set(i, cbVar);
                break;
            }
            i++;
        }
        if (i >= this.f285a.size()) {
            this.f285a.add(cbVar);
        }
    }

    public synchronized void a(boolean z) {
        for (int size = this.f285a.size() - 1; size >= 0; size--) {
            cb cbVar = this.f285a.get(size);
            if (z) {
                if (cbVar.c()) {
                    this.f285a.remove(size);
                }
            } else if (!cbVar.b()) {
                this.f285a.remove(size);
            }
        }
    }
}
