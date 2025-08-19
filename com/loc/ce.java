package com.loc;

import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes41.dex */
public final class ce extends ck {
    public ByteArrayOutputStream a;

    public ce() {
        this.a = new ByteArrayOutputStream();
    }

    public ce(ck ckVar) {
        super(ckVar);
        this.a = new ByteArrayOutputStream();
    }

    @Override // com.loc.ck
    public final byte[] a(byte[] bArr) throws IOException {
        byte[] byteArray = this.a.toByteArray();
        try {
            this.a.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.loc.ck
    public final void b(byte[] bArr) {
        try {
            this.a.write(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
