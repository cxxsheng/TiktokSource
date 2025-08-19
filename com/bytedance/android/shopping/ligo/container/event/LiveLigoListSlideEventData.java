package com.bytedance.android.shopping.ligo.container.event;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class LiveLigoListSlideEventData implements Serializable {

    @SerializedName("slide_status")
    public final int slideStatus;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.slideStatus)};
    }

    public final LiveLigoListSlideEventData copy(int i) {
        return new LiveLigoListSlideEventData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveLigoListSlideEventData) {
            return CheckNpe.checkEqual(((LiveLigoListSlideEventData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveLigoListSlideEventData:%s", LIZ());
    }

    public final int getSlideStatus() {
        return this.slideStatus;
    }

    public LiveLigoListSlideEventData(int i) {
        this.slideStatus = i;
    }
}
