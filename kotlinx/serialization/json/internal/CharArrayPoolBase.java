package kotlinx.serialization.json.internal;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class CharArrayPoolBase {
    public final ArrayDeque<char[]> arrays = new ArrayDeque<>();
    public int charsTotal;

    public final void releaseImpl(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            int i = this.charsTotal;
            if (array.length + i < ArrayPoolsKt.MAX_CHARS_IN_POOL) {
                this.charsTotal = i + array.length;
                this.arrays.addLast(array);
            }
        }
    }

    public final char[] take(int i) {
        char[] cArrRemoveLastOrNull;
        synchronized (this) {
            cArrRemoveLastOrNull = this.arrays.removeLastOrNull();
            if (cArrRemoveLastOrNull != null) {
                this.charsTotal -= cArrRemoveLastOrNull.length;
            } else {
                cArrRemoveLastOrNull = null;
            }
        }
        if (cArrRemoveLastOrNull == null) {
            return new char[i];
        }
        return cArrRemoveLastOrNull;
    }
}
