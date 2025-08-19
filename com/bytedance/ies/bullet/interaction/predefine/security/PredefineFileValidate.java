package com.bytedance.ies.bullet.interaction.predefine.security;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PredefineFileValidate {
    public static final PredefineFileValidate LIZ = new PredefineFileValidate();

    public enum TypeEnum {
        MD5,
        SHA256,
        SIZE_SHA256
    }

    public static String LIZ(File file, String str) throws NoSuchAlgorithmException, IOException {
        int i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            Intrinsics.checkNotNullExpressionValue(messageDigest, "{\n            MessageDig…tance(signType)\n        }");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        int i2 = fileInputStream.read(bArr);
                        while (true) {
                            if (i2 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i2);
                            i2 = fileInputStream.read(bArr);
                        }
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            int i3 = b & 255;
                            if (i3 < 16) {
                                sb.append("0");
                            }
                            sb.append(Integer.toHexString(i3));
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                        try {
                            fileInputStream.close();
                            return string;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                            HybridLogger.INSTANCE.e("XPredefine", "Exception on closing input stream", null, null);
                            return string;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                        HybridLogger.INSTANCE.e("XPredefine", "Unable to process file ", null, null);
                        try {
                            fileInputStream.close();
                            return null;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                            HybridLogger.INSTANCE.e("XPredefine", "Exception on closing input stream", null, null);
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                        HybridLogger.INSTANCE.e("XPredefine", "Exception on closing input stream", null, null);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/io/FileNotFoundException", ProfileManager.VERSION);
                HybridLogger.INSTANCE.e("XPredefine", "Exception while getting FileInputStream", null, null);
                return null;
            }
        } catch (NoSuchAlgorithmException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.bul.int1.pre4.sec.pre8", "gfisig", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }
}
