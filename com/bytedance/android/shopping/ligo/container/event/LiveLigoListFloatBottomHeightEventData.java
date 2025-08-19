package com.bytedance.android.shopping.ligo.container.event;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class LiveLigoListFloatBottomHeightEventData implements Serializable {

    @SerializedName("height")
    public final int height;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.height)};
    }

    public final LiveLigoListFloatBottomHeightEventData copy(int i) {
        return new LiveLigoListFloatBottomHeightEventData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveLigoListFloatBottomHeightEventData) {
            return CheckNpe.checkEqual(((LiveLigoListFloatBottomHeightEventData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveLigoListFloatBottomHeightEventData:%s", LIZ());
    }

    public final int getHeight() {
        return this.height;
    }

    public LiveLigoListFloatBottomHeightEventData(int i) {
        this.height = i;
    }
}
