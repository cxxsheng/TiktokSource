package org.android.spdy;

/* loaded from: classes3.dex */
public enum SpdyVersion {
    SPDY2(2),
    SPDY3(3),
    SPDY3DOT1(4);

    public int version;

    public int getInt() {
        return this.version;
    }

    SpdyVersion(int i) {
        this.version = i;
    }
}
