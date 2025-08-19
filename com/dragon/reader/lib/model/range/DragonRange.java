package com.dragon.reader.lib.model.range;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Comparable;

/* loaded from: classes43.dex */
public class DragonRange<T extends Comparable<? super T>> {
    public T mLower;
    public T mUpper;

    public T getLower() {
        return this.mLower;
    }

    public T getUpper() {
        return this.mUpper;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.mLower);
        sb.append(", ");
        sb.append(this.mUpper);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ(T t2) {
        boolean z;
        boolean z2;
        Integer num = (Integer) t2;
        if (num.compareTo((Integer) this.mLower) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (num.compareTo((Integer) this.mUpper) < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(DragonRange<T> dragonRange) {
        boolean z;
        boolean z2;
        if (dragonRange.mLower.compareTo(this.mLower) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (dragonRange.mUpper.compareTo(this.mUpper) <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DragonRange)) {
            return false;
        }
        DragonRange dragonRange = (DragonRange) obj;
        if (!this.mLower.equals(dragonRange.mLower) || !this.mUpper.equals(dragonRange.mUpper)) {
            return false;
        }
        return true;
    }

    public static void LIZ(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public DragonRange(T t2, T t3) {
        LIZ(t2, "lower must not be null");
        this.mLower = t2;
        LIZ(t3, "upper must not be null");
        this.mUpper = t3;
        if (t2.compareTo(t3) <= 0) {
        } else {
            throw new IllegalArgumentException("lower must be less than or equal to upper");
        }
    }

    public DragonRange<T> intersect(T t2, T t3) {
        LIZ(t2, "lower must not be null");
        LIZ(t3, "upper must not be null");
        int iCompareTo = t2.compareTo(this.mLower);
        int iCompareTo2 = t3.compareTo(this.mUpper);
        if (iCompareTo <= 0) {
            if (iCompareTo2 > 0) {
                return this;
            }
            t2 = this.mLower;
        }
        if (iCompareTo2 >= 0) {
            t3 = this.mUpper;
        }
        if (t2.compareTo(t3) >= 0) {
            return null;
        }
        return new DragonRange<>(t2, t3);
    }
}
