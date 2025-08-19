package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class SimpleBrightBalance {

    @SerializedName("ad_alpha_factor")
    public final float adAlphaFactor;

    @SerializedName("alpha_factor")
    public final float defaultFloat;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.adAlphaFactor), Float.valueOf(this.defaultFloat)};
    }

    public final SimpleBrightBalance copy(float f, float f2) {
        return new SimpleBrightBalance(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleBrightBalance) {
            return CheckNpe.checkEqual(((SimpleBrightBalance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SimpleBrightBalance:%s,%s", getObjects());
    }

    public final float getAdAlphaFactor() {
        return this.adAlphaFactor;
    }

    public final float getDefaultFloat() {
        return this.defaultFloat;
    }

    public SimpleBrightBalance() {
        this(1.0f, 1.0f);
    }

    public SimpleBrightBalance(float f, float f2) {
        this.adAlphaFactor = f;
        this.defaultFloat = f2;
    }
}
