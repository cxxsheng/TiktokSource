package org.apache.commons.imaging.common.bytesource;

import java.io.InputStream;

/* loaded from: classes41.dex */
public abstract class ByteSource {
    public final String filename;

    public abstract byte[] getBlock(long j, int i);

    public abstract InputStream getInputStream();

    public abstract long getLength();

    public final String getFilename() {
        return this.filename;
    }

    public ByteSource(String str) {
        this.filename = str;
    }
}
