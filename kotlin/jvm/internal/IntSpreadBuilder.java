package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class IntSpreadBuilder extends PrimitiveSpreadBuilder<int[]> {
    public final int[] values;

    public final int[] toArray() {
        int[] iArr = this.values;
        int[] iArr2 = new int[size()];
        toArray(iArr, iArr2);
        return iArr2;
    }

    public IntSpreadBuilder(int i) {
        super(i);
        this.values = new int[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    public final void add(int i) {
        int[] iArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        iArr[position] = i;
    }
}
