package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class CreativeVidaAES {

    @SerializedName("vidaScore")
    public final float score;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.score)};
    }

    public final CreativeVidaAES copy(float f) {
        return new CreativeVidaAES(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreativeVidaAES) {
            return CheckNpe.checkEqual(((CreativeVidaAES) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreativeVidaAES:%s", getObjects());
    }

    public final float getScore() {
        return this.score;
    }

    public CreativeVidaAES() {
        this(0.0f);
    }

    public CreativeVidaAES(float f) {
        this.score = f;
    }
}
