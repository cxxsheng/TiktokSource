package com.ss.android.ugc.aweme.feed.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class Operation {
    public int count;
    public int endPosition;
    public final OperationName name;
    public final int startPosition;

    private Object[] getObjects() {
        return new Object[]{this.name, Integer.valueOf(this.startPosition), Integer.valueOf(this.count), Integer.valueOf(this.endPosition)};
    }

    public final Operation copy(OperationName name, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Operation(name, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Operation) {
            return CheckNpe.checkEqual(((Operation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Operation:%s,%s,%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final int getEndPosition() {
        return this.endPosition;
    }

    public final OperationName getName() {
        return this.name;
    }

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setEndPosition(int i) {
        this.endPosition = i;
    }

    public Operation(OperationName name, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.startPosition = i;
        this.count = i2;
        this.endPosition = i3;
    }
}
