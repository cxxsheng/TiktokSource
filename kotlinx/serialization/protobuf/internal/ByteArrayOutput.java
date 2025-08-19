package kotlinx.serialization.protobuf.internal;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ByteArrayOutput {
    public static final Companion Companion = new Companion(null);
    public static final int[] VAR_INT_LENGTHS;
    public byte[] array = new byte[32];
    public int position;

    public final int size() {
        return this.position;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public final byte[] toByteArray() {
        int i = this.position;
        byte[] bArr = new byte[i];
        ArraysKt.copyInto$default(this.array, bArr, 0, 0, i, 2, (Object) null);
        return bArr;
    }

    static {
        int[] iArr = new int[65];
        int i = 0;
        do {
            iArr[i] = (63 - i) / 7;
            i++;
        } while (i < 65);
        VAR_INT_LENGTHS = iArr;
    }

    private final int varIntLength(long j) {
        return VAR_INT_LENGTHS[Long.numberOfLeadingZeros(j)];
    }

    public final void encodeVarint64(long j) {
        int iVarIntLength = varIntLength(j);
        ensureCapacity(iVarIntLength + 1);
        encodeVarint(j, iVarIntLength);
    }

    public final void encodeVarint32(int i) {
        ensureCapacity(5);
        if ((i & (-128)) == 0) {
            byte[] bArr = this.array;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) i;
            return;
        }
        long j = i;
        encodeVarint(j, varIntLength(j));
    }

    public final void write(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int length = buffer.length;
        if (length == 0) {
            return;
        }
        ensureCapacity(length);
        ArraysKt.copyInto(buffer, this.array, this.position, 0, length);
        this.position += length;
    }

    public final void writeInt(int i) {
        ensureCapacity(4);
        int i2 = 3;
        do {
            byte[] bArr = this.array;
            int i3 = this.position;
            this.position = i3 + 1;
            bArr[i3] = (byte) (i >> (i2 * 8));
            i2--;
        } while (-1 < i2);
    }

    public final void writeLong(long j) {
        ensureCapacity(8);
        int i = 7;
        do {
            byte[] bArr = this.array;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) (j >> (i * 8));
            i--;
        } while (-1 < i);
    }

    private final void ensureCapacity(int i) {
        int i2 = this.position;
        if (i2 + i <= this.array.length) {
            return;
        }
        byte[] bArr = new byte[Integer.highestOneBit(i2 + i) << 1];
        ArraysKt.copyInto$default(this.array, bArr, 0, 0, 0, 14, (Object) null);
        this.array = bArr;
    }

    public final void write(ByteArrayOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        int size = output.size();
        ensureCapacity(size);
        ArraysKt.copyInto(output.array, this.array, this.position, 0, size);
        this.position += size;
    }

    private final void encodeVarint(long j, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.array[this.position + i2] = (byte) ((127 & j) | 128);
            j >>>= 7;
        }
        byte[] bArr = this.array;
        int i3 = this.position;
        bArr[i3 + i] = (byte) j;
        this.position = i3 + i + 1;
    }
}
