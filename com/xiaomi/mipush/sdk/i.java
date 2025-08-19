package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.de;
import com.xiaomi.push.ge;
import com.xiaomi.push.gr;
import com.xiaomi.push.hd;

/* loaded from: classes3.dex */
public class i implements de {
    public Context a;

    @Override // com.xiaomi.push.de
    public String a() {
        return b.m1147a(this.a).d();
    }

    public i(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.de
    public void a(hd hdVar, ge geVar, gr grVar) {
        u.a(this.a).a((u) hdVar, geVar, grVar);
    }
}
