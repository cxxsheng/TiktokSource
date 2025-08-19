package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.security;

import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECPublicKeySpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

/* loaded from: classes41.dex */
public final class PetAIEncryptUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(7));

    public static Triple LIZLLL() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        ECNamedCurveParameterSpec parameterSpec = ECNamedCurveTable.getParameterSpec("secp256r1");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", (Provider) LIZ.getValue());
        keyPairGenerator.initialize(parameterSpec, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "generateKeyPair(...)");
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type org.bouncycastle.jce.interfaces.ECPublicKey");
        ECPoint q = ((ECPublicKey) publicKey).getQ();
        Intrinsics.checkNotNullExpressionValue(q, "getQ(...)");
        return new Triple(privateKey, publicKey, Base64.encodeToString(q.getEncoded(false), 0));
    }

    public static String LIZ(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] cArr = new char[bytes.length * 2];
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            int i2 = bytes[i] & 255;
            int i3 = i * 2;
            cArr[i3] = charArray[i2 >>> 4];
            cArr[i3 + 1] = charArray[i2 & 15];
        }
        return new String(cArr);
    }

    public static PublicKey LJ(byte[] bArr) {
        ECNamedCurveParameterSpec parameterSpec = ECNamedCurveTable.getParameterSpec("secp256r1");
        ECCurve curve = parameterSpec.getCurve();
        Intrinsics.checkNotNullExpressionValue(curve, "getCurve(...)");
        ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(curve.decodePoint(bArr), parameterSpec);
        KeyFactory keyFactory = KeyFactory.getInstance("EC", (Provider) LIZ.getValue());
        Intrinsics.checkNotNullExpressionValue(keyFactory, "getInstance(...)");
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(eCPublicKeySpec);
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }

    public static byte[] LJFF(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = str.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            CharsKt.checkRadix(16);
            bArr[i] = (byte) Integer.parseInt(strSubstring, 16);
        }
        return bArr;
    }

    public static byte[] LIZIZ(byte[] rawByte, Key secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(rawByte, "rawByte");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        if (rawByte.length >= 12) {
            byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(rawByte, 12, rawByte.length);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(ArraysKt___ArraysJvmKt.copyOfRange(rawByte, 0, 12));
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, ivParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return bArrDoFinal;
        }
        throw new IllegalStateException("rawByte size is less than NONCE_SIZE");
    }

    public static byte[] LIZJ(String encryptKey, byte[] rawData) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(encryptKey, "encryptKey");
        SecretKeySpec secretKeySpec = new SecretKeySpec(LJFF(encryptKey), "AES");
        byte[] bArr = new byte[12];
        new SecureRandom().nextBytes(bArr);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(rawData);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return ArraysKt___ArraysJvmKt.plus(bArr, bArrDoFinal);
    }
}
