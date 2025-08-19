package com.google.protobuf;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public final class Utf8 {
    public static final Processor processor;

    public static int incompleteStateFor(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public static int incompleteStateFor(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int incompleteStateFor(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static final class UnsafeProcessor extends Processor {
        public static boolean isAvailable() {
            if (UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations()) {
                return true;
            }
            return false;
        }

        public static int unsafeEstimateConsecutiveAscii(long j, int i) {
            if (i < 16) {
                return 0;
            }
            int i2 = 8 - (((int) j) & 7);
            int i3 = i2;
            while (i3 > 0) {
                long j2 = 1 + j;
                if (UnsafeUtil.getByte(j) < 0) {
                    return i2 - i3;
                }
                i3--;
                j = j2;
            }
            int i4 = i - i2;
            while (i4 >= 8 && (UnsafeUtil.getLong(j) & (-9187201950435737472L)) == 0) {
                j += 8;
                i4 -= 8;
            }
            return i - i4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
        
            return -1;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int partialIsValidUtf8(long r11, int r13) {
            /*
                int r2 = unsafeEstimateConsecutiveAscii(r11, r13)
                long r0 = (long) r2
                long r11 = r11 + r0
                int r13 = r13 - r2
            L7:
                r2 = 0
                r6 = 0
            L9:
                r9 = 1
                if (r13 <= 0) goto L19
                long r0 = r11 + r9
                byte r6 = com.google.protobuf.UnsafeUtil.getByte(r11)
                if (r6 < 0) goto L1c
                int r13 = r13 + (-1)
                r11 = r0
                goto L9
            L19:
                if (r13 != 0) goto L1d
                return r2
            L1c:
                r11 = r0
            L1d:
                int r1 = r13 + (-1)
                r8 = -32
                r5 = -65
                r7 = -1
                if (r6 >= r8) goto L37
                if (r1 != 0) goto L29
                return r6
            L29:
                int r13 = r1 + (-1)
                r0 = -62
                if (r6 < r0) goto L36
                long r9 = r9 + r11
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r11)
                if (r0 <= r5) goto L8d
            L36:
                return r7
            L37:
                r0 = -16
                if (r6 >= r0) goto L62
                r0 = 2
                if (r1 >= r0) goto L43
                int r0 = unsafeIncompleteStateFor(r11, r6, r1)
                return r0
            L43:
                int r13 = r1 + (-2)
                long r3 = r11 + r9
                byte r2 = com.google.protobuf.UnsafeUtil.getByte(r11)
                if (r2 > r5) goto L5a
                r1 = -96
                if (r6 != r8) goto L5b
                if (r2 < r1) goto L5a
            L53:
                long r9 = r9 + r3
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r3)
                if (r0 <= r5) goto L8d
            L5a:
                return r7
            L5b:
                r0 = -19
                if (r6 != r0) goto L53
                if (r2 >= r1) goto L5a
                goto L53
            L62:
                r0 = 3
                if (r1 >= r0) goto L6a
                int r0 = unsafeIncompleteStateFor(r11, r6, r1)
                return r0
            L6a:
                int r13 = r1 + (-3)
                long r3 = r11 + r9
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r11)
                if (r0 > r5) goto L8c
                int r1 = r6 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8c
                long r1 = r3 + r9
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r3)
                if (r0 > r5) goto L8c
                long r9 = r9 + r1
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r1)
                if (r0 <= r5) goto L8d
            L8c:
                return r7
            L8d:
                r11 = r9
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(long, int):int");
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void encodeUtf8Direct(java.lang.CharSequence r23, java.nio.ByteBuffer r24) {
            /*
                Method dump skipped, instructions count: 353
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.encodeUtf8Direct(java.lang.CharSequence, java.nio.ByteBuffer):void");
        }

        public static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j, int i) {
            int i2 = 0;
            if (i < 16) {
                return 0;
            }
            do {
                long j2 = 1 + j;
                if (UnsafeUtil.getByte(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j2;
            } while (i2 < i);
            return i;
        }

        public static int unsafeIncompleteStateFor(long j, int i, int i2) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(j), UnsafeUtil.getByte(j + 1));
                    }
                    throw new AssertionError();
                }
                return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(j));
            }
            return Utf8.incompleteStateFor(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
        
            return -1;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int partialIsValidUtf8(byte[] r10, long r11, int r13) {
            /*
                int r0 = unsafeEstimateConsecutiveAscii(r10, r11, r13)
                int r13 = r13 - r0
                long r0 = (long) r0
                long r11 = r11 + r0
            L7:
                r2 = 0
                r6 = 0
            L9:
                r8 = 1
                if (r13 <= 0) goto L19
                long r0 = r11 + r8
                byte r6 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r6 < 0) goto L1c
                int r13 = r13 + (-1)
                r11 = r0
                goto L9
            L19:
                if (r13 != 0) goto L1d
                return r2
            L1c:
                r11 = r0
            L1d:
                int r1 = r13 + (-1)
                r2 = -32
                r5 = -65
                r7 = -1
                if (r6 >= r2) goto L37
                if (r1 != 0) goto L29
                return r6
            L29:
                int r13 = r1 + (-1)
                r0 = -62
                if (r6 < r0) goto L36
                long r8 = r8 + r11
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r0 <= r5) goto L8d
            L36:
                return r7
            L37:
                r0 = -16
                if (r6 >= r0) goto L62
                r0 = 2
                if (r1 >= r0) goto L43
                int r0 = unsafeIncompleteStateFor(r10, r6, r11, r1)
                return r0
            L43:
                int r13 = r1 + (-2)
                long r0 = r11 + r8
                byte r4 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r4 > r5) goto L5a
                r3 = -96
                if (r6 != r2) goto L5b
                if (r4 < r3) goto L5a
            L53:
                long r8 = r8 + r0
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r0)
                if (r0 <= r5) goto L8d
            L5a:
                return r7
            L5b:
                r2 = -19
                if (r6 != r2) goto L53
                if (r4 >= r3) goto L5a
                goto L53
            L62:
                r0 = 3
                if (r1 >= r0) goto L6a
                int r0 = unsafeIncompleteStateFor(r10, r6, r11, r1)
                return r0
            L6a:
                int r13 = r1 + (-3)
                long r3 = r11 + r8
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r0 > r5) goto L8c
                int r1 = r6 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8c
                long r1 = r3 + r8
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r3)
                if (r0 > r5) goto L8c
                long r8 = r8 + r1
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r1)
                if (r0 <= r5) goto L8d
            L8c:
                return r7
            L8d:
                r11 = r8
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(byte[], long, int):int");
        }

        public static int unsafeIncompleteStateFor(byte[] bArr, int i, long j, int i2) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(bArr, j), UnsafeUtil.getByte(bArr, j + 1));
                    }
                    throw new AssertionError();
                }
                return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(bArr, j));
            }
            return Utf8.incompleteStateFor(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r3) > (-65)) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r3) <= (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8Direct(int r15, java.nio.ByteBuffer r16, int r17, int r18) {
            /*
                Method dump skipped, instructions count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int encodeUtf8(java.lang.CharSequence r22, byte[] r23, int r24, int r25) {
            /*
                Method dump skipped, instructions count: 340
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.encodeUtf8(java.lang.CharSequence, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r17, r3) > (-65)) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00a7, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r17, r3) <= (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8(int r16, byte[] r17, int r18, int r19) {
            /*
                Method dump skipped, instructions count: 209
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }
    }

    static {
        Processor safeProcessor;
        if (UnsafeProcessor.isAvailable()) {
            safeProcessor = new UnsafeProcessor();
        } else {
            safeProcessor = new SafeProcessor();
        }
        processor = safeProcessor;
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    public static boolean isValidUtf8(ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iEncodedLengthGeneral = length;
        while (true) {
            if (i < length) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt < 2048) {
                    iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
                    i++;
                } else {
                    iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i);
                    break;
                }
            } else {
                break;
            }
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(iEncodedLengthGeneral + 4294967296L);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final class SafeProcessor extends Processor {
        @Override // com.google.protobuf.Utf8.Processor
        public void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
            encodeUtf8Default(charSequence, byteBuffer);
        }

        public static int partialIsValidUtf8(byte[] bArr, int i, int i2) {
            while (i < i2 && bArr[i] >= 0) {
                i++;
            }
            if (i >= i2) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bArr, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int partialIsValidUtf8NonAscii(byte[] r9, int r10, int r11) {
            /*
            L0:
                if (r10 < r11) goto L4
                r0 = 0
                return r0
            L4:
                int r8 = r10 + 1
                r7 = r9[r10]
                if (r7 >= 0) goto L6b
                r6 = -32
                r5 = -1
                r3 = -65
                if (r7 >= r6) goto L1f
                if (r8 < r11) goto L14
                return r7
            L14:
                r0 = -62
                if (r7 < r0) goto L1e
                int r10 = r8 + 1
                r0 = r9[r8]
                if (r0 <= r3) goto L0
            L1e:
                return r5
            L1f:
                r0 = -16
                if (r7 >= r0) goto L46
                int r0 = r11 + (-1)
                if (r8 < r0) goto L2c
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r9, r8, r11)
                return r0
            L2c:
                int r4 = r8 + 1
                r2 = r9[r8]
                if (r2 > r3) goto L3e
                r1 = -96
                if (r7 != r6) goto L3f
                if (r2 < r1) goto L3e
            L38:
                int r10 = r4 + 1
                r0 = r9[r4]
                if (r0 <= r3) goto L0
            L3e:
                return r5
            L3f:
                r0 = -19
                if (r7 != r0) goto L38
                if (r2 >= r1) goto L3e
                goto L38
            L46:
                int r0 = r11 + (-2)
                if (r8 < r0) goto L4f
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r9, r8, r11)
                return r0
            L4f:
                int r2 = r8 + 1
                r0 = r9[r8]
                if (r0 > r3) goto L6a
                int r1 = r7 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L6a
                int r1 = r2 + 1
                r0 = r9[r2]
                if (r0 > r3) goto L6a
                int r8 = r1 + 1
                r0 = r9[r1]
                if (r0 <= r3) goto L6b
            L6a:
                return r5
            L6b:
                r10 = r8
                goto L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.partialIsValidUtf8NonAscii(byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int partialIsValidUtf8Direct(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return partialIsValidUtf8Default(i, byteBuffer, i2, i3);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int encodeUtf8(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.encodeUtf8(java.lang.CharSequence, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r10[r11] > (-65)) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
        
            if (r10[r11] > (-65)) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0078, code lost:
        
            if (r10[r3] <= (-65)) goto L53;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8(int r9, byte[] r10, int r11, int r12) {
            /*
                r8 = this;
                if (r9 == 0) goto L7c
                if (r11 < r12) goto L5
                return r9
            L5:
                byte r6 = (byte) r9
                r3 = -32
                r7 = -1
                r5 = -65
                if (r6 >= r3) goto L18
                r0 = -62
                if (r6 < r0) goto L17
                int r1 = r11 + 1
                r0 = r10[r11]
                if (r0 <= r5) goto L7b
            L17:
                return r7
            L18:
                r0 = -16
                if (r6 >= r0) goto L44
                int r0 = r9 >> 8
                int r0 = ~r0
                byte r2 = (byte) r0
                if (r2 != 0) goto L2e
                int r0 = r11 + 1
                r2 = r10[r11]
                if (r0 < r12) goto L2d
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r2)
                return r0
            L2d:
                r11 = r0
            L2e:
                if (r2 > r5) goto L3c
                r1 = -96
                if (r6 != r3) goto L3d
                if (r2 < r1) goto L3c
            L36:
                int r1 = r11 + 1
                r0 = r10[r11]
                if (r0 <= r5) goto L7b
            L3c:
                return r7
            L3d:
                r0 = -19
                if (r6 != r0) goto L36
                if (r2 >= r1) goto L3c
                goto L36
            L44:
                int r0 = r9 >> 8
                int r0 = ~r0
                byte r4 = (byte) r0
                if (r4 != 0) goto L55
                int r3 = r11 + 1
                r4 = r10[r11]
                if (r3 < r12) goto L5b
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r4)
                return r0
            L55:
                int r0 = r9 >> 16
                byte r2 = (byte) r0
                r3 = r11
                if (r2 != 0) goto L67
            L5b:
                int r0 = r3 + 1
                r2 = r10[r3]
                if (r0 < r12) goto L66
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r4, r2)
                return r0
            L66:
                r3 = r0
            L67:
                if (r4 > r5) goto L7a
                int r1 = r6 << 28
                int r0 = r4 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L7a
                if (r2 > r5) goto L7a
                int r11 = r3 + 1
                r0 = r10[r3]
                if (r0 <= r5) goto L7c
            L7a:
                return r7
            L7b:
                r11 = r1
            L7c:
                int r0 = partialIsValidUtf8(r10, r11, r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }
    }

    public static void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        processor.encodeUtf8(charSequence, byteBuffer);
    }

    public static class UnpairedSurrogateException extends IllegalArgumentException {
        /* JADX WARN: Illegal instructions before constructor call */
        public UnpairedSurrogateException(int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unpaired surrogate at index ");
            sb.append(i);
            sb.append(" of ");
            sb.append(i2);
            super(StringBuilderCache.release(sb));
        }
    }

    public static abstract class Processor {
        public abstract int encodeUtf8(CharSequence charSequence, byte[] bArr, int i, int i2);

        public abstract void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer);

        public abstract int partialIsValidUtf8(int i, byte[] bArr, int i2, int i3);

        public abstract int partialIsValidUtf8Direct(int i, ByteBuffer byteBuffer, int i2, int i3);

        public final void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(Utf8.encode(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                encodeUtf8Direct(charSequence, byteBuffer);
            } else {
                encodeUtf8Default(charSequence, byteBuffer);
            }
        }

        public final void encodeUtf8Default(CharSequence charSequence, ByteBuffer byteBuffer) {
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i = 0;
            while (i < length) {
                try {
                    char cCharAt = charSequence.charAt(i);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i, (byte) cCharAt);
                    i++;
                } catch (IndexOutOfBoundsException unused) {
                    int iPosition2 = byteBuffer.position() + Math.max(i, (iPosition - byteBuffer.position()) + 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed writing ");
                    sb.append(charSequence.charAt(i));
                    sb.append(" at index ");
                    sb.append(iPosition2);
                    throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
                }
            }
            if (i == length) {
                byteBuffer.position(iPosition + i);
                return;
            }
            iPosition += i;
            while (i < length) {
                char cCharAt2 = charSequence.charAt(i);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i2 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i2, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i2;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i2;
                        int iPosition22 = byteBuffer.position() + Math.max(i, (iPosition - byteBuffer.position()) + 1);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Failed writing ");
                        sb2.append(charSequence.charAt(i));
                        sb2.append(" at index ");
                        sb2.append(iPosition22);
                        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb2));
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i3 = i + 1;
                        if (i3 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i3);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i4 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | ReportExperiment.MASK_REPORT));
                                        int i5 = i4 + 1;
                                        byteBuffer.put(i4, (byte) (((codePoint >>> 12) & 63) | 128));
                                        int i6 = i5 + 1;
                                        byteBuffer.put(i5, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(i6, (byte) ((codePoint & 63) | 128));
                                        iPosition = i6;
                                        i = i3;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        iPosition = i4;
                                        i = i3;
                                        int iPosition222 = byteBuffer.position() + Math.max(i, (iPosition - byteBuffer.position()) + 1);
                                        StringBuilder sb22 = StringBuilderCache.get();
                                        sb22.append("Failed writing ");
                                        sb22.append(charSequence.charAt(i));
                                        sb22.append(" at index ");
                                        sb22.append(iPosition222);
                                        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb22));
                                    }
                                } else {
                                    i = i3;
                                }
                            } catch (IndexOutOfBoundsException unused4) {
                            }
                        }
                        throw new UnpairedSurrogateException(i, length);
                    }
                    int i7 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition = i7 + 1;
                    byteBuffer.put(i7, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i++;
                iPosition++;
            }
            byteBuffer.position(iPosition);
        }

        public final boolean isValidUtf8(ByteBuffer byteBuffer, int i, int i2) {
            if (partialIsValidUtf8(0, byteBuffer, i, i2) != 0) {
                return false;
            }
            return true;
        }

        public final boolean isValidUtf8(byte[] bArr, int i, int i2) {
            if (partialIsValidUtf8(0, bArr, i, i2) != 0) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int partialIsValidUtf8(java.nio.ByteBuffer r9, int r10, int r11) {
            /*
                int r0 = com.google.protobuf.Utf8.estimateConsecutiveAscii(r9, r10, r11)
                int r10 = r10 + r0
            L5:
                if (r10 < r11) goto L9
                r0 = 0
                return r0
            L9:
                int r7 = r10 + 1
                byte r6 = r9.get(r10)
                if (r6 >= 0) goto L7f
                r8 = -32
                r5 = -1
                r3 = -65
                if (r6 >= r8) goto L1b
                if (r7 < r11) goto L73
                return r6
            L1b:
                r0 = -16
                if (r6 >= r0) goto L47
                int r0 = r11 + (-1)
                if (r7 < r0) goto L29
                int r11 = r11 - r7
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r9, r6, r7, r11)
                return r0
            L29:
                int r4 = r7 + 1
                byte r2 = r9.get(r7)
                if (r2 > r3) goto L81
                r1 = -96
                if (r6 != r8) goto L40
                if (r2 < r1) goto L81
            L37:
                byte r0 = r9.get(r4)
                if (r0 > r3) goto L81
                int r10 = r4 + 1
                goto L5
            L40:
                r0 = -19
                if (r6 != r0) goto L37
                if (r2 >= r1) goto L81
                goto L37
            L47:
                int r0 = r11 + (-2)
                if (r7 < r0) goto L51
                int r11 = r11 - r7
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r9, r6, r7, r11)
                return r0
            L51:
                int r2 = r7 + 1
                byte r0 = r9.get(r7)
                if (r0 > r3) goto L72
                int r1 = r6 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L72
                int r1 = r2 + 1
                byte r0 = r9.get(r2)
                if (r0 > r3) goto L72
                int r7 = r1 + 1
                byte r0 = r9.get(r1)
                if (r0 <= r3) goto L7f
            L72:
                return r5
            L73:
                r0 = -62
                if (r6 < r0) goto L82
                byte r0 = r9.get(r7)
                if (r0 > r3) goto L82
                int r7 = r7 + 1
            L7f:
                r10 = r7
                goto L5
            L81:
                return r5
            L82:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.Processor.partialIsValidUtf8(java.nio.ByteBuffer, int, int):int");
        }

        public final int partialIsValidUtf8(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                return partialIsValidUtf8(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
            }
            if (byteBuffer.isDirect()) {
                return partialIsValidUtf8Direct(i, byteBuffer, i2, i3);
            }
            return partialIsValidUtf8Default(i, byteBuffer, i2, i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r10.get(r11) > (-65)) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
        
            if (r10.get(r11) > (-65)) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0084, code lost:
        
            if (r10.get(r3) <= (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int partialIsValidUtf8Default(int r9, java.nio.ByteBuffer r10, int r11, int r12) {
            /*
                r8 = this;
                if (r9 == 0) goto L88
                if (r11 < r12) goto L5
                return r9
            L5:
                byte r6 = (byte) r9
                r3 = -32
                r7 = -1
                r5 = -65
                if (r6 >= r3) goto L1a
                r0 = -62
                if (r6 < r0) goto L19
                int r1 = r11 + 1
                byte r0 = r10.get(r11)
                if (r0 <= r5) goto L87
            L19:
                return r7
            L1a:
                r0 = -16
                if (r6 >= r0) goto L4a
                int r0 = r9 >> 8
                int r0 = ~r0
                byte r2 = (byte) r0
                if (r2 != 0) goto L32
                int r0 = r11 + 1
                byte r2 = r10.get(r11)
                if (r0 < r12) goto L31
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r2)
                return r0
            L31:
                r11 = r0
            L32:
                if (r2 > r5) goto L42
                r1 = -96
                if (r6 != r3) goto L43
                if (r2 < r1) goto L42
            L3a:
                int r1 = r11 + 1
                byte r0 = r10.get(r11)
                if (r0 <= r5) goto L87
            L42:
                return r7
            L43:
                r0 = -19
                if (r6 != r0) goto L3a
                if (r2 >= r1) goto L42
                goto L3a
            L4a:
                int r0 = r9 >> 8
                int r0 = ~r0
                byte r4 = (byte) r0
                if (r4 != 0) goto L5d
                int r3 = r11 + 1
                byte r4 = r10.get(r11)
                if (r3 < r12) goto L63
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r4)
                return r0
            L5d:
                int r0 = r9 >> 16
                byte r2 = (byte) r0
                r3 = r11
                if (r2 != 0) goto L71
            L63:
                int r0 = r3 + 1
                byte r2 = r10.get(r3)
                if (r0 < r12) goto L70
                int r0 = com.google.protobuf.Utf8.incompleteStateFor(r6, r4, r2)
                return r0
            L70:
                r3 = r0
            L71:
                if (r4 > r5) goto L86
                int r1 = r6 << 28
                int r0 = r4 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L86
                if (r2 > r5) goto L86
                int r11 = r3 + 1
                byte r0 = r10.get(r3)
                if (r0 <= r5) goto L88
            L86:
                return r7
            L87:
                r11 = r1
            L88:
                int r0 = partialIsValidUtf8(r10, r11, r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.Processor.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
        }
    }

    public static int encodedLengthGeneral(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) >= 65536) {
                        i++;
                    } else {
                        throw new UnpairedSurrogateException(i, length);
                    }
                }
            }
            i++;
        }
        return i2;
    }

    public static boolean isValidUtf8(byte[] bArr, int i, int i2) {
        return processor.isValidUtf8(bArr, i, i2);
    }

    public static int estimateConsecutiveAscii(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i2 - 7;
        int i4 = i;
        while (i4 < i3 && (byteBuffer.getLong(i4) & (-9187201950435737472L)) == 0) {
            i4 += 8;
        }
        return i4 - i;
    }

    public static int incompleteStateFor(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return incompleteStateFor(b, bArr[i], bArr[i + 1]);
                }
                throw new AssertionError();
            }
            return incompleteStateFor(b, bArr[i]);
        }
        return incompleteStateFor(b);
    }

    public static int encode(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return processor.encodeUtf8(charSequence, bArr, i, i2);
    }

    public static int partialIsValidUtf8(int i, byte[] bArr, int i2, int i3) {
        return processor.partialIsValidUtf8(i, bArr, i2, i3);
    }

    public static int partialIsValidUtf8(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return processor.partialIsValidUtf8(i, byteBuffer, i2, i3);
    }

    public static int incompleteStateFor(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return incompleteStateFor(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
                }
                throw new AssertionError();
            }
            return incompleteStateFor(i, byteBuffer.get(i2));
        }
        return incompleteStateFor(i);
    }
}
