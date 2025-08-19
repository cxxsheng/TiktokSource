package com.bytedance.interaction.game.ext.goldenFinger.predefine.security;

import X.C1501000p3P;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GoldenFingerFileValidate {
    public static final GoldenFingerFileValidate LIZ = new GoldenFingerFileValidate();

    public enum TypeEnum {
        MD5,
        SHA256,
        SIZE_SHA256
    }

    public static TypeEnum LIZ(String str) {
        if (Intrinsics.areEqual(str, "sha256")) {
            return TypeEnum.SHA256;
        }
        if (Intrinsics.areEqual(str, "mdf5")) {
            return TypeEnum.MD5;
        }
        if (Intrinsics.areEqual(str, "size_sha256")) {
            return TypeEnum.SIZE_SHA256;
        }
        return null;
    }

    public static String LIZIZ(File file, String str) throws NoSuchAlgorithmException, IOException {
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
                            CatcherTrace.reportThrowable(e, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                            C1501000p3P.LIZIZ("interactive_predefine", "Exception on closing input stream", null);
                            return string;
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                            C1501000p3P.LIZIZ("interactive_predefine", "Exception on closing input stream", null);
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                    C1501000p3P.LIZIZ("interactive_predefine", "Unable to process file ", null);
                    try {
                        fileInputStream.close();
                        return null;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/io/IOException", ProfileManager.VERSION);
                        C1501000p3P.LIZIZ("interactive_predefine", "Exception on closing input stream", null);
                        return null;
                    }
                }
            } catch (FileNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/io/FileNotFoundException", ProfileManager.VERSION);
                C1501000p3P.LIZIZ("interactive_predefine", "Exception while getting FileInputStream", null);
                return null;
            }
        } catch (NoSuchAlgorithmException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.int1.gam.ext2.gol.pre4.sec.gol1", "gfisig", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate.TypeEnum r16, java.lang.String r17, java.io.File r18) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate.LIZJ(com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate$TypeEnum, java.lang.String, java.io.File):boolean");
    }
}
