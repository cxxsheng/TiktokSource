package com.bytedance.ies.cutsame.veadapter;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FloatArrayValue {
    public final List<Float> value;

    public final List<Float> getValue() {
        return this.value;
    }

    public FloatArrayValue(List<Float> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
