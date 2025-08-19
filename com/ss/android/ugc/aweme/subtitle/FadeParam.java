package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FadeParam implements Serializable {

    @SerializedName("fadeInDuration")
    public final int fadeInDuration;

    @SerializedName("fadeOutDuration")
    public final int fadeOutDuration;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.fadeInDuration), Integer.valueOf(this.fadeOutDuration)};
    }

    public final FadeParam copy(int i, int i2) {
        return new FadeParam(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FadeParam) {
            return CheckNpe.checkEqual(((FadeParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FadeParam:%s,%s", getObjects());
    }

    public final int getFadeInDuration() {
        return this.fadeInDuration;
    }

    public final int getFadeOutDuration() {
        return this.fadeOutDuration;
    }

    public FadeParam(int i, int i2) {
        this.fadeInDuration = i;
        this.fadeOutDuration = i2;
    }
}
