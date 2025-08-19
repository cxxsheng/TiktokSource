package com.bytedance.pangle.g;

import O.O;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes48.dex */
public final class f {
    public static final HashMap<String, SparseArray<m>> a = new HashMap<>();

    public static void a(Map<Integer, byte[]> map, RandomAccessFile randomAccessFile, m mVar) {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        ArrayMap arrayMap = new ArrayMap();
        boolean z = true;
        if (map.containsKey(1)) {
            arrayMap.put(1, map.get(1));
        }
        if (map.containsKey(2)) {
            arrayMap.put(2, map.get(2));
        }
        if (!arrayMap.isEmpty()) {
            try {
                a(arrayMap, randomAccessFile.getFD(), mVar);
                z = false;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.g.f", "a", "java/io/IOException", ProfileManager.VERSION);
                throw new SecurityException("Cannot get FD", e);
            }
        }
        if (!map.containsKey(3)) {
            if (z) {
                throw new SecurityException("No known digest exists for integrity check");
            }
            return;
        }
        try {
            if (!Arrays.equals(a(map.get(3), randomAccessFile.length(), mVar), g.a(randomAccessFile, mVar, new i() { // from class: com.bytedance.pangle.g.f.1
                @Override // com.bytedance.pangle.g.i
                public final ByteBuffer a(int i) {
                    return ByteBuffer.allocate(i);
                }
            }).b)) {
                throw new SecurityException("APK verity digest of contents did not verify");
            }
        } catch (IOException | DigestException | NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pan24.g.f", "a", "java/security/DigestException", ProfileManager.VERSION);
            throw new SecurityException("Error during verification", e2);
        }
    }

    public static byte[] a(byte[] bArr, long j, m mVar) {
        if (bArr.length != 40) {
            throw new SecurityException("Verity digest size is wrong: " + bArr.length);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.position(32);
        if (byteBufferOrder.getLong() != j - (mVar.c - mVar.b)) {
            throw new SecurityException("APK content size did not verify");
        }
        return Arrays.copyOfRange(bArr, 0, 32);
    }

    public static class a implements j {
        public final MessageDigest[] a;

        public a(MessageDigest[] messageDigestArr) {
            this.a = messageDigestArr;
        }

        @Override // com.bytedance.pangle.g.j
        public final void a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            for (MessageDigest messageDigest : this.a) {
                byteBufferSlice.position(0);
                messageDigest.update(byteBufferSlice);
            }
        }
    }

