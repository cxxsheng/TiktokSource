package org.apache.commons.imaging.formats.jpeg;

import java.nio.ByteOrder;
import org.apache.commons.imaging.common.BinaryFileParser;

/* loaded from: classes41.dex */
public class JpegUtils extends BinaryFileParser {

    public interface Visitor {
        boolean beginSOS();

        void visitSOS(int i, byte[] bArr, byte[] bArr2);

        boolean visitSegment(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3);
    }

    public JpegUtils() {
        setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r17.beginSOS() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r3 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        r17.visitSOS(r10, r11, org.apache.commons.imaging.common.BinaryFunctions.getStreamBytes(r3));
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(java.lang.Integer.toString(r7));
        r1.append(" markers");
        org.apache.commons.imaging.internal.Debug.debug(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
    
        if (r3 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void traverseJFIF(org.apache.commons.imaging.common.bytesource.ByteSource r16, org.apache.commons.imaging.formats.jpeg.JpegUtils.Visitor r17) throws java.io.IOException {
        /*
            r15 = this;
            java.lang.String r4 = "segmentLengthBytes"
            java.io.InputStream r3 = r16.getInputStream()
            org.apache.commons.imaging.common.BinaryConstant r1 = org.apache.commons.imaging.formats.jpeg.JpegConstants.SOI     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = "Not a Valid JPEG File: doesn't begin with 0xffd8"
            org.apache.commons.imaging.common.BinaryFunctions.readAndVerifyBytes(r3, r1, r0)     // Catch: java.lang.Throwable -> La0
            r8 = 0
            r7 = 0
        Lf:
            r2 = 2
            byte[] r11 = new byte[r2]     // Catch: java.lang.Throwable -> La0
        L12:
            r5 = 1
            r0 = r11[r5]     // Catch: java.lang.Throwable -> La0
            r11[r8] = r0     // Catch: java.lang.Throwable -> La0
            java.lang.String r1 = "marker"
            java.lang.String r0 = "Could not read marker"
            byte r6 = org.apache.commons.imaging.common.BinaryFunctions.readByte(r1, r3, r0)     // Catch: java.lang.Throwable -> La0
            r11[r5] = r6     // Catch: java.lang.Throwable -> La0
            r5 = r11[r8]     // Catch: java.lang.Throwable -> La0
            r0 = r5 & 255(0xff, float:3.57E-43)
            r1 = 255(0xff, float:3.57E-43)
            if (r0 != r1) goto L12
            r0 = r6 & 255(0xff, float:3.57E-43)
            if (r0 == r1) goto L12
            r0 = r5 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            r10 = r6 & 255(0xff, float:3.57E-43)
            r10 = r10 | r0
            r0 = 65497(0xffd9, float:9.1781E-41)
            r9 = r17
            if (r10 == r0) goto L70
            r0 = 65498(0xffda, float:9.1782E-41)
            if (r10 == r0) goto L70
            byte[] r13 = org.apache.commons.imaging.common.BinaryFunctions.readBytes(r4, r3, r2, r4)     // Catch: java.lang.Throwable -> La0
            java.nio.ByteOrder r0 = r15.getByteOrder()     // Catch: java.lang.Throwable -> La0
            int r12 = org.apache.commons.imaging.common.ByteConversions.toUInt16(r13, r0)     // Catch: java.lang.Throwable -> La0
            if (r12 < r2) goto L68
            java.lang.String r2 = "Segment Data"
            int r1 = r12 + (-2)
            java.lang.String r0 = "Invalid Segment: insufficient data"
            byte[] r14 = org.apache.commons.imaging.common.BinaryFunctions.readBytes(r2, r3, r1, r0)     // Catch: java.lang.Throwable -> La0
            boolean r0 = r9.visitSegment(r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L5f
            goto L62
        L5f:
            int r7 = r7 + 1
            goto Lf
        L62:
            if (r3 == 0) goto L67
            r3.close()
        L67:
            return
        L68:
            org.apache.commons.imaging.ImageReadException r1 = new org.apache.commons.imaging.ImageReadException     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = "Invalid segment size"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La0
            throw r1     // Catch: java.lang.Throwable -> La0
        L70:
            boolean r0 = r9.beginSOS()     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L7c
            if (r3 == 0) goto L7b
            r3.close()
        L7b:
            return
        L7c:
            byte[] r0 = org.apache.commons.imaging.common.BinaryFunctions.getStreamBytes(r3)     // Catch: java.lang.Throwable -> La0
            r9.visitSOS(r10, r11, r0)     // Catch: java.lang.Throwable -> La0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = java.lang.Integer.toString(r7)     // Catch: java.lang.Throwable -> La0
            r1.append(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = " markers"
            r1.append(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La0
            org.apache.commons.imaging.internal.Debug.debug(r0)     // Catch: java.lang.Throwable -> La0
            if (r3 == 0) goto L9f
            r3.close()
        L9f:
            return
        La0:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> La2
        La2:
            r1 = move-exception
            if (r3 == 0) goto Lad
            r3.close()     // Catch: java.lang.Throwable -> La9
            throw r1
        La9:
            r0 = move-exception
            r2.addSuppressed(r0)
        Lad:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.imaging.formats.jpeg.JpegUtils.traverseJFIF(org.apache.commons.imaging.common.bytesource.ByteSource, org.apache.commons.imaging.formats.jpeg.JpegUtils$Visitor):void");
    }
}
