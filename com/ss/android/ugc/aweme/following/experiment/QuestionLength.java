package com.ss.android.ugc.aweme.following.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class QuestionLength {
    public final int max;
    public final int min;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.max), Integer.valueOf(this.min)};
    }

    public final QuestionLength copy(int i, int i2) {
        return new QuestionLength(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QuestionLength) {
            return CheckNpe.checkEqual(((QuestionLength) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("QuestionLength:%s,%s", getObjects());
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public QuestionLength(int i, int i2) {
        this.max = i;
        this.min = i2;
    }
}
