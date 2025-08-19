package org.apache.commons.imaging.formats.psd;

import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class PsdHeaderInfo {
    public static final Logger LOGGER = Logger.getLogger(PsdHeaderInfo.class.getName());
    public final int channels;
    public final int columns;
    public final int depth;
    public final int mode;
    public final byte[] reserved;
    public final int rows;
    public final int version;

    public PsdHeaderInfo(int i, byte[] bArr, int i2, int i3, int i4, int i5, int i6) {
        this.version = i;
        this.reserved = (byte[]) bArr.clone();
        this.channels = i2;
        this.rows = i3;
        this.columns = i4;
        this.depth = i5;
        this.mode = i6;
    }
}
