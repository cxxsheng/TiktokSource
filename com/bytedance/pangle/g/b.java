package com.bytedance.pangle.g;

import android.util.ArrayMap;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes50.dex */
public final class b {
    public static void a(ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferA = f.a(byteBuffer);
            if (byteBufferA.remaining() >= 4) {
                if (byteBufferA.getInt() == -1091571699) {
                    if (byteBufferA.remaining() >= 4) {
                        if (byteBufferA.getInt() == 3) {
                            throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                        }
                    } else {
                        throw new IOException("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found " + byteBufferA.remaining());
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferA.remaining());
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class a {
        public final X509Certificate[][] a;
        public final byte[] b;

        public a(X509Certificate[][] x509CertificateArr, byte[] bArr) {
            this.a = x509CertificateArr;
            this.b = bArr;
        }
    }

    public static a a(RandomAccessFile randomAccessFile, m mVar) throws CertificateException {
        byte[] bArrA;
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferA = f.a(mVar.a);
                int i = 0;
                while (byteBufferA.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(a(f.a(byteBufferA), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pan24.g.b", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i > 0) {
                    if (!arrayMap.isEmpty()) {
                        f.a(arrayMap, randomAccessFile, mVar);
                        if (arrayMap.containsKey(3)) {
                            bArrA = f.a((byte[]) arrayMap.get(3), randomAccessFile.length(), mVar);
                        } else {
                            bArrA = null;
                        }
                        return new a((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]), bArrA);
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pan24.g.b", "a", "java/io/IOException", ProfileManager.VERSION);
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pan24.g.b", "a", "java/security/cert/CertificateException", ProfileManager.VERSION);
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    public static X509Certificate[] a(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteBuffer byteBufferA = f.a(byteBuffer);
        ByteBuffer byteBufferA2 = f.a(byteBuffer);
        byte[] bArrB = f.b(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = -1;
        byte[] bArrB2 = null;
        while (true) {
            int i3 = 8;
            boolean z = true;
            if (byteBufferA2.hasRemaining()) {
                i++;
                try {
                    ByteBuffer byteBufferA3 = f.a(byteBufferA2);
                    if (byteBufferA3.remaining() >= 8) {
                        int i4 = byteBufferA3.getInt();
                        arrayList.add(Integer.valueOf(i4));
                        if (i4 != 513 && i4 != 514 && i4 != 769 && i4 != 1057 && i4 != 1059 && i4 != 1061) {
                            switch (i4) {
                                case 257:
                                case 258:
                                case 259:
                                case 260:
                                    break;
                                default:
                                    z = false;
                                    break;
                            }
                        }
                        if (z && (i2 == -1 || f.a(i4, i2) > 0)) {
                            bArrB2 = f.b(byteBufferA3);
                            i2 = i4;
                        }
                    } else {
                        throw new SecurityException("Signature record too short");
                    }
                } catch (IOException | BufferUnderflowException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.g.b", "a", "java/io/IOException", ProfileManager.VERSION);
                    throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i)), e);
                }
            } else {
                if (i2 == -1) {
                    if (i == 0) {
                        throw new SecurityException("No signatures found");
                    }
                    throw new SecurityException("No supported signatures found");
                }
                String strC = f.c(i2);
                Pair<String, ? extends AlgorithmParameterSpec> pairD = f.d(i2);
                String str = (String) pairD.first;
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairD.second;
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strC).generatePublic(new X509EncodedKeySpec(bArrB));
                    Signature signature = Signature.getInstance(str);
                    signature.initVerify(publicKeyGeneratePublic);
                    if (algorithmParameterSpec != null) {
                        signature.setParameter(algorithmParameterSpec);
                    }
                    signature.update(byteBufferA);
                    if (signature.verify(bArrB2)) {
                        byteBufferA.clear();
                        ByteBuffer byteBufferA4 = f.a(byteBufferA);
                        ArrayList arrayList2 = new ArrayList();
                        int i5 = 0;
                        byte[] bArrB3 = null;
                        while (byteBufferA4.hasRemaining()) {
                            i5++;
                            try {
                                ByteBuffer byteBufferA5 = f.a(byteBufferA4);
                                if (byteBufferA5.remaining() >= i3) {
                                    int i6 = byteBufferA5.getInt();
                                    arrayList2.add(Integer.valueOf(i6));
                                    if (i6 == i2) {
                                        bArrB3 = f.b(byteBufferA5);
                                    }
                                    i3 = 8;
                                } else {
                                    throw new IOException("Record too short");
                                }
                            } catch (IOException | BufferUnderflowException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.pan24.g.b", "a", "java/io/IOException", ProfileManager.VERSION);
                                throw new IOException("Failed to parse digest record #".concat(String.valueOf(i5)), e2);
                            }
                        }
                        if (arrayList.equals(arrayList2)) {
                            int iA = f.a(i2);
                            byte[] bArrPut = map.put(Integer.valueOf(iA), bArrB3);
                            if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrB3)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(f.b(iA));
                                sb.append(" contents digest does not match the digest specified by a preceding signer");
                                throw new SecurityException(StringBuilderCache.release(sb));
                            }
                            ByteBuffer byteBufferA6 = f.a(byteBufferA);
                            ArrayList arrayList3 = new ArrayList();
                            int i7 = 0;
                            while (byteBufferA6.hasRemaining()) {
                                i7++;
                                byte[] bArrB4 = f.b(byteBufferA6);
                                try {
                                    arrayList3.add(new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrB4)), bArrB4));
                                } catch (CertificateException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.pan24.g.b", "a", "java/security/cert/CertificateException", ProfileManager.VERSION);
                                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i7)), e3);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                if (Arrays.equals(bArrB, ((Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                    a(f.a(byteBufferA));
                                    return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                                }
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                            throw new SecurityException("No certificates listed");
                        }
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" signature did not verify");
                    throw new SecurityException(StringBuilderCache.release(sb2));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.pan24.g.b", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                    throw new SecurityException("Failed to verify " + str + " signature", e4);
                }
            }
        }
    }
}