    public static String b(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
                }
                return "SHA-256";
            }
            return "SHA-512";
        }
        return "SHA-256";
    }

    public static int e(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
                }
                return 32;
            }
            return 64;
        }
        return 32;
    }

    public static int a(int i) {
        if (i != 513) {
            if (i != 514) {
                if (i != 769) {
                    if (i == 1057 || i == 1059 || i == 1061) {
                        return 3;
                    }
                    switch (i) {
                        case 257:
                        case 259:
                            return 1;
                        case 258:
                        case 260:
                            return 2;
                        default:
                            throw new IllegalArgumentException(O.C("Unknown signature algorithm: 0x", Long.toHexString(i)));
                    }
                }
                return 1;
            }
            return 2;
        }
        return 1;
    }

    public static byte[] b(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        throw new IOException("Negative length");
    }

    public static String c(int i) {
        if (i != 513 && i != 514) {
            if (i != 769) {
                if (i != 1057) {
                    if (i != 1059) {
                        if (i != 1061) {
                            switch (i) {
                                case 257:
                                case 258:
                                case 259:
                                case 260:
                                    return "RSA";
                                default:
                                    throw new IllegalArgumentException(O.C("Unknown signature algorithm: 0x", Long.toHexString(i)));
                            }
                        }
                        return "DSA";
                    }
                    return "EC";
                }
                return "RSA";
            }
            return "DSA";
        }
        return "EC";
    }

    public static Pair<String, ? extends AlgorithmParameterSpec> d(int i) {
        if (i != 513) {
            if (i != 514) {
                if (i != 769) {
                    if (i != 1057) {
                        if (i != 1059) {
                            if (i != 1061) {
                                switch (i) {
                                    case 257:
                                        return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                                    case 258:
                                        return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                                    case 259:
                                        break;
                                    case 260:
                                        return Pair.create("SHA512withRSA", null);
                                    default:
                                        throw new IllegalArgumentException(O.C("Unknown signature algorithm: 0x", Long.toHexString(i)));
                                }
                            }
                        }
                    }
                    return Pair.create("SHA256withRSA", null);
                }
                return Pair.create("SHA256withDSA", null);
            }
            return Pair.create("SHA512withECDSA", null);
        }
        return Pair.create("SHA256withECDSA", null);
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return b(byteBuffer, i);
                }
                throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static void a(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) ((i >>> 24) & 255);
    }

    public static ByteBuffer b(ByteBuffer byteBuffer, int i) {
        if (i >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i2 = i + iPosition;
            if (i2 >= iPosition && i2 <= iLimit) {
                byteBuffer.limit(i2);
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    byteBuffer.position(i2);
                    return byteBufferSlice;
                } finally {
                    byteBuffer.limit(iLimit);
                }
            }
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
    }

    public static int a(int i, int i2) {
        int iA = a(i);
        int iA2 = a(i2);
        if (iA != 1) {
            if (iA != 2) {
                if (iA == 3) {
                    if (iA2 == 1) {
                        return 1;
                    }
                    if (iA2 == 2) {
                        return -1;
                    }
                    if (iA2 == 3) {
                        return 0;
                    }
                    throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(iA2)));
                }
                throw new IllegalArgumentException("Unknown digestAlgorithm1: ".concat(String.valueOf(iA)));
            }
            if (iA2 != 1) {
                if (iA2 == 2) {
                    return 0;
                }
                if (iA2 != 3) {
                    throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(iA2)));
                }
            }
            return 1;
        }
        if (iA2 == 1) {
            return 0;
        }
        if (iA2 == 2 || iA2 == 3) {
            return -1;
        }
        throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(iA2)));
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, int i) {
        if (i >= 8) {
            int iCapacity = byteBuffer.capacity();
            if (i <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i);
                    byteBuffer.position(8);
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(iLimit);
                    byteBuffer.position(iPosition);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i + " > " + iCapacity);
        }
        throw new IllegalArgumentException("end < start: " + i + " < 8");
    }

    public static byte[][] a(int[] iArr, k[] kVarArr) throws DigestException {
        int i;
        long j = 0;
        long jA = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= 3) {
                break;
            }
            jA += ((kVarArr[i2].a() + Config.DEFAULT_MAX_FILE_LENGTH) - 1) / Config.DEFAULT_MAX_FILE_LENGTH;
            i2++;
        }
        if (jA < 2097151) {
            int i3 = (int) jA;
            byte[][] bArr = new byte[iArr.length][];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                byte[] bArr2 = new byte[(e(iArr[i4]) * i3) + 5];
                bArr2[0] = 90;
                a(i3, bArr2);
                bArr[i4] = bArr2;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            int length = iArr.length;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String strB = b(iArr[i5]);
                try {
                    messageDigestArr[i5] = MessageDigest.getInstance(strB);
                } catch (NoSuchAlgorithmException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.g.f", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strB);
                    sb.append(" digest not supported");
                    throw new RuntimeException(StringBuilderCache.release(sb), e);
                }
            }
            a aVar = new a(messageDigestArr);
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            for (i = 3; i6 < i; i = 3) {
                k kVar = kVarArr[i6];
                long jA2 = kVar.a();
                long j2 = 0;
                while (jA2 > j) {
                    int iMin = (int) Math.min(jA2, Config.DEFAULT_MAX_FILE_LENGTH);
                    a(iMin, bArr3);
                    for (int i9 = 0; i9 < length; i9++) {
                        messageDigestArr[i9].update(bArr3);
                    }
                    try {
                        kVar.a(aVar, j2, iMin);
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            int i11 = iArr[i10];
                            byte[] bArr4 = bArr[i10];
                            int iE = e(i11);
                            MessageDigest messageDigest = messageDigestArr[i10];
                            int iDigest = messageDigest.digest(bArr4, (i8 * iE) + 5, iE);
                            if (iDigest != iE) {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                            }
                        }
                        long j3 = iMin;
                        j2 += j3;
                        jA2 -= j3;
                        i8++;
                        j = 0;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pan24.g.f", "a", "java/io/IOException", ProfileManager.VERSION);
                        throw new DigestException("Failed to digest chunk #" + i8 + " of section #" + i7, e2);
                    }
                }
                i7++;
                i6++;
                j = 0;
            }
            byte[][] bArr5 = new byte[iArr.length][];
            for (int i12 = 0; i12 < iArr.length; i12++) {
                int i13 = iArr[i12];
                byte[] bArr6 = bArr[i12];
                String strB2 = b(i13);
                try {
                    bArr5[i12] = MessageDigest.getInstance(strB2).digest(bArr6);
                } catch (NoSuchAlgorithmException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.pan24.g.f", "a", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strB2);
                    sb2.append(" digest not supported");
                    throw new RuntimeException(StringBuilderCache.release(sb2), e3);
                }
            }
            return bArr5;
        }
        throw new DigestException("Too many chunks: ".concat(String.valueOf(jA)));
    }

    public static void a(String str, RandomAccessFile randomAccessFile, int... iArr) throws n, IOException {
        Pair<ByteBuffer, Long> pairA;
        long j;
        long j2;
        long j3;
        a.put(str, new SparseArray<>());
        if (randomAccessFile.length() >= 22 && ((pairA = s.a(randomAccessFile, 0)) != null || (pairA = s.a(randomAccessFile, 65535)) != null)) {
            ByteBuffer byteBuffer = (ByteBuffer) pairA.first;
            long jLongValue = ((Long) pairA.second).longValue();
            long j4 = jLongValue - 20;
            if (j4 >= 0) {
                randomAccessFile.seek(j4);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new n("ZIP64 APK not supported");
                }
            }
            s.a(byteBuffer);
            long jA = s.a(byteBuffer, byteBuffer.position() + 16);
            if (jA <= jLongValue) {
                s.a(byteBuffer);
                if (s.a(byteBuffer, byteBuffer.position() + 12) + jA == jLongValue) {
                    if (jA >= 32) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        byteBufferAllocate.order(byteOrder);
                        randomAccessFile.seek(jA - byteBufferAllocate.capacity());
                        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
                        if (byteBufferAllocate.getLong(8) == 2334950737559900225L && byteBufferAllocate.getLong(16) == 3617552046287187010L) {
                            long j5 = byteBufferAllocate.getLong(0);
                            if (j5 >= byteBufferAllocate.capacity() && j5 <= 2147483639) {
                                int i = (int) (8 + j5);
                                long j6 = jA - i;
                                if (j6 >= 0) {
                                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
                                    byteBufferAllocate2.order(byteOrder);
                                    randomAccessFile.seek(j6);
                                    randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                                    int i2 = 0;
                                    long j7 = byteBufferAllocate2.getLong(0);
                                    if (j7 == j5) {
                                        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j6));
                                        if (pairCreate != null) {
                                            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
                                            long jLongValue2 = ((Long) pairCreate.second).longValue();
                                            if (byteBuffer2.order() == byteOrder) {
                                                ByteBuffer byteBufferA = a(byteBuffer2, byteBuffer2.capacity() - 24);
                                                HashSet hashSet = new HashSet();
                                                do {
                                                    hashSet.add(Integer.valueOf(iArr[i2]));
                                                    i2++;
                                                } while (i2 < 2);
                                                while (byteBufferA.hasRemaining() && byteBufferA.remaining() >= 8) {
                                                    long j8 = byteBufferA.getLong();
                                                    if (j8 >= 4 && j8 <= 2147483647L) {
                                                        int i3 = (int) j8;
                                                        int iPosition = byteBufferA.position() + i3;
                                                        if (i3 > byteBufferA.remaining()) {
                                                            return;
                                                        }
                                                        int i4 = byteBufferA.getInt();
                                                        if (hashSet.contains(Integer.valueOf(i4))) {
                                                            j = jLongValue2;
                                                            j2 = jA;
                                                            j3 = jLongValue;
                                                            a.get(str).put(i4, new m(b(byteBufferA, i3 - 4), jLongValue2, jA, jLongValue, byteBuffer));
                                                        } else {
                                                            j = jLongValue2;
                                                            j2 = jA;
                                                            j3 = jLongValue;
                                                        }
                                                        byteBufferA.position(iPosition);
                                                        jLongValue2 = j;
                                                        jA = j2;
                                                        jLongValue = j3;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                                        }
                                        return;
                                    }
                                    throw new n("APK Signing Block sizes in header and footer do not match: " + j7 + " vs " + j5);
                                }
                                throw new n("APK Signing Block offset out of range: ".concat(String.valueOf(j6)));
                            }
                            throw new n("APK Signing Block size out of range: ".concat(String.valueOf(j5)));
                        }
                        return;
                    }
                    throw new n("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(jA)));
                }
                throw new n("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            throw new n("ZIP Central Directory offset out of range: " + jA + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        throw new n("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static void a(Map<Integer, byte[]> map, FileDescriptor fileDescriptor, m mVar) {
        l lVar = new l(fileDescriptor, 0L, mVar.b);
        long j = mVar.c;
        l lVar2 = new l(fileDescriptor, j, mVar.d - j);
        ByteBuffer byteBufferDuplicate = mVar.e.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        long j2 = mVar.b;
        s.a(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() + 16;
        if (j2 >= 0 && j2 <= 4294967295L) {
            byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j2);
            h hVar = new h(byteBufferDuplicate);
            int size = map.size();
            int[] iArr = new int[size];
            Iterator<Integer> it = map.keySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().intValue();
                i++;
            }
            try {
                byte[][] bArrA = a(iArr, new k[]{lVar, lVar2, hVar});
                for (int i2 = 0; i2 < size; i2++) {
                    int i3 = iArr[i2];
                    if (!MessageDigest.isEqual(map.get(Integer.valueOf(i3)), bArrA[i2])) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(b(i3));
                        sb.append(" digest of contents did not verify");
                        throw new SecurityException(StringBuilderCache.release(sb));
                    }
                }
                return;
            } catch (DigestException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.g.f", "a", "java/security/DigestException", ProfileManager.VERSION);
                throw new SecurityException("Failed to compute digest(s) of contents", e);
            }
        }
        throw new IllegalArgumentException("uint32 value of out range: ".concat(String.valueOf(j2)));
    }
}
