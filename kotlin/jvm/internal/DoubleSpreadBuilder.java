package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class DoubleSpreadBuilder extends PrimitiveSpreadBuilder<double[]> {
    public final double[] values;

    public final double[] toArray() {
        double[] dArr = this.values;
        double[] dArr2 = new double[size()];
        toArray(dArr, dArr2);
        return dArr2;
    }

    public DoubleSpreadBuilder(int i) {
        super(i);
        this.values = new double[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    public final void add(double d) {
        double[] dArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        dArr[position] = d;
    }
}
