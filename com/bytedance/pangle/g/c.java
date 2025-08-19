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
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes50.dex */
public final class c {

    /* loaded from: classes3.dex */
    public static class a extends Exception {
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final List<X509Certificate> a;
        public final List<Integer> b;

        public b(List<X509Certificate> list, List<Integer> list2) {
            this.a = list;
            this.b = list2;
        }
    }

    /* renamed from: com.bytedance.pangle.g.c$c, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0114c {
        public final X509Certificate[] a;
        public final b b;
        public byte[] c;

        public C0114c(X509Certificate[] x509CertificateArr, b bVar) {
            this.a = x509CertificateArr;
            this.b = bVar;
        }
    }

    public static C0114c a(RandomAccessFile randomAccessFile, m mVar) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, InvalidAlgorithmParameterException {
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferA = f.a(mVar.a);
                int i = 0;
                C0114c c0114cA = null;
                while (byteBufferA.hasRemaining()) {
                    try {
                        c0114cA = a(f.a(byteBufferA), arrayMap, certificateFactory);
                        i++;
                    } catch (a unused) {
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (SecurityException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i > 0 && c0114cA != null) {
                    if (i == 1) {
                        if (!arrayMap.isEmpty()) {
                            f.a(arrayMap, randomAccessFile, mVar);
                            if (arrayMap.containsKey(3)) {
                                c0114cA.c = f.a((byte[]) arrayMap.get(3), randomAccessFile.length(), mVar);
                            }
                            return c0114cA;
                        }
                        throw new SecurityException("No content digests found");
                    }
                    throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.pan24.g.c", "a", "java/security/cert/CertificateException", ProfileManager.VERSION);
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    public static b a(ByteBuffer byteBuffer, CertificateFactory certificateFactory) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        try {
            byteBuffer.getInt();
            HashSet hashSet = new HashSet();
            int i2 = -1;
            p pVar = null;
            while (byteBuffer.hasRemaining()) {
                i++;
                ByteBuffer byteBufferA = f.a(byteBuffer);
                ByteBuffer byteBufferA2 = f.a(byteBufferA);
                int i3 = byteBufferA.getInt();
                int i4 = byteBufferA.getInt();
                byte[] bArrB = f.b(byteBufferA);
                if (pVar != null) {
                    Pair<String, ? extends AlgorithmParameterSpec> pairD = f.d(i2);
                    PublicKey publicKey = pVar.getPublicKey();
                    Signature signature = Signature.getInstance((String) pairD.first);
                    signature.initVerify(publicKey);
                    Object obj = pairD.second;
                    if (obj != null) {
                        signature.setParameter((AlgorithmParameterSpec) obj);
                    }
                    signature.update(byteBufferA2);
                    if (!signature.verify(bArrB)) {
                        throw new SecurityException("Unable to verify signature of certificate #" + i + " using " + ((String) pairD.first) + " when verifying Proof-of-rotation record");
                    }
                }
                byteBufferA2.rewind();
                byte[] bArrB2 = f.b(byteBufferA2);
                int i5 = byteBufferA2.getInt();
                if (pVar == null || i2 == i5) {
                    pVar = new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrB2)), bArrB2);
                    if (!hashSet.contains(pVar)) {
                        hashSet.add(pVar);
                        arrayList.add(pVar);
                        arrayList2.add(Integer.valueOf(i3));
                        i2 = i4;
                    } else {
                        throw new SecurityException("Encountered duplicate entries in Proof-of-rotation record at certificate #" + i + ".  All signing certificates should be unique");
                    }
                } else {
                    throw new SecurityException("Signing algorithm ID mismatch for certificate #" + i + " when verifying Proof-of-rotation record");
                }
            }
            return new b(arrayList, arrayList2);
        } catch (IOException e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (BufferUnderflowException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (InvalidKeyException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (SignatureException e6) {
            e = e6;
            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (CertificateException e7) {
            CatcherTrace.reportThrowable(e7, "c.b.pan24.g.c", "a", "java/security/cert/CertificateException", ProfileManager.VERSION);
            throw new SecurityException("Failed to decode certificate #0 when verifying Proof-of-rotation record", e7);
        }
    }

    public static C0114c a(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        X509Certificate[] x509CertificateArr = (X509Certificate[]) list.toArray(new X509Certificate[list.size()]);
        b bVarA = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferA = f.a(byteBuffer);
            if (byteBufferA.remaining() >= 4) {
                if (byteBufferA.getInt() == 1000370060) {
                    if (bVarA == null) {
                        bVarA = a(byteBufferA, certificateFactory);
                        try {
                            if (bVarA.a.size() > 0) {
                                if (!Arrays.equals(bVarA.a.get(r1.size() - 1).getEncoded(), x509CertificateArr[0].getEncoded())) {
                                    throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                                }
                            } else {
                                continue;
                            }
                        } catch (CertificateEncodingException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/security/cert/CertificateEncodingException", ProfileManager.VERSION);
                            throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                        }
                    } else {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferA.remaining());
            }
        }
        return new C0114c(x509CertificateArr, bVarA);
    }

    public static C0114c a(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteBuffer byteBufferA = f.a(byteBuffer);
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        ByteBuffer byteBufferA2 = f.a(byteBuffer);
        byte[] bArrB = f.b(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i3 = -1;
        int i4 = 0;
        byte[] bArrB2 = null;
        while (byteBufferA2.hasRemaining()) {
            i4++;
            try {
                ByteBuffer byteBufferA3 = f.a(byteBufferA2);
                if (byteBufferA3.remaining() >= 8) {
                    int i5 = byteBufferA3.getInt();
                    arrayList.add(Integer.valueOf(i5));
                    if (i5 != 513 && i5 != 514 && i5 != 769 && i5 != 1057 && i5 != 1059 && i5 != 1061) {
                        switch (i5) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i3 == -1 || f.a(i5, i3) > 0) {
                        bArrB2 = f.b(byteBufferA3);
                        i3 = i5;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i4)), e);
            }
        }
        if (i3 == -1) {
            if (i4 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String strC = f.c(i3);
        Pair<String, ? extends AlgorithmParameterSpec> pairD = f.d(i3);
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
                byte[] bArrB3 = null;
                int i6 = 0;
                while (byteBufferA4.hasRemaining()) {
                    i6++;
                    try {
                        ByteBuffer byteBufferA5 = f.a(byteBufferA4);
                        if (byteBufferA5.remaining() >= 8) {
                            int i7 = byteBufferA5.getInt();
                            arrayList2.add(Integer.valueOf(i7));
                            if (i7 == i3) {
                                bArrB3 = f.b(byteBufferA5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException | BufferUnderflowException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pan24.g.c", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e2);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iA = f.a(i3);
                    byte[] bArrPut = map.put(Integer.valueOf(iA), bArrB3);
                    if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrB3)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(f.b(iA));
                        sb.append(" contents digest does not match the digest specified by a preceding signer");
                        throw new SecurityException(StringBuilderCache.release(sb));
                    }
                    ByteBuffer byteBufferA6 = f.a(byteBufferA);
                    ArrayList arrayList3 = new ArrayList();
                    int i8 = 0;
                    while (byteBufferA6.hasRemaining()) {
                        i8++;
                        byte[] bArrB4 = f.b(byteBufferA6);
                        try {
                            arrayList3.add(new p((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrB4)), bArrB4));
                        } catch (CertificateException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.pan24.g.c", "a", "java/security/cert/CertificateException", ProfileManager.VERSION);
                            throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i8)), e3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrB, ((Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            if (byteBufferA.getInt() == i) {
                                if (byteBufferA.getInt() == i2) {
                                    return a(f.a(byteBufferA), arrayList3, certificateFactory);
                                }
                                throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
                            }
                            throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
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
            CatcherTrace.reportThrowable(e4, "c.b.pan24.g.c", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new SecurityException("Failed to verify " + str + " signature", e4);
        }
    }
}
