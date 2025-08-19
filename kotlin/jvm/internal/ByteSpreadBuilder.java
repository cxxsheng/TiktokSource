package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class ByteSpreadBuilder extends PrimitiveSpreadBuilder<byte[]> {
    public final byte[] values;

    public final byte[] toArray() {
        byte[] bArr = this.values;
        byte[] bArr2 = new byte[size()];
        toArray(bArr, bArr2);
        return bArr2;
    }

    public ByteSpreadBuilder(int i) {
        super(i);
        this.values = new byte[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    public final void add(byte b) {
        byte[] bArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        bArr[position] = b;
    }
}
