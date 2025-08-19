package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextareaContentEventDetail {
    public int cursor;
    public String value;

    public final int getCursor() {
        return this.cursor;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public TextareaContentEventDetail(String value, int i) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.cursor = i;
    }
}
