package org.bouncycastle.mime;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.mime.smime.SMimeParserContext;

/* loaded from: classes41.dex */
public class CanonicalOutputStream extends FilterOutputStream {
    public static byte[] newline = {13, 10};
    public final boolean is7Bit;
    public int lastb;

    public CanonicalOutputStream(SMimeParserContext sMimeParserContext, Headers headers, OutputStream outputStream) {
        super(outputStream);
        this.lastb = -1;
        this.is7Bit = headers.getContentType() != null ? (headers.getContentType() == null || headers.getContentType().equals("binary")) ? false : true : sMimeParserContext.getDefaultContentTransferEncoding().equals("7bit");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(int r3) throws java.io.IOException {
        /*
            r2 = this;
            boolean r0 = r2.is7Bit
            if (r0 == 0) goto L22
            r1 = 13
            if (r3 != r1) goto L12
            java.io.OutputStream r1 = r2.out
            byte[] r0 = org.bouncycastle.mime.CanonicalOutputStream.newline
            r1.write(r0)
        Lf:
            r2.lastb = r3
            return
        L12:
            r0 = 10
            if (r3 != r0) goto L22
            int r0 = r2.lastb
            if (r0 == r1) goto Lf
            java.io.OutputStream r1 = r2.out
            byte[] r0 = org.bouncycastle.mime.CanonicalOutputStream.newline
            r1.write(r0)
            goto Lf
        L22:
            java.io.OutputStream r0 = r2.out
            r0.write(r3)
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mime.CanonicalOutputStream.write(int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        for (int i3 = i; i3 != i + i2; i3++) {
            write(bArr[i3]);
        }
    }

    public void writeln() throws IOException {
        ((FilterOutputStream) this).out.write(newline);
    }
}
