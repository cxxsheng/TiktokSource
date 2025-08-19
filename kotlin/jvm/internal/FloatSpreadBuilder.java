package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class FloatSpreadBuilder extends PrimitiveSpreadBuilder<float[]> {
    public final float[] values;

    public final float[] toArray() {
        float[] fArr = this.values;
        float[] fArr2 = new float[size()];
        toArray(fArr, fArr2);
        return fArr2;
    }

    public FloatSpreadBuilder(int i) {
        super(i);
        this.values = new float[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    public final void add(float f) {
        float[] fArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        fArr[position] = f;
    }
}
