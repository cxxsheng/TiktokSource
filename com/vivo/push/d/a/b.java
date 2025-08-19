package com.vivo.push.d.a;

import android.text.TextUtils;
import com.vivo.push.restructure.request.a.a.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public final class b implements com.vivo.push.restructure.request.a.a.b {
    public static final b.a<b> a = new c();
    public String b;
    public List<com.vivo.push.d.b> c;
    public int d;

    public final List<String> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<com.vivo.push.d.b> it = this.c.iterator();
        while (it.hasNext()) {
            String strB = it.next().b();
            if (!TextUtils.isEmpty(strB)) {
                arrayList.add(strB);
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.restructure.request.a.a.b
    public final void a(com.vivo.push.restructure.request.a.a.a aVar) {
        aVar.a(this.b);
        aVar.a(this.d);
        aVar.a(this.c);
    }

    public b(com.vivo.push.restructure.request.a.a.a aVar) {
        this.c = new ArrayList();
        this.b = aVar.c();
        this.d = aVar.a();
        aVar.a(com.vivo.push.d.b.a, this.c);
    }

    public b(String str, List<com.vivo.push.d.b> list, int i) {
        new ArrayList();
        this.b = str;
        this.d = i;
        this.c = list;
    }
}
