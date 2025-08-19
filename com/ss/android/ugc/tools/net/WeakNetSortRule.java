package com.ss.android.ugc.tools.net;

import X.C392901Xw;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WeakNetSortRule {
    public static final C392901Xw Companion = new Object() { // from class: X.01Xw
    };
    public final int maxSortCount;
    public final int minNeededCount;
    public final int sortCategory;
    public final boolean sortCover;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.sortCategory), Integer.valueOf(this.maxSortCount), Integer.valueOf(this.minNeededCount), Boolean.valueOf(this.sortCover)};
    }

    public final WeakNetSortRule copy(int i, int i2, int i3, boolean z) {
        return new WeakNetSortRule(i, i2, i3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WeakNetSortRule) {
            return CheckNpe.checkEqual(((WeakNetSortRule) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WeakNetSortRule:%s,%s,%s,%s", getObjects());
    }

    public final int getMaxSortCount() {
        return this.maxSortCount;
    }

    public final int getMinNeededCount() {
        return this.minNeededCount;
    }

    public final int getSortCategory() {
        return this.sortCategory;
    }

    public final boolean getSortCover() {
        return this.sortCover;
    }

    public WeakNetSortRule() {
        this(0, 0, 0, false);
    }

    public WeakNetSortRule(int i, int i2, int i3, boolean z) {
        this.sortCategory = i;
        this.maxSortCount = i2;
        this.minNeededCount = i3;
        this.sortCover = z;
    }
}
