package com.vivo.push.b;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class z extends c {
    public ArrayList<String> a;

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final String toString() {
        return "TagCommand";
    }

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("tags", (Serializable) this.a);
    }

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.c("tags");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(boolean z, String str, ArrayList<String> arrayList) {
        int i;
        if (z) {
            i = 2004;
        } else {
            i = 2005;
        }
        super(i, str);
        this.a = arrayList;
    }
}
