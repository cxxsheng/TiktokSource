package com.vivo.push.b;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public final class y extends com.vivo.push.v {
    public String a;

    @Override // com.vivo.push.v
    public final String toString() {
        return "StopServiceCommand";
    }

    public y() {
        super(2008);
    }

    @Override // com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        dVar.a(Constants.PACKAGE_NAME, this.a);
    }

    public y(String str) {
        super(2008);
        this.a = str;
    }

    @Override // com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        this.a = dVar.a(Constants.PACKAGE_NAME);
    }
}
