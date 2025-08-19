package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public abstract class PrimitiveSpreadBuilder<T> {
    public int position;
    public final int size;
    public final T[] spreads;

    public static /* synthetic */ void getSpreads$annotations() {
    }

    public abstract int getSize(T t2);

    public final int getPosition() {
        return this.position;
    }

    public final int size() {
        int size;
        int i = this.size - 1;
        int i2 = 0;
        if (i >= 0) {
            int i3 = 0;
            while (true) {
                T t2 = this.spreads[i3];
                if (t2 != null) {
                    size = getSize(t2);
                } else {
                    size = 1;
                }
                i2 += size;
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        return i2;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public PrimitiveSpreadBuilder(int i) {
        this.size = i;
        this.spreads = (T[]) new Object[i];
    }

    public final void addSpread(T spreadArgument) {
        Intrinsics.checkNotNullParameter(spreadArgument, "spreadArgument");
        T[] tArr = this.spreads;
        int i = this.position;
        this.position = i + 1;
        tArr[i] = spreadArgument;
    }

    public final T toArray(T values, T result) {
        int i;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(result, "result");
        int i2 = this.size - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = 0;
            int i5 = 0;
            i = 0;
            while (true) {
                T t2 = this.spreads[i4];
                if (t2 != null) {
                    if (i5 < i4) {
                        int i6 = i4 - i5;
                        System.arraycopy(values, i5, result, i, i6);
                        i += i6;
                    }
                    int size = getSize(t2);
                    System.arraycopy(t2, 0, result, i, size);
                    i += size;
                    i5 = i4 + 1;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
            i3 = i5;
        } else {
            i = 0;
        }
        int i7 = this.size;
        if (i3 < i7) {
            System.arraycopy(values, i3, result, i, i7 - i3);
        }
        return result;
    }
}
