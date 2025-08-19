package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class IMFloatModeExt implements Serializable {

    @SerializedName("expand_to_full_when_input")
    public boolean expandToFullWhenInput;

    @SerializedName("bias")
    public float floatPageHeightBias = 1.0f;

    public final boolean getExpandToFullWhenInput() {
        return this.expandToFullWhenInput;
    }

    public final float getFloatPageHeightBias() {
        return this.floatPageHeightBias;
    }

    public final void setExpandToFullWhenInput(boolean z) {
        this.expandToFullWhenInput = z;
    }

    public final void setFloatPageHeightBias(float f) {
        this.floatPageHeightBias = f;
    }
}
