package com.bytedance.mira.signature;

import X.C2363031HVi;
import X.C2363061HVl;
import X.C459110Hsg;
import X.C459120Hsh;
import android.util.ArrayMap;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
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
public final class ApkSignatureSchemeV3Verifier {

    /* loaded from: classes3.dex */
    public static class PlatformNotSupportedException extends Exception {
        public PlatformNotSupportedException(String str) {
            super(str);
        }
    }

    public static C459120Hsh LIZIZ(String str) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            C459120Hsh c459120HshLIZ = LIZ(randomAccessFile);
            randomAccessFile.close();
            return c459120HshLIZ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                    throw th2;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }

    public static C459120Hsh LIZ(RandomAccessFile randomAccessFile) throws SignatureNotFoundException, InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, CertificateException, InvalidAlgorithmParameterException {
        C2363031HVi c2363031HViLIZJ = C2363061HVl.LIZJ(randomAccessFile, -262969152);
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferLJI = C2363061HVl.LJI(c2363031HViLIZJ.LIZ);
                int i = 0;
                C459120Hsh c459120HshLIZLLL = null;
                while (byteBufferLJI.hasRemaining()) {
                    try {
                        c459120HshLIZLLL = LIZLLL(C2363061HVl.LJI(byteBufferLJI), arrayMap, certificateFactory);
                        i++;
                    } catch (PlatformNotSupportedException unused) {
                    } catch (IOException e) {
                        e = e;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to parse/verify signer #");
                        sb.append(i);
                        sb.append(" block");
                        throw new SecurityException(StringBuilderCache.release(sb), e);
                    } catch (SecurityException e2) {
                        e = e2;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Failed to parse/verify signer #");
                        sb2.append(i);
                        sb2.append(" block");
                        throw new SecurityException(StringBuilderCache.release(sb2), e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("Failed to parse/verify signer #");
                        sb22.append(i);
                        sb22.append(" block");
                        throw new SecurityException(StringBuilderCache.release(sb22), e);
                    }
                }
                if (i >= 1 && c459120HshLIZLLL != null) {
                    if (i == 1) {
                        if (!arrayMap.isEmpty()) {
                            C2363061HVl.LJIILIIL(arrayMap, randomAccessFile, c2363031HViLIZJ);
                            if (arrayMap.containsKey(3)) {
                                C2363061HVl.LJIIJ((byte[]) arrayMap.get(3), randomAccessFile.length(), c2363031HViLIZJ);
                            }
                            return c459120HshLIZLLL;
                        }
                        throw new SecurityException("No content digests found");
                    }
                    throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    public static C459120Hsh LIZJ(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i;
        ArrayList arrayList = (ArrayList) list;
        X509Certificate[] x509CertificateArr = (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        C459110Hsg c459110Hsg = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferLJI = C2363061HVl.LJI(byteBuffer);
            if (byteBufferLJI.remaining() >= 4) {
                if (byteBufferLJI.getInt() == 1000370060) {
                    if (c459110Hsg == null) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        try {
                            try {
                                byteBufferLJI.getInt();
                                HashSet hashSet = new HashSet();
                                i = 0;
                                VerbatimX509Certificate verbatimX509Certificate = null;
                                int i2 = -1;
                                while (byteBufferLJI.hasRemaining()) {
                                    try {
                                        i++;
                                        ByteBuffer byteBufferLJI2 = C2363061HVl.LJI(byteBufferLJI);
                                        ByteBuffer byteBufferLJI3 = C2363061HVl.LJI(byteBufferLJI2);
                                        int i3 = byteBufferLJI2.getInt();
                                        int i4 = byteBufferLJI2.getInt();
                                        byte[] bArrLJIIJJI = C2363061HVl.LJIIJJI(byteBufferLJI2);
                                        if (verbatimX509Certificate != null) {
                                            Pair<String, ? extends AlgorithmParameterSpec> pairLJIIIZ = C2363061HVl.LJIIIZ(i2);
                                            PublicKey publicKey = verbatimX509Certificate.getPublicKey();
                                            Signature signature = Signature.getInstance((String) pairLJIIIZ.first);
                                            signature.initVerify(publicKey);
                                            Object obj = pairLJIIIZ.second;
                                            if (obj != null) {
                                                signature.setParameter((AlgorithmParameterSpec) obj);
                                            }
                                            signature.update(byteBufferLJI3);
                                            if (!signature.verify(bArrLJIIJJI)) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("Unable to verify signature of certificate #");
                                                sb.append(i);
                                                sb.append(" using ");
                                                sb.append((String) pairLJIIIZ.first);
                                                sb.append(" when verifying Proof-of-rotation record");
                                                throw new SecurityException(StringBuilderCache.release(sb));
                                            }
                                        }
                                        byteBufferLJI3.rewind();
                                        byte[] bArrLJIIJJI2 = C2363061HVl.LJIIJJI(byteBufferLJI3);
                                        int i5 = byteBufferLJI3.getInt();
                                        if (verbatimX509Certificate == null || i2 == i5) {
                                            verbatimX509Certificate = new VerbatimX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrLJIIJJI2)), bArrLJIIJJI2);
                                            if (!hashSet.contains(verbatimX509Certificate)) {
                                                hashSet.add(verbatimX509Certificate);
                                                arrayList2.add(verbatimX509Certificate);
                                                arrayList3.add(Integer.valueOf(i3));
                                                i2 = i4;
                                            } else {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("Encountered duplicate entries in Proof-of-rotation record at certificate #");
                                                sb2.append(i);
                                                sb2.append(".  All signing certificates should be unique");
                                                throw new SecurityException(StringBuilderCache.release(sb2));
                                            }
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("Signing algorithm ID mismatch for certificate #");
                                            sb3.append(i);
                                            sb3.append(" when verifying Proof-of-rotation record");
                                            throw new SecurityException(StringBuilderCache.release(sb3));
                                        }
                                    } catch (InvalidAlgorithmParameterException e) {
                                        e = e;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("Failed to verify signature over signed data for certificate #");
                                        sb4.append(i);
                                        sb4.append(" when verifying Proof-of-rotation record");
                                        throw new SecurityException(StringBuilderCache.release(sb4), e);
                                    } catch (InvalidKeyException e2) {
                                        e = e2;
                                        StringBuilder sb42 = StringBuilderCache.get();
                                        sb42.append("Failed to verify signature over signed data for certificate #");
                                        sb42.append(i);
                                        sb42.append(" when verifying Proof-of-rotation record");
                                        throw new SecurityException(StringBuilderCache.release(sb42), e);
                                    } catch (NoSuchAlgorithmException e3) {
                                        e = e3;
                                        StringBuilder sb422 = StringBuilderCache.get();
                                        sb422.append("Failed to verify signature over signed data for certificate #");
                                        sb422.append(i);
                                        sb422.append(" when verifying Proof-of-rotation record");
                                        throw new SecurityException(StringBuilderCache.release(sb422), e);
                                    } catch (SignatureException e4) {
                                        e = e4;
                                        StringBuilder sb4222 = StringBuilderCache.get();
                                        sb4222.append("Failed to verify signature over signed data for certificate #");
                                        sb4222.append(i);
                                        sb4222.append(" when verifying Proof-of-rotation record");
                                        throw new SecurityException(StringBuilderCache.release(sb4222), e);
                                    } catch (CertificateException e5) {
                                        e = e5;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("Failed to decode certificate #");
                                        sb5.append(i);
                                        sb5.append(" when verifying Proof-of-rotation record");
                                        throw new SecurityException(StringBuilderCache.release(sb5), e);
                                    }
                                }
                                c459110Hsg = new C459110Hsg(arrayList2, arrayList3);
                                try {
                                    if (arrayList2.size() > 0 && !Arrays.equals(((Certificate) arrayList2.get(arrayList2.size() - 1)).getEncoded(), x509CertificateArr[0].getEncoded())) {
                                        throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                                    }
                                } catch (CertificateEncodingException e6) {
                                    throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e6);
                                }
                            } catch (IOException | BufferUnderflowException e7) {
                                throw new IOException("Failed to parse Proof-of-rotation record", e7);
                            }
                        } catch (InvalidAlgorithmParameterException e8) {
                            e = e8;
                            i = 0;
                            StringBuilder sb42222 = StringBuilderCache.get();
                            sb42222.append("Failed to verify signature over signed data for certificate #");
                            sb42222.append(i);
                            sb42222.append(" when verifying Proof-of-rotation record");
                            throw new SecurityException(StringBuilderCache.release(sb42222), e);
                        } catch (InvalidKeyException e9) {
                            e = e9;
                            i = 0;
                            StringBuilder sb422222 = StringBuilderCache.get();
                            sb422222.append("Failed to verify signature over signed data for certificate #");
                            sb422222.append(i);
                            sb422222.append(" when verifying Proof-of-rotation record");
                            throw new SecurityException(StringBuilderCache.release(sb422222), e);
                        } catch (NoSuchAlgorithmException e10) {
                            e = e10;
                            i = 0;
                            StringBuilder sb4222222 = StringBuilderCache.get();
                            sb4222222.append("Failed to verify signature over signed data for certificate #");
                            sb4222222.append(i);
                            sb4222222.append(" when verifying Proof-of-rotation record");
                            throw new SecurityException(StringBuilderCache.release(sb4222222), e);
                        } catch (SignatureException e11) {
                            e = e11;
                            i = 0;
                            StringBuilder sb42222222 = StringBuilderCache.get();
                            sb42222222.append("Failed to verify signature over signed data for certificate #");
                            sb42222222.append(i);
                            sb42222222.append(" when verifying Proof-of-rotation record");
                            throw new SecurityException(StringBuilderCache.release(sb42222222), e);
                        } catch (CertificateException e12) {
                            e = e12;
                            i = 0;
                        }
                    } else {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                }
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Remaining buffer too short to contain additional attribute ID. Remaining: ");
                sb6.append(byteBufferLJI.remaining());
                throw new IOException(StringBuilderCache.release(sb6));
            }
        }
        return new C459120Hsh(x509CertificateArr, c459110Hsg);
    }

    public static C459120Hsh LIZLLL(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteBuffer byteBufferLJI = C2363061HVl.LJI(byteBuffer);
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        ByteBuffer byteBufferLJI2 = C2363061HVl.LJI(byteBuffer);
        byte[] bArrLJIIJJI = C2363061HVl.LJIIJJI(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = -1;
        byte[] bArrLJIIJJI2 = null;
        while (true) {
            int i5 = 8;
            if (byteBufferLJI2.hasRemaining()) {
                i3++;
                try {
                    ByteBuffer byteBufferLJI3 = C2363061HVl.LJI(byteBufferLJI2);
                    if (byteBufferLJI3.remaining() >= 8) {
                        int i6 = byteBufferLJI3.getInt();
                        arrayList.add(Integer.valueOf(i6));
                        if (i6 != 513 && i6 != 514 && i6 != 769 && i6 != 1057 && i6 != 1059 && i6 != 1061) {
                            switch (i6) {
                                case 257:
                                case 258:
                                case 259:
                                case 260:
                                    break;
                                default:
                                    continue;
                            }
                        }
                        if (i4 == -1 || C2363061HVl.LIZ(i6, i4) > 0) {
                            bArrLJIIJJI2 = C2363061HVl.LJIIJJI(byteBufferLJI3);
                            i4 = i6;
                        }
                    } else {
                        throw new SecurityException("Signature record too short");
                    }
                } catch (IOException | BufferUnderflowException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to parse signature record #");
                    sb.append(i3);
                    throw new SecurityException(StringBuilderCache.release(sb), e);
                }
            } else {
                if (i4 == -1) {
                    if (i3 == 0) {
                        throw new SecurityException("No signatures found");
                    }
                    throw new SecurityException("No supported signatures found");
                }
                String strLJIIIIZZ = C2363061HVl.LJIIIIZZ(i4);
                Pair<String, ? extends AlgorithmParameterSpec> pairLJIIIZ = C2363061HVl.LJIIIZ(i4);
                String str = (String) pairLJIIIZ.first;
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairLJIIIZ.second;
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strLJIIIIZZ).generatePublic(new X509EncodedKeySpec(bArrLJIIJJI));
                    Signature signature = Signature.getInstance(str);
                    signature.initVerify(publicKeyGeneratePublic);
                    if (algorithmParameterSpec != null) {
                        signature.setParameter(algorithmParameterSpec);
                    }
                    signature.update(byteBufferLJI);
                    if (signature.verify(bArrLJIIJJI2)) {
                        byteBufferLJI.clear();
                        ByteBuffer byteBufferLJI4 = C2363061HVl.LJI(byteBufferLJI);
                        ArrayList arrayList2 = new ArrayList();
                        int i7 = 0;
                        byte[] bArrLJIIJJI3 = null;
                        while (byteBufferLJI4.hasRemaining()) {
                            i7++;
                            try {
                                ByteBuffer byteBufferLJI5 = C2363061HVl.LJI(byteBufferLJI4);
                                if (byteBufferLJI5.remaining() >= i5) {
                                    int i8 = byteBufferLJI5.getInt();
                                    arrayList2.add(Integer.valueOf(i8));
                                    if (i8 == i4) {
                                        bArrLJIIJJI3 = C2363061HVl.LJIIJJI(byteBufferLJI5);
                                    }
                                    i5 = 8;
                                } else {
                                    throw new IOException("Record too short");
                                }
                            } catch (IOException | BufferUnderflowException e2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Failed to parse digest record #");
                                sb2.append(i7);
                                throw new IOException(StringBuilderCache.release(sb2), e2);
                            }
                        }
                        if (arrayList.equals(arrayList2)) {
                            int iLJII = C2363061HVl.LJII(i4);
                            byte[] bArr = (byte[]) ((ArrayMap) map).put(Integer.valueOf(iLJII), bArrLJIIJJI3);
                            if (bArr != null && !MessageDigest.isEqual(bArr, bArrLJIIJJI3)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(C2363061HVl.LJ(iLJII));
                                sb3.append(" contents digest does not match the digest specified by a preceding signer");
                                throw new SecurityException(StringBuilderCache.release(sb3));
                            }
                            ByteBuffer byteBufferLJI6 = C2363061HVl.LJI(byteBufferLJI);
                            ArrayList arrayList3 = new ArrayList();
                            int i9 = 0;
                            while (byteBufferLJI6.hasRemaining()) {
                                i9++;
                                byte[] bArrLJIIJJI4 = C2363061HVl.LJIIJJI(byteBufferLJI6);
                                try {
                                    arrayList3.add(new VerbatimX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrLJIIJJI4)), bArrLJIIJJI4));
                                } catch (CertificateException e3) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Failed to decode certificate #");
                                    sb4.append(i9);
                                    throw new SecurityException(StringBuilderCache.release(sb4), e3);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                if (Arrays.equals(bArrLJIIJJI, ((Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                    if (byteBufferLJI.getInt() == i) {
                                        if (byteBufferLJI.getInt() == i2) {
                                            return LIZJ(C2363061HVl.LJI(byteBufferLJI), arrayList3, certificateFactory);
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
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(str);
                    sb5.append(" signature did not verify");
                    throw new SecurityException(StringBuilderCache.release(sb5));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e4) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Failed to verify ");
                    sb6.append(str);
                    sb6.append(" signature");
                    throw new SecurityException(StringBuilderCache.release(sb6), e4);
                }
            }
        }
    }
}
