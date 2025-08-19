package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* loaded from: classes17.dex */
public final class ProtobufReader {
    public int currentId;
    public int currentType;
    public final ByteArrayInput input;
    public boolean pushBack;
    public int pushBackHeader;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProtoIntegerType.values().length];
            try {
                iArr[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int readInt32NoTag() {
        return decode32$default(this, null, 1, null);
    }

    public final long readLongNoTag() {
        return decode64(ProtoIntegerType.DEFAULT);
    }

    public final boolean getEof() {
        if (!this.pushBack && this.input.getAvailableBytes() == 0) {
            return true;
        }
        return false;
    }

    public final ByteArrayInput objectTaglessInput() {
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        return this.input.slice(iDecode32$default);
    }

    public final byte[] readByteArrayNoTag() {
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        return this.input.readExactNBytes(iDecode32$default);
    }

    public final double readDoubleNoTag() {
        return Double.longBitsToDouble(readLongLittleEndian());
    }

    public final float readFloatNoTag() {
        return Float.intBitsToFloat(readIntLittleEndian());
    }

    public final String readStringNoTag() {
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        return this.input.readString(iDecode32$default);
    }

    private final int readIntLittleEndian() {
        int i = 0;
        int i2 = 0;
        do {
            i2 |= (this.input.read() & 255) << (i * 8);
            i++;
        } while (i < 4);
        return i2;
    }

    private final long readLongLittleEndian() {
        long j = 0;
        int i = 0;
        do {
            j |= (this.input.read() & 255) << (i * 8);
            i++;
        } while (i < 8);
        return j;
    }

    public final void pushBackTag() {
        this.pushBack = true;
        int i = (this.currentId << 3) | this.currentType;
        updateIdAndType(this.pushBackHeader);
        this.pushBackHeader = i;
    }

    public final ByteArrayInput objectInput() {
        if (this.currentType == 2) {
            return objectTaglessInput();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(2);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final byte[] readByteArray() {
        if (this.currentType == 2) {
            return readByteArrayNoTag();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(2);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final double readDouble() {
        if (this.currentType == 1) {
            return Double.longBitsToDouble(readLongLittleEndian());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(1);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final float readFloat() {
        if (this.currentType == 5) {
            return Float.intBitsToFloat(readIntLittleEndian());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(5);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final String readString() {
        if (this.currentType == 2) {
            int iDecode32$default = decode32$default(this, null, 1, null);
            checkLength(iDecode32$default);
            return this.input.readString(iDecode32$default);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(2);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final int readTag() {
        if (this.pushBack) {
            this.pushBack = false;
            int i = (this.currentId << 3) | this.currentType;
            int iUpdateIdAndType = updateIdAndType(this.pushBackHeader);
            this.pushBackHeader = i;
            return iUpdateIdAndType;
        }
        this.pushBackHeader = (this.currentId << 3) | this.currentType;
        return updateIdAndType((int) this.input.readVarint64(true));
    }

    public final void skipElement() {
        int i = this.currentType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        readInt(ProtoIntegerType.FIXED);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported start group or end group wire type: ");
                    sb.append(this.currentType);
                    throw new ProtobufDecodingException(StringBuilderCache.release(sb));
                }
                readByteArray();
                return;
            }
            readLong(ProtoIntegerType.FIXED);
            return;
        }
        readInt(ProtoIntegerType.DEFAULT);
    }

    public ProtobufReader(ByteArrayInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
        this.currentId = -1;
        this.currentType = -1;
    }

    private final int decodeSignedVarintInt(ByteArrayInput byteArrayInput) {
        int varint32 = byteArrayInput.readVarint32();
        return (varint32 & Integer.MIN_VALUE) ^ ((((varint32 << 31) >> 31) ^ varint32) >> 1);
    }

    private final void checkLength(int i) {
        if (i >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected negative length: ");
        sb.append(i);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    private final long decodeSignedVarintLong(ByteArrayInput byteArrayInput) {
        long varint64 = byteArrayInput.readVarint64(false);
        return (varint64 & Long.MIN_VALUE) ^ ((((varint64 << 63) >> 63) ^ varint64) >> 1);
    }

    private final int updateIdAndType(int i) {
        if (i == -1) {
            this.currentId = -1;
            this.currentType = -1;
            return -1;
        }
        int i2 = i >>> 3;
        this.currentId = i2;
        this.currentType = i & 7;
        return i2;
    }

    private final void assertWireType(int i) {
        if (this.currentType == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(i);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    private final int decode32(ProtoIntegerType protoIntegerType) {
        int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return readIntLittleEndian();
                }
                throw new NoWhenBranchMatchedException();
            }
            return decodeSignedVarintInt(this.input);
        }
        return (int) this.input.readVarint64(false);
    }

    private final long decode64(ProtoIntegerType protoIntegerType) {
        int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return readLongLittleEndian();
                }
                throw new NoWhenBranchMatchedException();
            }
            return decodeSignedVarintLong(this.input);
        }
        return this.input.readVarint64(false);
    }

    public final int readInt(ProtoIntegerType format) {
        int i;
        Intrinsics.checkNotNullParameter(format, "format");
        if (format == ProtoIntegerType.FIXED) {
            i = 5;
        } else {
            i = 0;
        }
        if (this.currentType == i) {
            return decode32(format);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(i);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public final long readLong(ProtoIntegerType format) {
        int i;
        Intrinsics.checkNotNullParameter(format, "format");
        if (format == ProtoIntegerType.FIXED) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.currentType == i) {
            return decode64(format);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected wire type ");
        sb.append(i);
        sb.append(", but found ");
        sb.append(this.currentType);
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    public static /* synthetic */ int decode32$default(ProtobufReader protobufReader, ProtoIntegerType protoIntegerType, int i, Object obj) {
        if ((i & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return protobufReader.decode32(protoIntegerType);
    }

    public static /* synthetic */ long decode64$default(ProtobufReader protobufReader, ProtoIntegerType protoIntegerType, int i, Object obj) {
        if ((i & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return protobufReader.decode64(protoIntegerType);
    }
}
