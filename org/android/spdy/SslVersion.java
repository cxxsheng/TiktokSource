package org.android.spdy;

/* loaded from: classes3.dex */
public enum SslVersion {
    SLIGHT_VERSION_V1(0);

    public int code;

    public int getint() {
        return this.code;
    }

    SslVersion(int i) {
        this.code = i;
    }
}
