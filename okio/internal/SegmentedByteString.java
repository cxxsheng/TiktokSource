package okio.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.C243816SegmentedByteString;
import okio.Segment;

/* renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* loaded from: classes47.dex */
public final class SegmentedByteString {
    public static final int commonGetSize(C243816SegmentedByteString c243816SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        return c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(C243816SegmentedByteString c243816SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        int hashCode$okio = c243816SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c243816SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c243816SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c243816SegmentedByteString.getDirectory$okio()[i];
            byte[] bArr = c243816SegmentedByteString.getSegments$okio()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c243816SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte[] commonToByteArray(C243816SegmentedByteString c243816SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        byte[] bArr = new byte[c243816SegmentedByteString.size()];
        int length = c243816SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c243816SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c243816SegmentedByteString.getDirectory$okio()[i];
            int i6 = i5 - i2;
            ArraysKt.copyInto(c243816SegmentedByteString.getSegments$okio()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final int segment(C243816SegmentedByteString c243816SegmentedByteString, int i) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c243816SegmentedByteString.getDirectory$okio(), i + 1, 0, c243816SegmentedByteString.getSegments$okio().length);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        return iBinarySearch;
    }

    public static final boolean commonEquals(C243816SegmentedByteString c243816SegmentedByteString, Object obj) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        if (obj != c243816SegmentedByteString) {
            if (obj instanceof ByteString) {
                ByteString byteString = (ByteString) obj;
                if (byteString.size() != c243816SegmentedByteString.size() || !c243816SegmentedByteString.rangeEquals(0, byteString, 0, c243816SegmentedByteString.size())) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static final byte commonInternalGet(C243816SegmentedByteString c243816SegmentedByteString, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length - 1], i, 1L);
        int iSegment = segment(c243816SegmentedByteString, i);
        if (iSegment == 0) {
            i2 = 0;
        } else {
            i2 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
        }
        return c243816SegmentedByteString.getSegments$okio()[iSegment][(i - i2) + c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final void forEachSegment(C243816SegmentedByteString c243816SegmentedByteString, Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = c243816SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c243816SegmentedByteString.getDirectory$okio()[length + i];
            int i4 = c243816SegmentedByteString.getDirectory$okio()[i];
            action.invoke(c243816SegmentedByteString.getSegments$okio()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final ByteString commonSubstring(C243816SegmentedByteString c243816SegmentedByteString, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c243816SegmentedByteString, i2);
        int i3 = 0;
        if (i >= 0) {
            if (iResolveDefaultParameter <= c243816SegmentedByteString.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i4 = iResolveDefaultParameter - i;
                if (i4 >= 0) {
                    if (i == 0 && iResolveDefaultParameter == c243816SegmentedByteString.size()) {
                        return c243816SegmentedByteString;
                    }
                    if (i == iResolveDefaultParameter) {
                        return ByteString.EMPTY;
                    }
                    int iSegment = segment(c243816SegmentedByteString, i);
                    int iSegment2 = segment(c243816SegmentedByteString, iResolveDefaultParameter - 1);
                    byte[][] bArr = (byte[][]) ArraysKt___ArraysJvmKt.copyOfRange(c243816SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
                    int[] iArr = new int[bArr.length * 2];
                    if (iSegment <= iSegment2) {
                        int i5 = 0;
                        int i6 = iSegment;
                        while (true) {
                            iArr[i5] = Math.min(c243816SegmentedByteString.getDirectory$okio()[i6] - i, i4);
                            int i7 = i5 + 1;
                            iArr[i5 + bArr.length] = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + i6];
                            if (i6 == iSegment2) {
                                break;
                            }
                            i6++;
                            i5 = i7;
                        }
                    }
                    if (iSegment != 0) {
                        i3 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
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
            sb2.append(c243816SegmentedByteString.size());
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

    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else if (i6 > i) {
                i4 = i5 - 1;
            } else {
                return i5;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonWrite(C243816SegmentedByteString c243816SegmentedByteString, Buffer buffer, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i4 = i + i2;
        int iSegment = segment(c243816SegmentedByteString, i);
        while (i < i4) {
            if (iSegment == 0) {
                i3 = 0;
            } else {
                i3 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
            }
            int i5 = c243816SegmentedByteString.getDirectory$okio()[iSegment] - i3;
            int i6 = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i4, i5 + i3) - i;
            int i7 = i6 + (i - i3);
            Segment segment = new Segment(c243816SegmentedByteString.getSegments$okio()[iSegment], i7, i7 + iMin, true, false);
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

    public static final void forEachSegment(C243816SegmentedByteString c243816SegmentedByteString, int i, int i2, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int i3;
        int iSegment = segment(c243816SegmentedByteString, i);
        while (i < i2) {
            if (iSegment == 0) {
                i3 = 0;
            } else {
                i3 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
            }
            int i4 = c243816SegmentedByteString.getDirectory$okio()[iSegment] - i3;
            int i5 = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i2, i4 + i3) - i;
            function3.invoke(c243816SegmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final void commonCopyInto(C243816SegmentedByteString c243816SegmentedByteString, int i, byte[] target, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c243816SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i2, j);
        int i5 = i3 + i;
        int iSegment = segment(c243816SegmentedByteString, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
            }
            int i6 = c243816SegmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i7 = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            int i8 = i7 + (i - i4);
            ArraysKt.copyInto(c243816SegmentedByteString.getSegments$okio()[iSegment], target, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C243816SegmentedByteString c243816SegmentedByteString, int i, byte[] other, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i < 0 || i > c243816SegmentedByteString.size() - i3 || i2 < 0 || i2 > other.length - i3) {
            return false;
        }
        int i5 = i3 + i;
        int iSegment = segment(c243816SegmentedByteString, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
            }
            int i6 = c243816SegmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i7 = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c243816SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i4), other, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final boolean commonRangeEquals(C243816SegmentedByteString c243816SegmentedByteString, int i, ByteString other, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(c243816SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i < 0 || i > c243816SegmentedByteString.size() - i3) {
            return false;
        }
        int i5 = i3 + i;
        int iSegment = segment(c243816SegmentedByteString, i);
        while (i < i5) {
            if (iSegment == 0) {
                i4 = 0;
            } else {
                i4 = c243816SegmentedByteString.getDirectory$okio()[iSegment - 1];
            }
            int i6 = c243816SegmentedByteString.getDirectory$okio()[iSegment] - i4;
            int i7 = c243816SegmentedByteString.getDirectory$okio()[c243816SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i5, i6 + i4) - i;
            if (!other.rangeEquals(i2, c243816SegmentedByteString.getSegments$okio()[iSegment], i7 + (i - i4), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
