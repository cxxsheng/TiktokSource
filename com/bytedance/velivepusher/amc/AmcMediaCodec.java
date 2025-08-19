package com.bytedance.velivepusher.amc;

import android.media.MediaCodec;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AmcMediaCodec {
    public static native int onEncodedFrame(ByteBuffer byteBuffer, int i, long j, long j2, long j3);

    public static int releaseOutputBuffer(MediaCodec mediaCodec, int i) {
        try {
            mediaCodec.releaseOutputBuffer(i, false);
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.velivepusher.amc.AmcMediaCodec", "releaseOutputBuffer", "java/lang/Throwable", ProfileManager.VERSION);
            return -1004;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (r1 < 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getEncodedFrame(android.media.MediaCodec r27, long r28, long r30) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "getEncodedFrame"
            java.lang.String r3 = "c.b.velivepusher.amc.AmcMediaCodec"
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
        La:
            r10 = 0
        Lb:
            r2 = -1004(0xfffffffffffffc14, float:NaN)
            r7 = r27
            if (r10 == 0) goto L80
            int r0 = releaseOutputBuffer(r7, r12)
            if (r0 == r2) goto L70
            r10 = 0
        L18:
            android.media.MediaCodec$BufferInfo r9 = new android.media.MediaCodec$BufferInfo
            r9.<init>()
            r0 = 100000(0x186a0, double:4.94066E-319)
            int r12 = r7.dequeueOutputBuffer(r9, r0)     // Catch: java.lang.Throwable -> L82
            r17 = r30
            r15 = r28
            if (r12 >= 0) goto L36
            r11 = 0
            r13 = 0
            int r1 = onEncodedFrame(r11, r12, r13, r15, r17)     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto Lb
            if (r1 >= 0) goto L36
            return r1
        L36:
            r10 = 1
            java.nio.ByteBuffer[] r0 = r7.getOutputBuffers()     // Catch: java.lang.Throwable -> L73
            r8 = r0[r12]     // Catch: java.lang.Throwable -> L73
            int r0 = r9.offset     // Catch: java.lang.Throwable -> L73
            r8.position(r0)     // Catch: java.lang.Throwable -> L73
            int r1 = r9.offset     // Catch: java.lang.Throwable -> L73
            int r0 = r9.size     // Catch: java.lang.Throwable -> L73
            int r1 = r1 + r0
            r8.limit(r1)     // Catch: java.lang.Throwable -> L73
            java.nio.ByteBuffer r19 = r8.slice()     // Catch: java.lang.Throwable -> L73
            int r8 = r9.flags     // Catch: java.lang.Throwable -> L61
            long r0 = r9.presentationTimeUs     // Catch: java.lang.Throwable -> L61
            r20 = r8
            r21 = r0
            r23 = r15
            r25 = r17
            int r1 = onEncodedFrame(r19, r20, r21, r23, r25)     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto Lb
            goto L68
        L61:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            r1 = -1011(0xfffffffffffffc0d, float:NaN)
            goto L79
        L68:
            if (r1 < 0) goto L79
            int r0 = releaseOutputBuffer(r7, r12)
            if (r0 != r2) goto La
        L70:
            r1 = -1004(0xfffffffffffffc14, float:NaN)
        L72:
            return r1
        L73:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            r1 = -1003(0xfffffffffffffc15, float:NaN)
        L79:
            int r0 = releaseOutputBuffer(r7, r12)
            if (r0 != r2) goto L72
            return r2
        L80:
            r10 = 0
            goto L18
        L82:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            r1 = -1001(0xfffffffffffffc17, float:NaN)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.velivepusher.amc.AmcMediaCodec.getEncodedFrame(android.media.MediaCodec, long, long):int");
    }
}
