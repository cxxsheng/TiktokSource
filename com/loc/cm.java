package com.loc;

import java.io.File;

/* loaded from: classes41.dex */
public final class cm extends cq {
    public int a;
    public String b;

    public cm(String str, cq cqVar) {
        super(cqVar);
        this.a = 30;
        this.b = str;
    }

    public static int a(String str) {
        int length = 0;
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            length = file.list().length;
            return length;
        } catch (Throwable th) {
            aw.b(th, "fus", "gfn");
            return length;
        }
    }

    @Override // com.loc.cq
    public final boolean a() {
        return a(this.b) >= this.a;
    }
}
