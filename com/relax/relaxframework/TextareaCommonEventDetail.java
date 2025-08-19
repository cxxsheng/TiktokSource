package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextareaCommonEventDetail {
    public String value;

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public TextareaCommonEventDetail(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
