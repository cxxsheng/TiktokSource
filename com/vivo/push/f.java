package com.vivo.push;

import com.vivo.push.restructure.request.a.a.c;

/* loaded from: classes43.dex */
public final class f implements c.a<e> {
    @Override // com.vivo.push.restructure.request.a.a.c.a
    public final /* synthetic */ e a(String str) {
        return b(str);
    }

    public static e b(String str) {
        try {
            return new e(new com.vivo.push.restructure.request.a.a.a(str));
        } catch (Exception e) {
            com.vivo.push.util.t.a(8101, e.getMessage());
            return null;
        }
    }
}
