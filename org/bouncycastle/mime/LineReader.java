package org.bouncycastle.mime;

import java.io.InputStream;

/* loaded from: classes41.dex */
public class LineReader {
    public int lastC = -1;
    public final InputStream src;

    public LineReader(InputStream inputStream) {
        this.src = inputStream;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0013, code lost:
    
        r3 = r5.src.read();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String readLine() {
        /*
            r5 = this;
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            int r3 = r5.lastC
            r2 = 13
            r0 = -1
            if (r3 == r0) goto L1e
            if (r3 != r2) goto L11
            java.lang.String r0 = ""
            return r0
        L11:
            r5.lastC = r0
        L13:
            r1 = 10
            if (r3 < 0) goto L3a
            if (r3 == r2) goto L25
            if (r3 == r1) goto L31
            r4.write(r3)
        L1e:
            java.io.InputStream r0 = r5.src
            int r3 = r0.read()
            goto L13
        L25:
            java.io.InputStream r0 = r5.src
            int r0 = r0.read()
            if (r0 == r1) goto L31
            if (r0 < 0) goto L31
            r5.lastC = r0
        L31:
            byte[] r0 = r4.toByteArray()
            java.lang.String r0 = org.bouncycastle.util.Strings.fromUTF8ByteArray(r0)
            return r0
        L3a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mime.LineReader.readLine():java.lang.String");
    }
}
