package okio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.SegmentedByteString, reason: case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C243816SegmentedByteString extends ByteString {
    public final transient int[] directory;
    public final transient byte[][] segments;

    public final int[] getDirectory$okio() {
        return this.directory;
    }

    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // okio.ByteString
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        Intrinsics.checkNotNull(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }

    @Override // okio.ByteString
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio == 0) {
            int length = getSegments$okio().length;
            int i = 0;
            hashCode$okio = 1;
            int i2 = 0;
            while (i < length) {
                int i3 = getDirectory$okio()[length + i];
                int i4 = getDirectory$okio()[i];
                byte[] bArr = getSegments$okio()[i];
                int i5 = (i4 - i2) + i3;
                while (i3 < i5) {
                    hashCode$okio = (hashCode$okio * 31) + bArr[i3];
                    i3++;
                }
                i++;
                i2 = i4;
            }
            setHashCode$okio(hashCode$okio);
        }
        return hashCode$okio;
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory$okio()[length + i];
            int i5 = getDirectory$okio()[i];
            int i6 = i5 - i2;
            ArraysKt.copyInto(getSegments$okio()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    public ByteString digest$okio(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = getDirectory$okio()[length + i];
            int i4 = getDirectory$okio()[i];
            messageDigest.update(getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ByteString) {
                ByteString byteString = (ByteString) obj;
                if (byteString.size() != size() || !rangeEquals(0, byteString, 0, size())) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i) {
        int i2;
        SegmentedByteString.checkOffsetAndCount(getDirectory$okio()[getSegments$okio().length - 1], i, 1L);
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        if (iSegment == 0) {
            i2 = 0;
        } else {
            i2 = getDirectory$okio()[iSegment - 1];
        }
        return getSegments$okio()[iSegment][(i - i2) + getDirectory$okio()[getSegments$okio().length + iSegment]];
    }

    @Override // okio.ByteString
    public void write(OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        int length = getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = getDirectory$okio()[length + i];
            int i4 = getDirectory$okio()[i];
            out.write(getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
    }

    @Override // okio.ByteString
    public int indexOf(byte[] other, int i) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toByteString().indexOf(other, i);
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] other, int i) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toByteString().lastIndexOf(other, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C243816SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString.EMPTY.getData$okio());
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    @Override // okio.ByteString
    public ByteString hmac$okio(String algorithm, ByteString key) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments$okio().length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = getDirectory$okio()[length + i];
                int i4 = getDirectory$okio()[i];
                mac.update(getSegments$okio()[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // okio.ByteString
    public ByteString substring(int i, int i2) {
        boolean z;
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, i2);
        int i3 = 0;
        if (i >= 0) {
            if (iResolveDefaultParameter <= size()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i4 = iResolveDefaultParameter - i;
                if (i4 >= 0) {
                    if (i == 0 && iResolveDefaultParameter == size()) {
                        return this;
                    }
                    if (i == iResolveDefaultParameter) {
                        return ByteString.EMPTY;
                    }
                    int iSegment = okio.internal.SegmentedByteString.segment(this, i);
                    int iSegment2 = okio.internal.SegmentedByteString.segment(this, iResolveDefaultParameter - 1);
                    byte[][] bArr = (byte[][]) ArraysKt___ArraysJvmKt.copyOfRange(getSegments$okio(), iSegment, iSegment2 + 1);
                    int[] iArr = new int[bArr.length * 2];
                    if (iSegment <= iSegment2) {
                        int i5 = 0;
                        int i6 = iSegment;
                        while (true) {
                            iArr[i5] = Math.min(getDirectory$okio()[i6] - i, i4);
                            int i7 = i5 + 1;
                            iArr[i5 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i6];
                            if (i6 == iSegment2) {
                                break;
                            }
                            i6++;
                            i5 = i7;
                        }
                    }
                    if (iSegment != 0) {
                        i3 = getDirectory$okio()[iSegment - 1];
                    }
                    int length = bArr.length;
                    iArr[length] = iArr[length] + (i - i3);
                    return new C243816SegmentedByteString(bArr, iArr);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endIndex=");
                sb.append(iResolveDefaultParameter);
                sb.append(" < beginIndex=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex=");
            sb2.append(iResolveDefaultParameter);
            sb2.append(" > length(");
            sb2.append(size());
            sb2.append(')');
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("beginIndex=");
        sb3.append(i);
        sb3.append(" < 0");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }

    @Override // okio.ByteString
    public void write$okio(Buffer buffer, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i4 = i + i2;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        while (i < i4) {
            if (iSegment == 0) {
                i3 = 0;
            } else {
                i3 = getDirectory$okio()[iSegment - 1];
            }
            int i5 = getDirectory$okio()[iSegment] - i3;
            int i6 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i5 + i3) - i;
            int i7 = i6 + (i - i3);
            Segment segment = new Segment(getSegments$okio()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + i2);
    }

    @Override // okio.ByteString
    public void copyInto(int i, byte[] target, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(target, "target");
        long j = i3;
        SegmentedByteString.checkOffsetAndCount(size(), i, j);
        SegmentedByteString.checkOffsetAndCount(target.length, i2, j);
        int i5 = i3 + i;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = getDirectory$okio()[iSegment - 1];
            }
            int i6 = getDirectory$okio()[iSegment] - i4;
            int i7 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            int i8 = i7 + (i - i4);
            ArraysKt.copyInto(getSegments$okio()[iSegment], target, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, ByteString other, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(other, "other");
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int i5 = i3 + i;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = getDirectory$okio()[iSegment - 1];
            }
            int i6 = getDirectory$okio()[iSegment] - i4;
            int i7 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            if (!other.rangeEquals(i2, getSegments$okio()[iSegment], i7 + (i - i4), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i, byte[] other, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(other, "other");
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > other.length - i3) {
            return false;
        }
        int i5 = i3 + i;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = getDirectory$okio()[iSegment - 1];
            }
            int i6 = getDirectory$okio()[iSegment] - i4;
            int i7 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            if (!SegmentedByteString.arrayRangeEquals(getSegments$okio()[iSegment], i7 + (i - i4), other, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
