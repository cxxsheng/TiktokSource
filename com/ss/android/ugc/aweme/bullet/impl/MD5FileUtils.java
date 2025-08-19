package com.ss.android.ugc.aweme.bullet.impl;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public class MD5FileUtils {
    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr != null && bArr.length > 0) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return null;
    }

    public static String getFileMD5(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream2 = new FileInputStream(file);
                while (true) {
                    try {
                        int i = fileInputStream2.read(bArr, 0, 1024);
                        if (i != -1) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.md5", "gfimd5", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = fileInputStream2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.md5", "gfimd5", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return "";
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.im.md5", "gfimd5", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                return "";
                            }
                        }
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bul.im.md5", "gfimd5", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                fileInputStream2.close();
                return bytesToHexString(messageDigest.digest());
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
