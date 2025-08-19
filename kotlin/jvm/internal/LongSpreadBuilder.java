package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class LongSpreadBuilder extends PrimitiveSpreadBuilder<long[]> {
    public final long[] values;

    public final long[] toArray() {
        long[] jArr = this.values;
        long[] jArr2 = new long[size()];
        toArray(jArr, jArr2);
        return jArr2;
    }

    public LongSpreadBuilder(int i) {
        super(i);
        this.values = new long[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    public final void add(long j) {
        long[] jArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        jArr[position] = j;
    }
}
