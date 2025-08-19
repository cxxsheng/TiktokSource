package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class VideoTypeIconConfig {

    @SerializedName("show")
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final VideoTypeIconConfig copy(boolean z) {
        return new VideoTypeIconConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoTypeIconConfig) {
            return CheckNpe.checkEqual(((VideoTypeIconConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoTypeIconConfig:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public VideoTypeIconConfig() {
        this(false);
    }

    public VideoTypeIconConfig(boolean z) {
        this.show = z;
    }
}
