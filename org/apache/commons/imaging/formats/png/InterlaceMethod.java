package org.apache.commons.imaging.formats.png;

/* loaded from: classes13.dex */
public enum InterlaceMethod {
    NONE(false),
    ADAM7(true);

    public final boolean progressive;

    public boolean isProgressive() {
        return this.progressive;
    }

    InterlaceMethod(boolean z) {
        this.progressive = z;
    }
}
