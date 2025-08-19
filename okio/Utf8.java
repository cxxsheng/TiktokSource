package okio;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Utf8 {
    public static final boolean isIsoControl(int i) {
        if (i >= 0) {
            return i < 32 || (127 <= i && i < 160);
        }
        return false;
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 192) == 128;
    }

    public static final long size(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static final long size(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return size$default(str, i, 0, 2, null);
    }

    public static final long size(String str, int i, int i2) {
        int i3;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i >= 0) {
            if (i2 >= i) {
                if (i2 <= str.length()) {
                    long j = 0;
                    while (i < i2) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 < 128) {
                            j++;
                        } else {
                            if (cCharAt2 < 2048) {
                                i3 = 2;
                            } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                int i4 = i + 1;
                                if (i4 < i2) {
                                    cCharAt = str.charAt(i4);
                                } else {
                                    cCharAt = 0;
                                }
                                if (cCharAt2 <= 56319 && cCharAt >= 56320 && cCharAt <= 57343) {
                                    j += 4;
                                    i += 2;
                                } else {
                                    j++;
                                    i = i4;
                                }
                            } else {
                                i3 = 3;
                            }
                            j += i3;
                        }
                        i++;
                    }
                    return j;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endIndex > string.length: ");
                sb.append(i2);
                sb.append(" > ");
                sb.append(str.length());
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex < beginIndex: ");
            sb2.append(i2);
            sb2.append(" < ");
            sb2.append(i);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("beginIndex < 0: ");
        sb3.append(i);
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 1;
        if (i2 <= i3) {
            yield.invoke(65533);
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i3];
        if ((b2 & 192) == 128) {
            int i4 = (b2 ^ 3968) ^ (b << 6);
            if (i4 < 128) {
                yield.invoke(65533);
                return 2;
            }
            yield.invoke(Integer.valueOf(i4));
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 2;
        if (i2 <= i3) {
            yield.invoke(65533);
            int i4 = i + 1;
            if (i2 <= i4 || (bArr[i4] & 192) != 128) {
                return 1;
            }
            return 2;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & 192) == 128) {
            byte b3 = bArr[i3];
            if ((b3 & 192) == 128) {
                int i5 = ((b3 ^ (-123008)) ^ (b2 << 6)) ^ (b << 12);
                if (i5 < 2048) {
                    yield.invoke(65533);
                    return 3;
                }
                if (55296 <= i5 && i5 < 57344) {
                    yield.invoke(65533);
                    return 3;
                }
                yield.invoke(Integer.valueOf(i5));
                return 3;
            }
            yield.invoke(65533);
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 3;
        if (i2 <= i3) {
            yield.invoke(65533);
            int i4 = i + 1;
            if (i2 <= i4 || (bArr[i4] & 192) != 128) {
                return 1;
            }
            int i5 = i + 2;
            if (i2 <= i5 || (bArr[i5] & 192) != 128) {
                return 2;
            }
            return 3;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & 192) == 128) {
            byte b3 = bArr[i + 2];
            if ((b3 & 192) == 128) {
                byte b4 = bArr[i3];
                if ((b4 & 192) == 128) {
                    int i6 = (((b4 ^ 3678080) ^ (b3 << 6)) ^ (b2 << 12)) ^ (b << 18);
                    if (i6 > 1114111) {
                        yield.invoke(65533);
                        return 4;
                    }
                    if (55296 <= i6) {
                        if (i6 < 57344) {
                            yield.invoke(65533);
                            return 4;
                        }
                        if (i6 >= 65536) {
                            yield.invoke(Integer.valueOf(i6));
                            return 4;
                        }
                    }
                    yield.invoke(65533);
                    return 4;
                }
                yield.invoke(65533);
                return 3;
            }
            yield.invoke(65533);
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    public static final void processUtf8Bytes(String str, int i, int i2, Function1<? super Byte, Unit> yield) {
        int i3;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (Intrinsics.compare((int) cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i++;
                while (i < i2 && Intrinsics.compare((int) str.charAt(i), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i)));
                    i++;
                }
            } else {
                if (Intrinsics.compare((int) cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 <= cCharAt2 && cCharAt2 < 57344 && 1 != 0) {
                    if (Intrinsics.compare((int) cCharAt2, 56319) <= 0 && i2 > (i3 = i + 1) && 56320 <= (cCharAt = str.charAt(i3)) && cCharAt < 57344) {
                        int iCharAt = ((cCharAt2 << '\n') + str.charAt(i3)) - 56613888;
                        yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | ReportExperiment.MASK_REPORT)));
                        yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                        yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                        yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                        i += 2;
                    } else {
                        yield.invoke((byte) 63);
                    }
                } else {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                }
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void processUtf16Chars(byte[] r9, int r10, int r11, kotlin.jvm.functions.Function1<? super java.lang.Character, kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf16Chars(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void processUtf8CodePoints(byte[] r9, int r10, int r11, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf8CodePoints(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }
}
