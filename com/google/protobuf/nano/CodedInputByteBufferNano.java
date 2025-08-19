package com.google.protobuf.nano;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes49.dex */
public final class CodedInputByteBufferNano {
    public final byte[] buffer;
    public int bufferPos;
    public int bufferSize;
    public int bufferSizeAfterLimit;
    public int bufferStart;
    public int lastTag;
    public int recursionDepth;
    public int currentLimit = UserPublishActiveness.INVALID_VALUE;
    public int recursionLimit = 64;
    public int sizeLimit = 67108864;

    public static int decodeZigZag32(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long decodeZigZag64(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public void resetSizeCounter() {
    }

    public int getPosition() {
        return this.bufferPos - this.bufferStart;
    }

    public int readEnum() {
        return readRawVarint32();
    }

    public int readFixed32() {
        return readRawLittleEndian32();
    }

    public long readFixed64() {
        return readRawLittleEndian64();
    }

    public int readInt32() {
        return readRawVarint32();
    }

    public long readInt64() {
        return readRawVarint64();
    }

    public int readSFixed32() {
        return readRawLittleEndian32();
    }

    public long readSFixed64() {
        return readRawLittleEndian64();
    }

    public int readUInt32() {
        return readRawVarint32();
    }

    public long readUInt64() {
        return readRawVarint64();
    }

    public int getBytesUntilLimit() {
        int i = this.currentLimit;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.bufferPos;
    }

    public boolean isAtEnd() {
        if (this.bufferPos == this.bufferSize) {
            return true;
        }
        return false;
    }

    public boolean readBool() {
        if (readRawVarint32() != 0) {
            return true;
        }
        return false;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public int readSInt32() {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() {
        return decodeZigZag64(readRawVarint64());
    }

    public void skipMessage() {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag));
    }

    private void recomputeBufferSizeAfterLimit() {
        int i = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i;
        int i2 = this.currentLimit;
        if (i > i2) {
            int i3 = i - i2;
            this.bufferSizeAfterLimit = i3;
            this.bufferSize = i - i3;
            return;
        }
        this.bufferSizeAfterLimit = 0;
    }

    public byte readRawByte() throws InvalidProtocolBufferNanoException {
        int i = this.bufferPos;
        if (i != this.bufferSize) {
            byte[] bArr = this.buffer;
            this.bufferPos = i + 1;
            return bArr[i];
        }
        throw InvalidProtocolBufferNanoException.truncatedMessage();
    }

    public long readRawVarint64() throws InvalidProtocolBufferNanoException {
        int i = 0;
        long j = 0;
        do {
            j |= (r2 & Byte.MAX_VALUE) << i;
            if ((readRawByte() & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public int readTag() {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (rawVarint32 != 0) {
            return rawVarint32;
        }
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public byte[] readBytes() throws InvalidProtocolBufferNanoException {
        int rawVarint32 = readRawVarint32();
        int i = this.bufferSize;
        int i2 = this.bufferPos;
        if (rawVarint32 <= i - i2 && rawVarint32 > 0) {
            byte[] bArr = new byte[rawVarint32];
            System.arraycopy(this.buffer, i2, bArr, 0, rawVarint32);
            this.bufferPos += rawVarint32;
            return bArr;
        }
        if (rawVarint32 == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        return readRawBytes(rawVarint32);
    }

    public int readRawLittleEndian32() throws InvalidProtocolBufferNanoException {
        return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
    }

    public String readString() throws InvalidProtocolBufferNanoException {
        int rawVarint32 = readRawVarint32();
        int i = this.bufferSize;
        int i2 = this.bufferPos;
        if (rawVarint32 <= i - i2 && rawVarint32 > 0) {
            String str = new String(this.buffer, i2, rawVarint32, InternalNano.UTF_8);
            this.bufferPos += rawVarint32;
            return str;
        }
        return new String(readRawBytes(rawVarint32), InternalNano.UTF_8);
    }

    public long readRawLittleEndian64() throws InvalidProtocolBufferNanoException {
        byte rawByte = readRawByte();
        return ((readRawByte() & 255) << 8) | (rawByte & 255) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24) | ((readRawByte() & 255) << 32) | ((readRawByte() & 255) << 40) | ((readRawByte() & 255) << 48) | ((readRawByte() & 255) << 56);
    }

    public int readRawVarint32() throws InvalidProtocolBufferNanoException {
        int i;
        byte rawByte = readRawByte();
        if (rawByte >= 0) {
            return rawByte;
        }
        int i2 = rawByte & Byte.MAX_VALUE;
        byte rawByte2 = readRawByte();
        if (rawByte2 >= 0) {
            i = rawByte2 << 7;
        } else {
            i2 |= (rawByte2 & Byte.MAX_VALUE) << 7;
            byte rawByte3 = readRawByte();
            if (rawByte3 >= 0) {
                i = rawByte3 << 14;
            } else {
                i2 |= (rawByte3 & Byte.MAX_VALUE) << 14;
                byte rawByte4 = readRawByte();
                if (rawByte4 >= 0) {
                    i = rawByte4 << 21;
                } else {
                    byte rawByte5 = readRawByte();
                    int i3 = i2 | ((rawByte4 & Byte.MAX_VALUE) << 21) | (rawByte5 << 28);
                    if (rawByte5 >= 0) {
                        return i3;
                    }
                    int i4 = 0;
                    while (readRawByte() < 0) {
                        i4++;
                        if (i4 >= 5) {
                            throw InvalidProtocolBufferNanoException.malformedVarint();
                        }
                    }
                    return i3;
                }
            }
        }
        return i2 | i;
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public void popLimit(int i) {
        this.currentLimit = i;
        recomputeBufferSizeAfterLimit();
    }

    public void checkLastTagWas(int i) {
        if (this.lastTag == i) {
        } else {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
    }

    public int pushLimit(int i) {
        if (i >= 0) {
            int i2 = i + this.bufferPos;
            int i3 = this.currentLimit;
            if (i2 <= i3) {
                this.currentLimit = i2;
                recomputeBufferSizeAfterLimit();
                return i3;
            }
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        throw InvalidProtocolBufferNanoException.negativeSize();
    }

    public int setRecursionLimit(int i) {
        if (i >= 0) {
            int i2 = this.recursionLimit;
            this.recursionLimit = i;
            return i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recursion limit cannot be negative: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public int setSizeLimit(int i) {
        if (i >= 0) {
            int i2 = this.sizeLimit;
            this.sizeLimit = i;
            return i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Size limit cannot be negative: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void readMessage(MessageNano messageNano) {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth < this.recursionLimit) {
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            messageNano.mergeFrom(this);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(iPushLimit);
            return;
        }
        throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
    }

    public byte[] readRawBytes(int i) throws InvalidProtocolBufferNanoException {
        if (i >= 0) {
            int i2 = this.bufferPos;
            int i3 = i2 + i;
            int i4 = this.currentLimit;
            if (i3 <= i4) {
                if (i <= this.bufferSize - i2) {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.buffer, i2, bArr, 0, i);
                    this.bufferPos += i;
                    return bArr;
                }
                throw InvalidProtocolBufferNanoException.truncatedMessage();
            }
            skipRawBytes(i4 - i2);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        throw InvalidProtocolBufferNanoException.negativeSize();
    }

    public boolean skipField(int i) {
        int tagWireType = WireFormatNano.getTagWireType(i);
        if (tagWireType != 0) {
            if (tagWireType != 1) {
                if (tagWireType != 2) {
                    if (tagWireType != 3) {
                        if (tagWireType != 4) {
                            if (tagWireType == 5) {
                                readRawLittleEndian32();
                                return true;
                            }
                            throw InvalidProtocolBufferNanoException.invalidWireType();
                        }
                        return false;
                    }
                    skipMessage();
                    checkLastTagWas(WireFormatNano.makeTag(WireFormatNano.getTagFieldNumber(i), 4));
                    return true;
                }
                skipRawBytes(readRawVarint32());
                return true;
            }
            readRawLittleEndian64();
            return true;
        }
        readInt32();
        return true;
    }

    public void skipRawBytes(int i) throws InvalidProtocolBufferNanoException {
        if (i >= 0) {
            int i2 = this.bufferPos;
            int i3 = i2 + i;
            int i4 = this.currentLimit;
            if (i3 <= i4) {
                if (i <= this.bufferSize - i2) {
                    this.bufferPos = i2 + i;
                    return;
                }
                throw InvalidProtocolBufferNanoException.truncatedMessage();
            }
            skipRawBytes(i4 - i2);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        throw InvalidProtocolBufferNanoException.negativeSize();
    }

    public void rewindToPosition(int i) {
        int i2 = this.bufferPos;
        int i3 = this.bufferStart;
        if (i <= i2 - i3) {
            if (i >= 0) {
                this.bufferPos = i3 + i;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad position ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Position ");
        sb2.append(i);
        sb2.append(" is beyond current ");
        sb2.append(this.bufferPos - this.bufferStart);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public Object readPrimitiveField(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(readDouble());
            case 2:
                return Float.valueOf(readFloat());
            case 3:
                return Long.valueOf(readInt64());
            case 4:
                return Long.valueOf(readUInt64());
            case 5:
                return Integer.valueOf(readInt32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Integer.valueOf(readFixed32());
            case 8:
                return Boolean.valueOf(readBool());
            case 9:
                return readString();
            case 10:
            case 11:
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown type ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            case 12:
                return readBytes();
            case 13:
                return Integer.valueOf(readUInt32());
            case 14:
                return Integer.valueOf(readEnum());
            case 15:
                return Integer.valueOf(readSFixed32());
            case 16:
                return Long.valueOf(readSFixed64());
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return Integer.valueOf(readSInt32());
            case 18:
                return Long.valueOf(readSInt64());
        }
    }

    public byte[] getData(int i, int i2) {
        if (i2 == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.bufferStart + i, bArr, 0, i2);
        return bArr;
    }

    public void readGroup(MessageNano messageNano, int i) {
        int i2 = this.recursionDepth;
        if (i2 < this.recursionLimit) {
            this.recursionDepth = i2 + 1;
            messageNano.mergeFrom(this);
            checkLastTagWas(WireFormatNano.makeTag(i, 4));
            this.recursionDepth--;
            return;
        }
        throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr, int i, int i2) {
        return new CodedInputByteBufferNano(bArr, i, i2);
    }

    public CodedInputByteBufferNano(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.bufferStart = i;
        this.bufferSize = i2 + i;
        this.bufferPos = i;
    }
}
