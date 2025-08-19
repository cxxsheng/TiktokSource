package com.ss.android.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {
    public static final long serialVersionUID = 1;

    public abstract L getLeft();

    public abstract M getMiddle();

    public abstract R getRight();

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = 0;
        if (getLeft() == null) {
            iHashCode = 0;
        } else {
            iHashCode = getLeft().hashCode();
        }
        if (getMiddle() == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = getMiddle().hashCode();
        }
        int i = iHashCode ^ iHashCode2;
        if (getRight() != null) {
            iHashCode3 = getRight().hashCode();
        }
        return i ^ iHashCode3;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(getLeft());
        sb.append(',');
        sb.append(getMiddle());
        sb.append(',');
        sb.append(getRight());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public String toString(String str) {
        return String.format(str, getLeft(), getMiddle(), getRight());
    }

    @Override // java.lang.Comparable
    public int compareTo(Triple<L, M, R> triple) {
        int iCompareTo = ((Comparable) getLeft()).compareTo(triple.getLeft());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = ((Comparable) getMiddle()).compareTo(triple.getMiddle());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((Comparable) getRight()).compareTo(triple.getRight());
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        L left = getLeft();
        Object left2 = triple.getLeft();
        if (left == null || left2 == null) {
            return false;
        }
        if (left != left2 && !left.equals(left2)) {
            return false;
        }
        M middle = getMiddle();
        Object middle2 = triple.getMiddle();
        if (middle == null || middle2 == null) {
            return false;
        }
        if (middle != middle2 && !middle.equals(middle2)) {
            return false;
        }
        R right = getRight();
        Object right2 = triple.getRight();
        if (right == null || right2 == null) {
            return false;
        }
        if (right != right2 && !right.equals(right2)) {
            return false;
        }
        return true;
    }

    public static <L, M, R> Triple<L, M, R> of(L l, M m2, R r) {
        return new ImmutableTriple(l, m2, r);
    }
}
