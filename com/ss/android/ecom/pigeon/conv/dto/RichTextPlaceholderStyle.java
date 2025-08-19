package com.ss.android.ecom.pigeon.conv.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RichTextPlaceholderStyle {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("bold")
    public final boolean LIZIZ;

    public final boolean getBold() {
        return this.LIZIZ;
    }

    public final String getColor() {
        return this.LIZ;
    }

    public RichTextPlaceholderStyle(String color, boolean z) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = color;
        this.LIZIZ = z;
    }
}
