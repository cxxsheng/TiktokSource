package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class hr extends ByteArrayOutputStream {
    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1674a() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public hr() {
    }

    public int a() {
        return ((ByteArrayOutputStream) this).count;
    }

    public hr(int i) {
        super(i);
    }
}
