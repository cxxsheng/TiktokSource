package org.bouncycastle.mime;

import java.io.InputStream;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class BoundaryLimitedInputStream extends InputStream {
    public final byte[] boundary;
    public final byte[] buf;
    public int bufOff = 0;
    public boolean ended;
    public int index;
    public int lastI;
    public final InputStream src;

    public BoundaryLimitedInputStream(InputStream inputStream, String str) {
        this.src = inputStream;
        this.boundary = Strings.toByteArray(str);
        this.buf = new byte[str.length() + 3];
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read() throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.ended
            r7 = -1
            if (r0 == 0) goto L6
            return r7
        L6:
            int r4 = r8.index
            int r3 = r8.bufOff
            r2 = 0
            if (r4 >= r3) goto L1f
            byte[] r0 = r8.buf
            int r1 = r4 + 1
            r8.index = r1
            r0 = r0[r4]
            r4 = r0 & 255(0xff, float:3.57E-43)
            if (r1 >= r3) goto L1a
            return r4
        L1a:
            r8.bufOff = r2
            r8.index = r2
            goto L25
        L1f:
            java.io.InputStream r0 = r8.src
            int r4 = r0.read()
        L25:
            r8.lastI = r4
            if (r4 >= 0) goto L2a
            return r7
        L2a:
            r0 = 13
            r3 = 10
            if (r4 == r0) goto L32
            if (r4 != r3) goto Laf
        L32:
            r8.index = r2
            if (r4 != r0) goto L48
            java.io.InputStream r0 = r8.src
            int r5 = r0.read()
            if (r5 != r3) goto L4e
            byte[] r2 = r8.buf
            int r1 = r8.bufOff
            int r0 = r1 + 1
            r8.bufOff = r0
            r2[r1] = r3
        L48:
            java.io.InputStream r0 = r8.src
            int r5 = r0.read()
        L4e:
            r3 = 45
            if (r5 != r3) goto L62
            byte[] r2 = r8.buf
            int r1 = r8.bufOff
            int r0 = r1 + 1
            r8.bufOff = r0
            r2[r1] = r3
            java.io.InputStream r0 = r8.src
            int r5 = r0.read()
        L62:
            if (r5 != r3) goto La2
            byte[] r1 = r8.buf
            int r0 = r8.bufOff
            int r6 = r0 + 1
            r8.bufOff = r6
            r1[r0] = r3
        L6e:
            int r1 = r8.bufOff
            int r1 = r1 - r6
            byte[] r0 = r8.boundary
            int r0 = r0.length
            r5 = 1
            if (r1 == r0) goto L92
            java.io.InputStream r0 = r8.src
            int r1 = r0.read()
            if (r1 < 0) goto L92
            byte[] r0 = r8.buf
            int r3 = r8.bufOff
            byte r2 = (byte) r1
            r0[r3] = r2
            byte[] r1 = r8.boundary
            int r0 = r3 - r6
            r0 = r1[r0]
            if (r2 == r0) goto L9d
            int r0 = r3 + 1
            r8.bufOff = r0
        L92:
            int r1 = r8.bufOff
            int r1 = r1 - r6
            byte[] r0 = r8.boundary
            int r0 = r0.length
            if (r1 != r0) goto Laf
            r8.ended = r5
            return r7
        L9d:
            int r0 = r3 + 1
            r8.bufOff = r0
            goto L6e
        La2:
            if (r5 < 0) goto Laf
            byte[] r2 = r8.buf
            int r1 = r8.bufOff
            int r0 = r1 + 1
            r8.bufOff = r0
            byte r0 = (byte) r5
            r2[r1] = r0
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mime.BoundaryLimitedInputStream.read():int");
    }
}
