package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class ShortSpreadBuilder extends PrimitiveSpreadBuilder<short[]> {
    public final short[] values;

    public final short[] toArray() {
        short[] sArr = this.values;
        short[] sArr2 = new short[size()];
        toArray(sArr, sArr2);
        return sArr2;
    }

    public ShortSpreadBuilder(int i) {
        super(i);
        this.values = new short[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    public final void add(short s) {
        short[] sArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        sArr[position] = s;
    }
}
