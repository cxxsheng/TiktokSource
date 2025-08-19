package com.ss.android.ugc.asve.editor.nle;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FloatArrayValue {
    public final List<Float> value;

    private Object[] getObjects() {
        return new Object[]{this.value};
    }

    public final FloatArrayValue copy(List<Float> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new FloatArrayValue(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FloatArrayValue) {
            return CheckNpe.checkEqual(((FloatArrayValue) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FloatArrayValue:%s", getObjects());
    }

    public final List<Float> getValue() {
        return this.value;
    }

    public FloatArrayValue(List<Float> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
