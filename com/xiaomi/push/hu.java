package com.xiaomi.push;

import com.xiaomi.push.hv;
import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class hu {
    public hz a;

    /* renamed from: a, reason: collision with other field name */
    public final ig f922a;

    /* renamed from: a, reason: collision with other field name */
    public final ByteArrayOutputStream f923a;

    public hu() {
        this(new hv.a());
    }

    public hu(ib ibVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f923a = byteArrayOutputStream;
        ig igVar = new ig(byteArrayOutputStream);
        this.f922a = igVar;
        this.a = ibVar.a(igVar);
    }

    public byte[] a(hp hpVar) {
        this.f923a.reset();
        hpVar.b(this.a);
        return this.f923a.toByteArray();
    }
}
