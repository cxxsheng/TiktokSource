package org.android.spdy;

/* loaded from: classes3.dex */
public enum SpdySessionKind {
    NONE_SESSION(0),
    WIFI_SESSION(1),
    THREE_G_SESSION(2),
    TWO_G_SESSION(3);

    public int code;

    public int getint() {
        return this.code;
    }

    SpdySessionKind(int i) {
        this.code = i;
    }
}
