package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.SerializationException;

/* loaded from: classes17.dex */
public final class ByteArrayInput {
    public byte[] array;
    public final int endIndex;
    public int position;

    private final void eof() {
        throw new SerializationException("Unexpected EOF");
    }

    public final int getAvailableBytes() {
        return this.endIndex - this.position;
    }

    private final int readVarint32SlowPath() {
        int i = 0;
        int i2 = 0;
        do {
            int i3 = read();
            i2 |= (i3 & NitaOptAB.OPEN_ALL) << i;
            if ((i3 & 128) == 0) {
                return i2;
            }
            i += 7;
        } while (i < 32);
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 32 bits)");
    }

    private final long readVarint64SlowPath() {
        long j = 0;
        int i = 0;
        do {
            j |= (r2 & NitaOptAB.OPEN_ALL) << i;
            if ((read() & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 64 bits)");
    }

    public final int read() {
        int i = this.position;
        if (i < this.endIndex) {
            byte[] bArr = this.array;
            this.position = i + 1;
            return bArr[i] & 255;
        }
        return -1;
    }

    public final int readVarint32() {
        if (this.position == this.endIndex) {
            eof();
        }
        int i = this.position;
        byte[] bArr = this.array;
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            this.position = i2;
            return b;
        }
        if (this.endIndex - i > 1) {
            int i3 = i2 + 1;
            int i4 = (bArr[i2] << 7) ^ b;
            if (i4 < 0) {
                this.position = i3;
                return i4 ^ (-128);
            }
        }
        return readVarint32SlowPath();
    }

    public final byte[] readExactNBytes(int i) {
        ensureEnoughBytes(i);
        byte[] bArr = new byte[i];
        int i2 = this.endIndex;
        int i3 = this.position;
        if (i2 - i3 < i) {
            i = i2 - i3;
        }
        ArraysKt.copyInto(this.array, bArr, 0, i3, i3 + i);
        this.position += i;
        return bArr;
    }

    public final String readString(int i) {
        byte[] bArr = this.array;
        int i2 = this.position;
        String strDecodeToString$default = StringsKt__StringsJVMKt.decodeToString$default(bArr, i2, i2 + i, false, 4, null);
        this.position += i;
        return strDecodeToString$default;
    }

    public final ByteArrayInput slice(int i) {
        ensureEnoughBytes(i);
        ByteArrayInput byteArrayInput = new ByteArrayInput(this.array, this.position + i);
        byteArrayInput.position = this.position;
        this.position += i;
        return byteArrayInput;
    }

    private final void ensureEnoughBytes(int i) {
        if (i <= getAvailableBytes()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected EOF, available ");
        sb.append(getAvailableBytes());
        sb.append(" bytes, requested: ");
        sb.append(i);
        throw new SerializationException(StringBuilderCache.release(sb));
    }

    public final long readVarint64(boolean z) {
        if (this.position == this.endIndex) {
            if (z) {
                return -1L;
            }
            eof();
        }
        int i = this.position;
        int i2 = i + 1;
        long j = this.array[i];
        if (j >= 0) {
            this.position = i2;
            return j;
        }
        if (this.endIndex - i > 1) {
            int i3 = i2 + 1;
            long j2 = (r3[i2] << 7) ^ j;
            if (j2 < 0) {
                this.position = i3;
                return j2 ^ (-128);
            }
        }
        return readVarint64SlowPath();
    }

    public ByteArrayInput(byte[] array, int i) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
        this.endIndex = i;
    }

    public /* synthetic */ ByteArrayInput(byte[] bArr, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i2 & 2) != 0 ? bArr.length : i);
    }
}
