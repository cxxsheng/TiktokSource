package com.vivo.push;

import com.vivo.push.restructure.request.a.a.c;

/* loaded from: classes43.dex */
public final class h implements c.a<g> {
    @Override // com.vivo.push.restructure.request.a.a.c.a
    public final /* synthetic */ g a(String str) {
        return b(str);
    }

    public static g b(String str) {
        try {
            return new g(new com.vivo.push.restructure.request.a.a.a(str));
        } catch (Exception e) {
            com.vivo.push.util.t.a(8101, e.getMessage());
            return null;
        }
    }
}
