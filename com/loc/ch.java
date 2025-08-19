package com.loc;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public final class ch extends ck {
    public StringBuilder a;
    public boolean b;

    public ch() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public ch(ck ckVar) {
        super(ckVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.loc.ck
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = y.a(this.a.toString());
        this.d = bArrA;
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return bArrA;
    }

    @Override // com.loc.ck
    public final void b(byte[] bArr) {
        String strA = y.a(bArr);
        if (this.b) {
            this.b = false;
        } else {
            this.a.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        StringBuilder sb = this.a;
        sb.append("{\"log\":\"");
        sb.append(strA);
        sb.append("\"}");
    }
}
