package com.ss.edgeai.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class MD5 {
    public static String calcDigest(File file) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i > 0) {
                                messageDigest.update(bArr, 0, i);
                            } else {
                                String strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                                try {
                                    fileInputStream.close();
                                    return strReplace;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.edg.ut.md52", "calcDigest", "java/io/IOException", ProfileManager.VERSION);
                                    return strReplace;
                                }
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.edg.ut.md52", "calcDigest", "java/io/IOException", ProfileManager.VERSION);
                            throw new RuntimeException("Unable to process file for MD5", e2);
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.edg.ut.md52", "calcDigest", "java/io/IOException", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                }
            } catch (FileNotFoundException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.edg.ut.md52", "calcDigest", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        } catch (NoSuchAlgorithmException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.edg.ut.md52", "calcDigest", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isMatch(String str, File file) {
        String strCalcDigest;
        if (TextUtils.isEmpty(str) || file == null || (strCalcDigest = calcDigest(file)) == null) {
            return false;
        }
        return strCalcDigest.equalsIgnoreCase(str);
    }
}
