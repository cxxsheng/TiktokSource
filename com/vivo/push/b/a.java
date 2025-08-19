package com.vivo.push.b;

import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class a extends c {
    public ArrayList<String> a;

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final String toString() {
        return "AliasCommand:" + b();
    }

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("tags", this.a);
    }

    @Override // com.vivo.push.b.c, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.c("tags");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(boolean z, String str, ArrayList<String> arrayList) {
        int i;
        if (z) {
            i = 2002;
        } else {
            i = 2003;
        }
        super(i, str);
        this.a = arrayList;
    }
}
