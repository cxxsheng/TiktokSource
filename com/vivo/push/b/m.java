package com.vivo.push.b;

import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class m extends s {
    public ArrayList<String> a;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnListTagCommand";
    }

    public final ArrayList<String> d() {
        return this.a;
    }

    public m() {
        super(8);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("tags_list", this.a);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.c("tags_list");
    }
}
