package com.vivo.push.b;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public final class t extends s {
    public ArrayList<String> a;
    public ArrayList<String> b;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnSetTagsCommand";
    }

    public final ArrayList<String> d() {
        return this.a;
    }

    public final List<String> e() {
        return this.b;
    }

    public t(int i) {
        super(i);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a(MiPushMessage.KEY_CONTENT, this.a);
        dVar.a("error_msg", this.b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.c(MiPushMessage.KEY_CONTENT);
        this.b = dVar.c("error_msg");
    }
}
