package com.facebook.imagepipeline.cache;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class ImageDiskEncryptUtils {
    public static final byte[] LIZ = {1, 2, 3, 2, 1, 8, 1, 2, 4, 3, 1, 2};

    public static byte[] LIZIZ() {
        byte[] bArr = new byte[32];
        int i = 0;
        do {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf("79e93ec548d39875969ea47be01345cc794f55626fd116f9b6cf4e5c77d313e4".substring(i2, i2 + 2), 16).byteValue();
            i++;
        } while (i < 32);
        return bArr;
    }

    public static byte[] LIZ(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i > -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static byte[] decryptBytes(InputStream inputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrLIZ = LIZ(inputStream);
        byte[] bArrLIZIZ = LIZIZ();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrLIZ, 0, bArrLIZ.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(LIZ);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrLIZIZ, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArrCopyOfRange);
    }

    public static byte[] encryptByte(InputStream inputStream) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrLIZ = LIZ(inputStream);
        byte[] bArrLIZIZ = LIZIZ();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrLIZ, 0, bArrLIZ.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(LIZ);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrLIZIZ, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArrCopyOfRange);
    }
}
