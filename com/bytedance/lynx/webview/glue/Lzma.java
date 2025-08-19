package com.bytedance.lynx.webview.glue;

import X.C21704119q8;
import X.C2405031Iyg;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes41.dex */
public class Lzma {
    public static boolean decompress(String str, String str2) {
        return decompress(new File(str), new File(str2));
    }

    public static boolean decompress(File file, File file2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    byte[] bArr = new byte[5];
                    if (bufferedInputStream2.read(bArr, 0, 5) != 5) {
                        C21704119q8.LIZIZ("LZMA", "input .lzma is too short");
                        try {
                            bufferedInputStream2.close();
                            bufferedOutputStream.close();
                            return false;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return false;
                        }
                    }
                    C2405031Iyg c2405031Iyg = new C2405031Iyg();
                    if (!c2405031Iyg.LIZIZ(bArr)) {
                        C21704119q8.LIZIZ("LZMA", "Incorrect stream properties");
                        try {
                            bufferedInputStream2.close();
                            bufferedOutputStream.close();
                            return false;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return false;
                        }
                    }
                    long j = 0;
                    int i = 0;
                    do {
                        int i2 = bufferedInputStream2.read();
                        if (i2 < 0) {
                            C21704119q8.LIZIZ("LZMA", "Can't read stream size");
                            try {
                                bufferedInputStream2.close();
                                bufferedOutputStream.close();
                                return false;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                return false;
                            }
                        }
                        j |= i2 << (i * 8);
                        i++;
                    } while (i < 8);
                    if (!c2405031Iyg.LIZ(bufferedInputStream2, bufferedOutputStream, j)) {
                        C21704119q8.LIZIZ("LZMA", "Error in data stream");
                        try {
                            bufferedInputStream2.close();
                            bufferedOutputStream.close();
                            return false;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return false;
                        }
                    }
                    bufferedOutputStream.flush();
                    try {
                        bufferedInputStream2.close();
                        bufferedOutputStream.close();
                        return true;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        return true;
                    }
                } catch (Exception e6) {
                    e = e6;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        try {
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            return false;
                        } catch (Exception e7) {
                            CatcherTrace.reportThrowable(e7, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            throw th;
                        } catch (Exception e8) {
                            CatcherTrace.reportThrowable(e8, "c.b.ly.we.glue.Lzma", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Exception e10) {
            e = e10;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ef, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        r6 = r7;
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f6, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f7, code lost:
    
        r6 = r7;
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ff, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ly.we.glue.Lzma", "decompressAndUnzip", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0105, code lost:
    
        r7.close();
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x010d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ly.we.glue.Lzma", "decompressAndUnzip", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0113, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0115, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0116, code lost:
    
        r7.close();
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x011c, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x011d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x011e, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ly.we.glue.Lzma", "decompressAndUnzip", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0124, code lost:
    
        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.1Iyg] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean decompressAndUnzip(java.lang.String r15, java.lang.String r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.glue.Lzma.decompressAndUnzip(java.lang.String, java.lang.String):boolean");
    }
}
