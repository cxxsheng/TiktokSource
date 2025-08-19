package com.ss.android.ugc.aweme.teen.homepage.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ContentPreferWeightState implements Serializable {

    @SerializedName("is_updated")
    public final boolean isUpdated;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isUpdated)};
    }

    public final ContentPreferWeightState copy(boolean z) {
        return new ContentPreferWeightState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentPreferWeightState) {
            return CheckNpe.checkEqual(((ContentPreferWeightState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContentPreferWeightState:%s", getObjects());
    }

    public final boolean isUpdated() {
        return this.isUpdated;
    }

    public ContentPreferWeightState() {
        this(false);
    }

    public ContentPreferWeightState(boolean z) {
        this.isUpdated = z;
    }
}
