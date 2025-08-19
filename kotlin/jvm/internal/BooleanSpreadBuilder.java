package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class BooleanSpreadBuilder extends PrimitiveSpreadBuilder<boolean[]> {
    public final boolean[] values;

    public final boolean[] toArray() {
        boolean[] zArr = this.values;
        boolean[] zArr2 = new boolean[size()];
        toArray(zArr, zArr2);
        return zArr2;
    }

    public BooleanSpreadBuilder(int i) {
        super(i);
        this.values = new boolean[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    public final void add(boolean z) {
        boolean[] zArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        zArr[position] = z;
    }
}
