package kotlin.jvm.internal;

/* loaded from: classes49.dex */
public final class CharSpreadBuilder extends PrimitiveSpreadBuilder<char[]> {
    public final char[] values;

    public final char[] toArray() {
        char[] cArr = this.values;
        char[] cArr2 = new char[size()];
        toArray(cArr, cArr2);
        return cArr2;
    }

    public CharSpreadBuilder(int i) {
        super(i);
        this.values = new char[i];
    }

    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int getSize(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    public final void add(char c) {
        char[] cArr = this.values;
        int position = getPosition();
        setPosition(position + 1);
        cArr[position] = c;
    }
}
