package com.vivo.push.restructure.a.a;

import com.GlobalProxyLancet;
import com.vivo.push.util.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class a<T> {
    public T a;
    public String b;
    public long c = -1;
    public int d = -1;
    public i e;
    public boolean f;
    public a g;

    public abstract int a(T t2);

    public final void a() {
        if (this.f) {
            com.vivo.push.util.g.a().execute(new b(this));
        } else {
            d();
        }
    }

    public final JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        for (a<T> aVar = this; aVar != null; aVar = aVar.g) {
            try {
                jSONArray.put(aVar.b());
            } catch (Exception e) {
                t.a("AbstractMessageNodeMoni", e);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = a((a<T>) this.a);
        this.c = System.currentTimeMillis() - jCurrentTimeMillis;
        int i = this.d;
        if (i != 0) {
            i iVar = this.e;
            if (iVar != null) {
                iVar.a(this, this.a, i);
                return;
            }
            return;
        }
        a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            return;
        }
        i iVar2 = this.e;
        if (iVar2 != null) {
            iVar2.a((i) this.a);
        }
    }

    public synchronized String b() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.b);
            jSONObject.put("code", this.d);
            jSONObject.put("cost", this.c);
        } catch (Exception e) {
            t.a("AbstractMessageNodeMoni", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public final void a(long j) {
        this.c = j;
    }

    public final void a(a aVar) {
        if (this != aVar) {
            this.g = aVar;
        }
    }

    public a(String str, T t2, i iVar) {
        this.b = str;
        this.a = t2;
        this.e = iVar;
    }
}
